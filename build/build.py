"""Bundle src.html + vendor libraries + fonts into ../index.html (one self-contained file).
Run `sh fetch_vendor.sh` once first."""
import base64, json, pathlib
B = pathlib.Path(__file__).parent
src = (B / 'src.html').read_text(encoding='utf-8')
for lib in ['pdf.min.js', 'pdf-lib.min.js', 'fontkit.umd.min.js', 'pdf.worker.min.js']:
    code = (B / 'vendor' / lib).read_text(encoding='utf-8').replace('</script', '<\\/script').replace('\ufffd', '\\ufffd')
    src = src.replace(f'/*__INLINE:{lib}__*/', code)
fonts = {f.stem: base64.b64encode(f.read_bytes()).decode() for f in sorted((B / 'fonts').glob('*.ttf'))}
src = src.replace('/*__FONTS__*/', json.dumps(fonts))
out = B.parent / 'index.html'
out.write_text(src, encoding='utf-8')
print(out, out.stat().st_size, 'bytes')
