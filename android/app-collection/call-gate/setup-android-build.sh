#!/bin/bash

cat >> ~/.bashrc <<'EOF'

android-build() {
    docker run --rm -it \
        -v "$HOME/projects/MyAndroidApp:/workspace" \
        -v "$HOME/Android/Sdk:/android-sdk" \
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