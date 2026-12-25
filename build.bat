@echo off
title PhantomClient 26.3 - Fabric Mod Builder
color 0B
echo ============================================================
echo   PhantomClient v1.0 (Minecraft 26.3 / Fabric / Java 25)
echo ============================================================
echo.

where java >nul 2>nul
if %errorlevel% neq 0 (
    echo [FEHLER] Java wurde nicht gefunden!
    echo Bitte installiere JDK 25 von: https://adoptium.net/
    pause
    exit /b 1
)

echo [1/3] Gefundene Java-Version:
java -version
echo.

where gradle >nul 2>nul
if %errorlevel% neq 0 (
    if exist gradlew.bat (
        echo [2/3] Starte Gradle Wrapper Build...
        call gradlew.bat build
    ) else (
        echo [FEHLER] Gradle ist nicht installiert und kein gradlew vorhanden.
        echo Installiere Gradle 9.6+ per winget mit diesem Befehl:
        echo     winget install Gradle.Gradle
        echo Oder oeffne diesen Ordner in IntelliJ IDEA (erstellt Gradle automatisch).
        pause
        exit /b 1
    )
) else (
    echo [2/3] Starte Gradle Build fuer Minecraft 26.3...
    call gradle build
)

if %errorlevel% neq 0 (
    echo.
    echo [FEHLER] Build fehlgeschlagen! Pruefe oben die Fehlermeldung.
    echo Tipp: Stelle sicher, dass JDK 25 und Internetzugang aktiv sind.
    pause
    exit /b 1
)

echo.
echo [3/3] FERTIG! Deine fertige .jar liegt im Ordner: build\libs\
echo Ziehe die .jar (OHNE "-sources") einfach in deinen Fabric-26.3 mods-Ordner!
explorer build\libs
pause
