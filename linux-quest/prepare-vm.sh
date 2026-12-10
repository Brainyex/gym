#!/usr/bin/env bash
set -euo pipefail
out="$1"
mkdir -p "$out"
get(){ curl --fail --location --retry 3 --max-time 180 "$1" -o "$out/$2"; test -s "$out/$2"; }
release=https://github.com/copy/v86/releases/download/latest
get "$release/libv86.js" libv86.js
get "$release/v86.wasm" v86.wasm
# Some WebViews may need the non-optimized WASM fallback.
if ! curl --fail --location --retry 2 "$release/v86-fallback.wasm" -o "$out/v86-fallback.wasm"; then cp "$out/v86.wasm" "$out/v86-fallback.wasm"; fi
get https://raw.githubusercontent.com/copy/v86/master/bios/seabios.bin seabios.bin
get https://raw.githubusercontent.com/copy/v86/master/bios/vgabios.bin vgabios.bin
get https://i.copy.sh/buildroot-bzimage68.bin linux.bin
get https://raw.githubusercontent.com/copy/v86/master/LICENSE V86-LICENSE.txt
get https://raw.githubusercontent.com/copy/v86/master/LICENSE.MIT V86-LICENSE-MIT.txt
archive=$(mktemp)
trap 'rm -f "$archive"' EXIT
curl -fsSL --retry 3 https://registry.npmjs.org/@xterm/xterm/-/xterm-5.5.0.tgz -o "$archive"
echo "bd954fa721872170188cc5d7e83e88db3c83c9a18a4e8d24c2783d26491f59d2  $archive" | sha256sum -c -
tar -xOf "$archive" package/lib/xterm.js > "$out/xterm.js"
tar -xOf "$archive" package/LICENSE > "$out/XTERM-LICENSE.txt"
(cd "$out"; sha256sum *.bin *.wasm *.js > SHA256SUMS.txt)
