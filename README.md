# CleanDesk

CleanDesk ist die mitgelieferte HTML-Homescreen-App als eigenständige Android-App mit WebView. Nach der Installation erscheint das App-Symbol auf dem Homescreen; ein Claude-Abo oder eine Claude-Oberfläche wird nicht benötigt.

## Fertige APK

[CleanDesk-debug.apk herunterladen](dist/CleanDesk-debug.apk)

Die APK ist ein Debug-Build und mit einem Debug-Schlüssel signiert. Beim ersten Installieren musst du auf Android möglicherweise die Installation aus unbekannten Quellen für diesen Datei-Manager oder Browser erlauben.

## Projekt bauen

Voraussetzungen: JDK 17 oder neuer und Android SDK Platform 34.

```bash
export ANDROID_HOME=/pfad/zum/android-sdk
./gradlew assembleDebug
```

Die erzeugte APK liegt danach unter `app/build/outputs/apk/debug/app-debug.apk`.

## Projektstruktur

- `app/src/main/assets/cleandesk.html`: unveränderte CleanDesk-Webanwendung
- `app/src/main/java/com/cleandesk/home/MainActivity.java`: WebView und Dateiauswahl
- `dist/CleanDesk-debug.apk`: fertige, signierte Debug-APK

Notizen, To-dos und Hintergrundbilder werden lokal im WebView gespeichert und gehen beim Deinstallieren der App verloren.
