# TikTok Ultimate Mod — poprawka rejestracji

Minecraft Java 1.21.4, Fabric, Java 21.

Naprawiono krytyczny błąd inicjalizacji: przedmioty nie są już tworzone i rejestrowane w statycznym inicjalizatorze klasy. Są rejestrowane w `onInitialize()`, po uruchomieniu inicjalizacji moda.

## Budowanie
Wymagane JDK 21 i Gradle 8.11:
`gradle build`

Gotowy plik JAR pojawi się w `build/libs/`. GitHub Actions buduje projekt automatycznie po pushu lub ręcznie z zakładki Actions.
