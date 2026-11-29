#!/usr/bin/env bash
set -euo pipefail
NDK="${ANDROID_NDK_HOME:-${ANDROID_NDK_ROOT:-}}"
if [[ -z "$NDK" || ! -d "$NDK/toolchains/llvm" ]]; then echo "Defina ANDROID_NDK_HOME para o NDK instalado." >&2; exit 1; fi
SRC="${PATRICIA_SRC:-third_party/Patricia}"
ENGINE="$SRC/engine"
OUT="app/src/main/jniLibs/arm64-v8a/libpatricia.so"
CLANG="$NDK/toolchains/llvm/prebuilt/linux-x86_64/bin"
mkdir -p "$(dirname "$OUT")" build/patricia
"$CLANG/aarch64-linux-android24-clang" -O3 -march=armv8-a -pthread -fPIC -c "$ENGINE/src/fathom/src/tbprobe.c" -o build/patricia/tbprobe.o
ROOT="$(pwd)"; ENGINE_ABS="$(cd "$ENGINE" && pwd)"; OUT_ABS="$(realpath -m "$OUT")"
(cd "$ENGINE_ABS" && "$CLANG/aarch64-linux-android24-clang++" -O3 -std=c++20 -ffast-math -march=armv8-a -pthread -fPIC -static-libstdc++ src/patricia.cpp "$ROOT/build/patricia/tbprobe.o" -lm -ldl -Wl,-z,max-page-size=16384 -o "$OUT_ABS")
READELF="$CLANG/llvm-readelf"; [[ -x "$READELF" ]] || READELF=readelf
echo "Dynamic dependencies for $OUT:"; "$READELF" -d "$OUT"
needed="$("$READELF" -d "$OUT" | sed -n 's/.*Shared library: \[\([^]]*\)\].*/\1/p' | sort -u)"
unexpected="$(printf '%s\n' "$needed" | grep -Ev '^(libc\.so|libm\.so|libdl\.so)$' || true)"
if [[ -n "$unexpected" ]]; then echo "Dependências dinâmicas inesperadas: $unexpected" >&2; exit 1; fi
