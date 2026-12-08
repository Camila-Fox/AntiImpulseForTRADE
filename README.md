# AntiImpulse for TRADE

Прототип інтерфейсу програми AntiImpulse for TRADE для команди Infinity Tech
Для пристроїв Android 8.0+ (API 26+, перевірено на Android 17)

# Компіляція на NixOS або будь-якій системі з пакетним менеджером Nix

```bash
nix develop
./gradlew assembleDebug
```

# Компіляція на Windows

```powershell
winget install EclipseAdoptium.Temurin.17.JDK
sdkmanager "platforms;android-36" "build-tools;36.0.0"
sdk.dir=C\:\\Users\\<YourUser>\\AppData\\Local\\Android\\Sdk
.\gradlew.bat assembleDebug
```

# Встановлення на Андроїд

1. Перемістіть `app/build/outputs/apk/debug/app-debug.apk` на ваш Андроїд пристрій
2. Відкрийте його та за необхідності дозвольте встановлення з невідомих джерел
