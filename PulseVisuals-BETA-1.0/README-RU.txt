PulseVisuals BETA 1.0 — исходный проект
Minecraft: 1.21.11 | Fabric | Java 21

ВАЖНО:
Это папка ИСХОДНОГО ПРОЕКТА, а не готовый .jar. Её нельзя просто положить в .minecraft/mods.
Сначала нужно собрать мод через Gradle.

СБОРКА НА WINDOWS:
1. Установи Java JDK 21.
2. Установи IntelliJ IDEA Community.
3. Открой IntelliJ IDEA → Open → выбери папку PulseVisuals-BETA-1.0.
4. Подожди, пока Gradle загрузит Minecraft и зависимости (нужен интернет).
5. Открой вкладку Gradle → Tasks → build → build.
   Либо в терминале IntelliJ выполни: gradle build
6. Готовый файл появится в build/libs/ (имя начинается с pulsevisuals).

УСТАНОВКА:
Скопируй полученный .jar в папку .minecraft/mods.
Для запуска нужны Fabric Loader для Minecraft 1.21.11 и Fabric API той же версии.

УПРАВЛЕНИЕ:
Right Shift — открыть/закрыть меню.

ОГРАНИЧЕНИЯ БЕТА:
Это ранний каркас ClickGUI. Кнопки пока переключают состояния интерфейса;
эффекты FullBright, HUD и дополнительные визуальные эффекты ещё не реализованы.
Проверяй мод сначала в отдельном профиле/копии игры и делай резервные копии миров.

Версии зависимостей указаны в gradle.properties и build.gradle.
