BASH SOLUTION:

chmod +x setup-android-build.sh
./setup-android-build.sh
android-build assembleDebug
android-build assembleRelease
android-build clean
android-build test

------------------------------
DOCKER COMPOSE SOLUTION:

docker compose run --rm android-builder
docker compose run --rm android-builder ./gradlew clean
docker compose run --rm android-builder ./gradlew assembleRelease