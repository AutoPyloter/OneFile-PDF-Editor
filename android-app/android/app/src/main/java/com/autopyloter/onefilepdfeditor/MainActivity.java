package com.autopyloter.onefilepdfeditor;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.activity.EdgeToEdge;
import androidx.core.content.FileProvider;
import com.getcapacitor.BridgeActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends BridgeActivity {

    private final ExecutorService ioExecutor = Executors.newSingleThreadExecutor();
    private final Object fileLock = new Object();
    private File pendingFile = null;
    private String pendingFileName = null;
    private long pendingFileSize = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        WebView webView = getBridge() != null ? getBridge().getWebView() : null;
        if (webView != null) {
            webView.addJavascriptInterface(new OneFileNativeBridge(), "OneFileNative");
        }

        handleIncomingIntent(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIncomingIntent(intent);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ioExecutor.shutdownNow();
    }

    private void handleIncomingIntent(Intent intent) {
        if (intent == null) return;
        String action = intent.getAction();
        Uri uri = null;

        if (Intent.ACTION_VIEW.equals(action)) {
            uri = intent.getData();
        } else if (Intent.ACTION_SEND.equals(action)) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                uri = intent.getParcelableExtra(Intent.EXTRA_STREAM, Uri.class);
            } else {
                @SuppressWarnings("deprecation")
                Uri legacyUri = intent.getParcelableExtra(Intent.EXTRA_STREAM);
                uri = legacyUri;
            }
        }
        if (uri == null) return;

        final Uri targetUri = uri;
        ioExecutor.execute(() -> {
            try {
                String displayName = resolveDisplayName(targetUri);
                File outFile = new File(getCacheDir(), "incoming_edit.pdf");
                File tmpFile = new File(getCacheDir(), "incoming_edit.tmp");

                try (InputStream in = getContentResolver().openInputStream(targetUri);
                     FileOutputStream out = new FileOutputStream(tmpFile)) {
                    if (in == null) return;
                    byte[] buf = new byte[64 * 1024];
                    int read;
                    while ((read = in.read(buf)) != -1) {
                        out.write(buf, 0, read);
                    }
                    out.flush();
                }

                synchronized (fileLock) {
                    if (outFile.exists()) {
                        //noinspection ResultOfMethodCallIgnored
                        outFile.delete();
                    }
                    if (!tmpFile.renameTo(outFile)) outFile = tmpFile;
                    pendingFile = outFile;
                    pendingFileName = displayName;
                    pendingFileSize = outFile.length();
                }
                notifyWebViewIncomingPdf();
            } catch (Exception ignored) {
            }
        });
    }

    private String resolveDisplayName(Uri uri) {
        String name = null;
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            try (Cursor cursor = getContentResolver().query(
                uri, new String[] { OpenableColumns.DISPLAY_NAME }, null, null, null
            )) {
                if (cursor != null && cursor.moveToFirst()) {
                    int idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                    if (idx >= 0) name = cursor.getString(idx);
                }
            } catch (Exception ignored) {
            }
        }
        if (name == null || name.trim().isEmpty()) name = uri.getLastPathSegment();
        if (name != null) {
            int slash = Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\'));
            if (slash >= 0 && slash + 1 < name.length()) name = name.substring(slash + 1);
        }
        return (name == null || name.trim().isEmpty()) ? "document.pdf" : name.trim();
    }

    private void notifyWebViewIncomingPdf() {
        WebView webView = getBridge() != null ? getBridge().getWebView() : null;
        if (webView == null) return;
        webView.post(() ->
            webView.evaluateJavascript("window.dispatchEvent(new Event('onefile-native-pdf'));", null)
        );
    }

    private class OneFileNativeBridge {

        private FileOutputStream saveStream = null;
        private File saveCacheFile = null;
        private String saveFileName = "edited.pdf";

        @JavascriptInterface
        public boolean hasPendingPdf() {
            synchronized (fileLock) {
                return pendingFile != null && pendingFile.exists() && pendingFileSize > 0;
            }
        }

        @JavascriptInterface
        public String getPendingPdfName() {
            synchronized (fileLock) {
                return pendingFileName != null ? pendingFileName : "";
            }
        }

        @JavascriptInterface
        public long getPendingPdfSize() {
            synchronized (fileLock) {
                return pendingFileSize;
            }
        }

        @JavascriptInterface
        public String readPendingPdfChunk(long offset, int length) {
            synchronized (fileLock) {
                if (pendingFile == null || !pendingFile.exists() || offset < 0 || length <= 0) return "";
                try (RandomAccessFile raf = new RandomAccessFile(pendingFile, "r")) {
                    long rem = raf.length() - offset;
                    if (rem <= 0) return "";
                    int toRead = (int) Math.min(length, rem);
                    byte[] data = new byte[toRead];
                    raf.seek(offset);
                    raf.readFully(data);
                    return Base64.encodeToString(data, Base64.NO_WRAP);
                } catch (Exception e) {
                    return "";
                }
            }
        }

        @JavascriptInterface
        public void clearPendingPdf() {
            synchronized (fileLock) {
                if (pendingFile != null && pendingFile.exists()) {
                    //noinspection ResultOfMethodCallIgnored
                    pendingFile.delete();
                }
                pendingFile = null;
                pendingFileName = null;
                pendingFileSize = 0;
            }
        }

        @JavascriptInterface
        public boolean beginSavePdf(String fileName) {
            try {
                if (saveStream != null) {
                    try { saveStream.close(); } catch (Exception ignored) {}
                }
                String safe = (fileName != null && !fileName.trim().isEmpty())
                    ? fileName.replaceAll("[^a-zA-Z0-9._\\-ğüşöçıİĞÜŞÖÇ ]", "_")
                    : "edited.pdf";
                if (!safe.toLowerCase().endsWith(".pdf")) safe += ".pdf";
                saveFileName = safe;
                File shareDir = new File(getCacheDir(), "shared_pdfs");
                //noinspection ResultOfMethodCallIgnored
                shareDir.mkdirs();
                saveCacheFile = new File(shareDir, safe);
                saveStream = new FileOutputStream(saveCacheFile, false);
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        @JavascriptInterface
        public boolean appendSavePdfChunk(String base64Chunk) {
            try {
                if (saveStream == null || base64Chunk == null) return false;
                saveStream.write(Base64.decode(base64Chunk, Base64.DEFAULT));
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        @JavascriptInterface
        public void finishSavePdf() {
            try {
                if (saveStream != null) {
                    saveStream.flush();
                    saveStream.close();
                    saveStream = null;
                }
                if (saveCacheFile == null || !saveCacheFile.exists()) return;

                // 1) Android Downloads klasorune kaydet (Android 10+ MediaStore)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    ContentValues cv = new ContentValues();
                    cv.put(MediaStore.Downloads.DISPLAY_NAME, saveFileName);
                    cv.put(MediaStore.Downloads.MIME_TYPE, "application/pdf");
                    cv.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
                    Uri dlUri = getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cv);
                    if (dlUri != null) {
                        try (OutputStream os = getContentResolver().openOutputStream(dlUri);
                             FileInputStream is = new FileInputStream(saveCacheFile)) {
                            if (os != null) {
                                byte[] buf = new byte[64 * 1024];
                                int r;
                                while ((r = is.read(buf)) != -1) os.write(buf, 0, r);
                                os.flush();
                            }
                        }
                    }
                }

                // 2) Aninda WhatsApp / Paylas / Ac secenegi sun
                final File finalFile = saveCacheFile;
                runOnUiThread(() -> {
                    try {
                        Uri shareUri = FileProvider.getUriForFile(
                            MainActivity.this,
                            getPackageName() + ".fileprovider",
                            finalFile
                        );
                        Intent share = new Intent(Intent.ACTION_SEND);
                        share.setType("application/pdf");
                        share.putExtra(Intent.EXTRA_STREAM, shareUri);
                        share.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        startActivity(Intent.createChooser(share, "PDF Kaydedildi — Paylaş / Aç"));
                    } catch (Exception ignored) {
                    }
                });
            } catch (Exception ignored) {
            }
        }
    }
}
