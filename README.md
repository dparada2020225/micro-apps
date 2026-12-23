# micro-apps

Micro apps diarias de Denil.

- `android/<app>/`: cada app Android es un proyecto Gradle independiente (Kotlin + Jetpack Compose).
  Al hacer push a `main`, el workflow **Android APK** compila el APK debug de cada carpeta que cambió
  y lo sube como artifact (`<app>-apk`). También se puede correr a mano desde la pestaña Actions.
- `web/<app>/`: apps web.

| Fecha | App | Tipo | De qué trata |
|---|---|---|---|
| 2026-12-23 | [Verbo Rápido](android/verbo-rapido) | Android | Quiz de verbos irregulares en inglés (past simple y past participle) con racha y récord. |
