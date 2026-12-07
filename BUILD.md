# Сборка APK CineSwipe

Исходники и конфигурация сборки хранятся в [репозитории CineSwipe](https://github.com/vaverk1n/CineSwipe). Для повторения сборки используйте коммит, указанный в отчёте к комплекту поставки.

## Docker

Запустите Docker с Linux-контейнерами и выполните из корня репозитория:

```powershell
docker build -t cineswipe-android-builder .
docker compose config --quiet
docker compose up -d --force-recreate
docker compose wait artifact-checker
docker compose ps -a
docker compose logs android-builder artifact-checker
```

Сборщик выполняет `assembleDebug` и копирует APK в именованный том `apk-data`. Nginx читает том и публикует файл на локальном интерфейсе. Сервис проверки скачивает APK по сети Compose и выводит размер и SHA-256.

```powershell
$apk = 'app/build/outputs/apk/debug/app-debug.apk'
Get-FileHash $apk -Algorithm SHA256
$download = Join-Path ([IO.Path]::GetTempPath()) "CineSwipe-$([guid]::NewGuid()).apk"
curl.exe --fail --output $download http://127.0.0.1:8080/app-debug.apk
if ($LASTEXITCODE -ne 0) { throw 'Не удалось скачать APK' }
Get-FileHash $download -Algorithm SHA256
```

Сравните суммы обеих копий. Для остановки контейнеров используйте `docker compose stop`, чтобы сохранить тома и кэш Gradle.

## Локальная сборка

С установленными JDK и Android SDK Platform 37.0 выполните `.\gradlew.bat :app:assembleDebug`. Путь к SDK задаётся локально через Android Studio или `ANDROID_HOME`. Результат появляется по тому же пути. Проверьте APK командой `apksigner verify --verbose --print-certs` из Android SDK Build Tools. Разные ключи отладки могут давать разные подписи и контрольные суммы между независимыми сборками.
