#!/bin/bash

cat >> ~/.bashrc <<'EOF'

android-build() {
    docker run --rm -it \
        -v "$HOME/snippets/android/app-collection/call-gate:/workspace" \
        -v "$HOME/tools/mobile/android/sdk:/android-sdk" \
        -v "$HOME/.gradle:/root/.gradle" \
        -w /workspace \
        -e ANDROID_HOME=/android-sdk \
        -e ANDROID_SDK_ROOT=/android-sdk \
        java17-builder \
        ./gradlew "$@"
}
EOF

source ~/.bashrc

echo "android-build function added and loaded!"