# Установка CineSwipe

Нужен Android 7.0 (API 24) или новее. Для эмулятора используйте Android Virtual Device. Для установки с компьютера нужны Android SDK Platform Tools и доступ к устройству по ADB. На физическом устройстве включите отладку по USB и подтвердите подключение.

Распакуйте ZIP и проверьте, что SHA-256 файла `application/CineSwipe.apk` совпадает со значением в `SHA256SUMS.txt`.

```powershell
Get-FileHash .\application\CineSwipe.apk -Algorithm SHA256
adb devices -l
adb install -r .\application\CineSwipe.apk
```

Если подключено несколько устройств, добавьте `-s SERIAL` после `adb`. На телефоне также можно открыть APK в файловом менеджере и разрешить установку из этого источника.

После установки откройте CineSwipe из меню приложений и проверьте четыре вкладки нижней навигации. Для запуска установленного приложения Docker и Android Studio не требуются.

При `INSTALL_FAILED_UPDATE_INCOMPATIBLE` проверьте подпись установленной версии. Удаление прежней версии может привести к потере данных. При `INSTALL_FAILED_OLDER_SDK` проверьте версию Android. При закрытии приложения сразу после запуска проверьте `adb logcat -d -s AndroidRuntime:E` и найдите запись, соответствующую времени запуска и пакету `com.example.cineswipe`.
