# MaciejClient (szkielet moda, Fabric 1.21.4)

## Jak zbudowac
1. Wejdz na https://fabricmc.net/develop i wygeneruj pusty projekt: Minecraft 1.21.4, Yarn, Java 21.
   Z niego potrzebujesz folderow `gradle/` i plikow `gradlew`, `gradlew.bat` (wrapper).
2. Skopiuj je do tego folderu (lub skopiuj `src/`, `build.gradle`, `gradle.properties`, `settings.gradle` do wygenerowanego projektu).
3. W terminalu: `./gradlew build` (Windows: `gradlew.bat build`).
   Gotowy plik: `build/libs/maciejclient-1.0.0.jar` -> do folderu `mods` razem z Fabric API.
   Do testow: `./gradlew runClient`.

## W grze
Prawy Shift otwiera ClickGUI. Klik na przelacznik wlacza modul, klik na nazwe pokazuje ustawienia.

## Nowy modul
1. Skopiuj `module/impl/ExampleModule.java`, zmien nazwe i logike.
2. Dodaj `register(new TwojModul());` w `ModuleManager.init()`.

Uwaga: kod nie byl kompilowany, jesli Gradle zglosi blad, wklej go do czatu.
