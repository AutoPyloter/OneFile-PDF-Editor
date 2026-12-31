# ✏️ OneFile - PDF Editor
**Zero Cloud. Zero Install. Zero Bullshit.**

*(Please scroll down for Turkish version / Türkçe versiyonu için aşağı kaydırın)*

> Sibling of [OneFile – PDF & Image Merger](https://github.com/AutoPyloter/OneFile-PDF-Merger). Same manifesto, new superpower: **editing**.

---

<br>

## 🇬🇧 English

### 📜 The "One File" Manifesto

We are living in an era where the modern internet has turned hostile. Fixing a single comma in a PDF, changing a date, or putting your signature on a form are one-minute jobs — yet they have become nightmares trapped behind paywalls.

They force you to create an account, demand your credit card, harvest your email for spam, and after all that, they slap an ugly watermark over your personal documents. Your ID copy, your payslip, your contract — all uploaded to their mysterious "clouds," disregarding your privacy entirely. This is the dark era of the software-as-a-service (SaaS) industry.

**OneFile Editor is a rebellion against this system.**

It is built with a deep open-source philosophy and designed as a "public good" (*hayrat*). It harnesses the massive, often-underestimated power of HTML5 and modern browser engines, brought together with the aid of AI automation, to give the power back to you.

### 🛡️ Polite Software

OneFile is what we call **"Polite Software"**.
It knows its place. When you need it, it instantly materializes, working entirely offline at lightning speed. When you are done, you can delete it, and it vanishes like a ghost.

- **It leaves zero footprint:** It doesn't pollute your registry, it doesn't leave hidden cache files, and it doesn't run suspicious background processes.
- **Ultimate Privacy:** Your files **never** leave your computer. Every single byte is processed locally inside your device's own RAM (client-side processing). It does not even establish an internet connection to work.

### ✨ Features

| Tool | What it does |
|---|---|
| ✍️ **Edit (text)** | Tap any existing text in the PDF. It becomes editable in place — font family, weight, size and color are detected automatically, and the background color is sampled so the old text disappears cleanly. |
| 🔤 **Add Text** | Multi-line text with Sans / Serif / Mono fonts (Arial-, Times- and Courier-compatible), bold, any size, any color. |
| 🖼 **Image** | PNG / JPG / WEBP / anything your browser can open. Drag-and-drop onto a page or paste with Ctrl+V. Phone photos keep their correct orientation. Resize by handle or exact millimetres; replace in place. |
| 🎨 **Image Editor** | **Crop**, rotate ±90° or any angle, **flip** horizontally / vertically, brightness / contrast / saturation, effects (grayscale, sepia, negative, document B&W, vivid, warm, cool) and **remove white background** — perfect for photos of signatures and stamps. Non-destructive: reopen to tweak, *Reset* to go back. |
| 🖼➜✏️ **Edit images already in the PDF** | In *Edit* mode, images inside the PDF get a green frame. Tap one and it becomes an editable image (the original is covered), ready for the image editor. |
| ✒️ **Draw / Sign** | Freehand ink with mouse, pen or finger — perfect for signatures. |
| 🖍 **Highlight** | Real "multiply" highlighter; text underneath stays readable. |
| ▭ **Box** | Frames and outlines. |
| 🩹 **Whiteout** | Cover anything you don't want to show. |
| 🔄 **Rotate anything** | Text, images and boxes get a round rotation handle (snaps to 45°, Shift = 15° steps) and an exact angle field. |
| 📐 **Page Setup** | Change page size (A3, A4, A5, B5, Letter, Legal or custom mm), portrait / landscape, fit-to-page or center without scaling — for one page or all. Rotate pages left / right, delete pages. Fully undoable. |
| 📏 **Grid & guides** | Adjustable grid (mm), draggable pink guides, page center lines, and magnetic snapping to grid, guides, edges and centers (hold Alt to disable while dragging). |
| ↩️ **Undo / Redo** | Unlimited-feeling history (150 steps), keyboard shortcuts, arrow-key nudging, duplicate. |

- **100% Offline:** Libraries *and* fonts are packed into a single `index.html` (~3.5 MB). No CDN, no dependencies.
- **Full Turkish & Latin support:** ğ ş ı İ ö ç ü ₺ — embedded Unicode fonts, no broken glyphs.
- **No watermark, no account, no limits.**
- **Mobile friendly:** Works with touch on phones and tablets.
- **TR / EN** interface.

### 🚀 How to Use?

1. Download `index.html` (rename it to anything you like, e.g. `OneFile-PDF-Editor.html`).
2. Double-click it. It opens in any modern browser.
3. Drop your PDF, pick a tool, edit.
4. Hit **Save**. The edited PDF lands in your downloads folder — and nowhere else.

**Quick Access (Web & Offline PWA):** [https://autopyloter.github.io/OneFile-PDF-Editor/](https://autopyloter.github.io/OneFile-PDF-Editor/) (still 100% client-side — tap **Install App** in the header to install as a full-screen offline PWA on Android, iOS, or Desktop).  
**Android APK (Direct Download):** [OneFilePDFEditor.apk](https://github.com/AutoPyloter/OneFile-PDF-Editor/releases/latest/download/OneFilePDFEditor.apk) (full-screen offline app with **Open With** support from WhatsApp & Files).  
On the site, the **⬇ Offline Download** button in the header saves the very same single file as `OneFile-PDF-Editor.html` — keep it forever, no internet needed.

#### ⌨️ Shortcuts
`Ctrl+Z` undo · `Ctrl+Y` / `Ctrl+Shift+Z` redo · `Ctrl+S` save · `Ctrl+D` duplicate · `Del` delete · `Enter` edit selected text / image · `Esc` finish / deselect · arrows nudge (Shift = ×10) · `Ctrl+Wheel` zoom

#### ℹ️ An honest note on "Edit Text"
PDF is a printing format, not a word-processing format. Like every browser-based editor, OneFile edits text by **covering the original with a background-colored patch and writing the new text on top**, in the same position and style. Visually the result is clean, but the original characters remain inside the file underneath the patch. If you must *truly remove* sensitive information (redaction), don't rely on this — use a dedicated redaction tool or print-to-PDF/flatten the result.

### 🛠 Building from source

`index.html` is generated from `build/src.html`:

```sh
sh build/fetch_vendor.sh   # downloads pdf.js 3.11.174, pdf-lib 1.17.1, @pdf-lib/fontkit 1.1.1
python3 build/build.py     # inlines libs + fonts → index.html
```

Fonts in `build/fonts/` are Latin/Greek/Cyrillic subsets of Liberation Sans/Serif/Mono with the ₺ (U+20BA) glyph grafted from DejaVu (`build/patch_lira.py`).

### 💡 A Note from the Developer

I didn't build this to monetize your data or lock you into a subscription. I built this because I believe technology should empower people, not extort them. The only thing I ask in return for this software is a simple "Thank you."

*Developed with passion and rebellion by* **A. Özcan**

---

<br>

## 🇹🇷 Türkçe

### 📜 "Tek Dosya" (One File) Manifestosu

Modern internetin her köşesinin tuzaklarla dolduğu bir çağda yaşıyoruz. Bir PDF'teki tek bir virgülü düzeltmek, bir tarihi değiştirmek ya da bir forma imzanızı eklemek bir dakikalık işlerdir — ama bunlar bile artık paralı duvarların arkasına hapsedilmiş bir kabusa dönüşmüş durumda.

Sizi üye olmaya, kredi kartı bilgilerinizi girmeye zorluyorlar. E-postanızı bültenlere ekleyip spam yağmuruna tutuyorlar ve tüm bunların sonunda, özel belgelerinizin tam ortasına devasa bir filigran (watermark) basarak belgenizi rehin alıyorlar. En kötüsü de kimlik fotokopiniz, maaş bordronuz, sözleşmeniz gibi kişisel evraklarınızı gizliliği tamamen hiçe sayarak ne idüğü belirsiz "bulut" sunucularına yüklüyorlar. Bu, karanlık SaaS (Hizmet olarak yazılım) düzeninin en vahşi halidir.

**OneFile Editor, bu kokuşmuş düzene karşı koda dökülmüş bir başkaldırıdır.**

Açık kaynak felsefesinin en saf halini benimseyerek tasarlandı. Sektördeki bitmek bilmeyen "abonelik tuzaklarına" inat, tamamen ücretsiz bir **"hayrat"** (kamu yararı) projesidir. Gücünü HTML5'in muazzam fakat az bilinen yeteneklerinden ve yapay zeka araçlarının mühendislik otomasyonundan alır. Gücü tekelci şirketlerden alır, tekrar kullanıcıya verir.

### 🛡️ "Efendi" Yazılım

OneFile sıradan bir uygulama değil, tam anlamıyla **"efendi" bir yazılımdır.**
Haddini bilir. Ona ihtiyacınız olduğunda anında belirir, işlemcide ışık hızında çalışır. İşi bitince sessizce köşesine çekilir. İstediğiniz an silersiniz ve bir hayalet gibi yok olur.

- **Kalıntı Bırakmaz:** Cihazınızda dosya artığı dökmez, sistem kayıt defterini (registry) gizlice kirletmez, arka planda çalışan ve sisteme sürekli yük olan sinsi servisler kurmaz.
- **Mutlak Gizlilik:** Dosyalarınız cihazınızdan bir milimetre bile dışarı çıkmaz. Tüm işlem doğrudan bilgisayarınızın kendi RAM'inde (istemci tarafında) kapalı devre olarak geçer. İnternet bağlantısını kesip uçak modunda bile kullanabilirsiniz.

### ✨ Öne Çıkan Özellikler

| Araç | Ne yapar |
|---|---|
| ✍️ **Düzenle (metin)** | PDF'teki mevcut yazıya dokunun; olduğu yerde düzenlenebilir hâle gelir. Yazı tipi, kalınlık, boyut ve renk otomatik algılanır; arka plan rengi örneklenir, eski yazı temizce kaybolur. |
| 🔤 **Metin Ekle** | Çok satırlı metin; Sans / Serif / Mono (Arial, Times, Courier uyumlu), kalın, istediğiniz boyut ve renk. |
| 🖼 **Resim** | PNG / JPG / WEBP… Sayfaya sürükleyip bırakın ya da Ctrl+V ile yapıştırın. Telefon fotoğrafları doğru yönde kalır. Tutamaçla ya da milimetre cinsinden boyutlandırın, yerinde değiştirin. |
| 🎨 **Resim Düzenleyici** | **Kırpma**, ±90° ya da serbest açıyla döndürme, yatay / dikey **yansıtma**, parlaklık / kontrast / doygunluk, efektler (siyah-beyaz, sepya, negatif, belge, canlı, sıcak, soğuk) ve **beyaz arka planı silme** — imza ve kaşe fotoğrafları için birebir. Tahribatsızdır: tekrar açıp ayarlayın, *Sıfırla* ile orijinale dönün. |
| 🖼➜✏️ **PDF'teki resimleri düzenle** | *Düzenle* modunda PDF'in içindeki resimler yeşil çerçeveyle işaretlenir. Birine dokunun; düzenlenebilir bir resme dönüşür (orijinalin üstü kapatılır) ve resim düzenleyici açılır. |
| ✒️ **Çizim / İmza** | Fare, kalem ya da parmakla serbest çizim — imza için birebir. |
| 🖍 **Vurgula** | Gerçek "multiply" fosforlu kalem; altındaki yazı okunur kalır. |
| ▭ **Kutu** | Çerçeve ve işaretleme. |
| 🩹 **Beyazlat** | Görünmesini istemediğiniz yeri kapatın. |
| 🔄 **Her şeyi döndür** | Metin, resim ve kutularda yuvarlak döndürme tutamacı (45°'ye yapışır, Shift ile 15°'lik adımlar) ve tam açı kutusu. |
| 📐 **Sayfa Düzeni** | Sayfa boyutu (A3, A4, A5, B5, Letter, Legal ya da özel mm), dikey / yatay, sayfaya sığdır ya da ölçeklemeden ortala — tek sayfaya veya hepsine. Sayfaları sola / sağa döndürme, silme. Tamamen geri alınabilir. |
| 📏 **Izgara ve kılavuzlar** | Ayarlanabilir ızgara (mm), sürüklenebilir pembe kılavuzlar, sayfa orta çizgileri; ızgaraya, kılavuzlara, kenarlara ve merkezlere mıknatıslı yapışma (sürüklerken Alt ile kapatılır). |
| ↩️ **Geri Al / Yinele** | 150 adımlık geçmiş, klavye kısayolları, ok tuşlarıyla kaydırma, çoğaltma. |

- **%100 Çevrimdışı:** Kütüphaneler *ve* fontlar tek bir `index.html` dosyasının (~3,5 MB) içinde. CDN yok, bağımlılık yok.
- **Tam Türkçe karakter:** ğ ş ı İ ö ç ü ₺ — gömülü Unicode fontlar, kırık harf yok.
- **Filigran yok, üyelik yok, sınır yok.**
- **Mobil uyumlu:** Telefonda ve tablette dokunmatikle çalışır.
- **TR / EN** arayüz.

### 🚀 Nasıl Kullanılır?

1. `index.html` dosyasını indirin (istediğiniz adı verin, ör. `OneFile-PDF-Editor.html`).
2. Üzerine çift tıklayın; zaten kurulu olan tarayıcınızda anında açılır.
3. PDF'inizi sürükleyip bırakın, aracı seçin, düzenleyin.
4. **Kaydet**'e basın. Düzenlenmiş PDF indirilenler klasörünüze düşer — başka hiçbir yere değil.

**Hızlı Erişim:** İndirmeden GitHub Pages üzerinden de kullanabilirsiniz: [https://autopyloter.github.io/OneFile-PDF-Editor/](https://autopyloter.github.io/OneFile-PDF-Editor/) (yine %100 istemci tarafında çalışır).
Sitedeki **⬇ Çevrimdışı İndir** düğmesi aynı tek dosyayı `OneFile-PDF-Editor.html` olarak indirir — sonsuza kadar saklayın, internet gerekmez.

#### ℹ️ "Metni Düzenle" hakkında dürüst bir not
PDF bir baskı formatıdır, kelime işlemci formatı değil. Tarayıcıda çalışan bütün editörler gibi OneFile da metni **orijinalin üzerine arka plan renginde bir yama koyup yeni metni aynı yere, aynı stilde yazarak** düzenler. Görsel sonuç temizdir; ancak orijinal karakterler yamanın altında dosyanın içinde durmaya devam eder. Hassas bir bilgiyi *gerçekten yok etmeniz* (karartma/redaksiyon) gerekiyorsa buna güvenmeyin — özel bir redaksiyon aracı kullanın ya da sonucu "PDF olarak yazdır" ile düzleştirin.

### 💡 Geliştiriciden Not

Bu projeyi, verilerinizi satmak ya da sizi her ay kredi kartınızdan para çeken bir abonelik modeline hapsetmek için yapmadım. Yazdım çünkü teknolojinin insanları sömürmek için değil, güçlendirmek ve hayatı kolaylaştırmak için var olması gerektiğine bütün kalbimle inanıyorum.

Özel belgelerinizin üçüncü şahısların sunucularında gezmediğini, kendi verinizin tam kontrolünü elinize aldığınızı bilmek bana yeter. Bu bir amme hizmetidir ve karşılığında beklediğim tek şey yalnızca içten bir "Teşekkür".

*İsyankar bir ruhla, insanlık için kodlandı —* **A. Özcan**
