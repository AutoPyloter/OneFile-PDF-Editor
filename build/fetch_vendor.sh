#!/bin/sh
# Downloads the pinned libraries into build/vendor (needed only to rebuild index.html).
set -e
cd "$(dirname "$0")"; mkdir -p vendor tmp; cd tmp
npm pack pdf-lib@1.17.1 pdfjs-dist@3.11.174 @pdf-lib/fontkit@1.1.1 --silent
for f in *.tgz; do tar xzf "$f"; mv package "${f%.tgz}"; done
cp pdf-lib-1.17.1/dist/pdf-lib.min.js ../vendor/
cp pdfjs-dist-3.11.174/build/pdf.min.js pdfjs-dist-3.11.174/build/pdf.worker.min.js ../vendor/
cp pdf-lib-fontkit-1.1.1/dist/fontkit.umd.min.js ../vendor/
cd .. && rm -rf tmp && echo "vendor ready"
