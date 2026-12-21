#!/usr/bin/env bash
set -euo pipefail

UNITY_EDITOR="${UNITY_EDITOR:-}"

if [[ -z "$UNITY_EDITOR" ]]; then
  for candidate in \
    "/opt/Unity/Editor/Unity" \
    "/opt/unity/Editor/Unity" \
    "/usr/bin/unity-editor"; do
    if [[ -x "$candidate" ]]; then
      UNITY_EDITOR="$candidate"
      break
    fi
  done
fi

if [[ -z "$UNITY_EDITOR" || ! -x "$UNITY_EDITOR" ]]; then
  echo "Unity editor not found. Set UNITY_EDITOR to your Unity executable." >&2
  exit 1
fi

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
export GRADLE_USER_HOME="$PROJECT_DIR/.gradle-home"
mkdir -p "$GRADLE_USER_HOME/init.d"
cp "$PROJECT_DIR/gradle-init.gradle" "$GRADLE_USER_HOME/init.d/unity.gradle"

"$UNITY_EDITOR" \
  -batchmode \
  -quit \
  -projectPath "$PROJECT_DIR" \
  -executeMethod AndroidBuild.BuildApk \
  -androidSDKPath "${ANDROID_SDK_ROOT:-/home/loghman/tools/mobile/android/sdk}" \
  -androidNDKPath "${ANDROID_NDK_ROOT:-/home/loghman/tools/mobile/android/sdk/ndk/27.1.12297006}" \
  -JdkPath "${JAVA_HOME:-/home/loghman/Unity/Hub/Editor/2022.3.62f1/Editor/Data/PlaybackEngines/AndroidPlayer/OpenJDK}" \
  -logFile -
