# Todo

Android-приложение для управления задачами на **Kotlin** и **Jetpack Compose**. Построено по принципам **Clean Architecture** и разделено на три Gradle-модуля: `app`, `domain`, `data`.

<!--
Добавь скриншоты в папку docs/screenshots и раскомментируй:

| Todo | Completed | Settings |
|------|-----------|----------|
| <img src="docs/screenshots/todo.png" width="240"> | <img src="docs/screenshots/completed.png" width="240"> | <img src="docs/screenshots/settings.png" width="240"> |
-->

## Возможности

- **Список задач (Todo)**: добавление через диалог, редактирование названия, отметка о выполнении, удаление.
- **Выполненные задачи (Completed)**: отдельный экран, возврат задачи в активные, удаление всех выполненных с подтверждением.
- **Поиск** по названию на каждом из двух экранов. Результаты обновляются в реальном времени по мере ввода.
- **Настройки темы**: системная, светлая или тёмная тема; динамические цвета (Material You) на Android 12+.
- Все данные хранятся локально и сохраняются между запусками: задачи в **Room**, настройки темы в **DataStore**.

## Технологии

| Область | Стек |
|---|---|
| Язык | Kotlin 2.0 |
| UI | Jetpack Compose, Material 3, Navigation Compose |
| Архитектура | Clean Architecture (модули `app` / `domain` / `data`), MVVM, use case'ы |
| Асинхронность | Kotlin Coroutines, Flow, StateFlow |
| Хранение данных | Room (SQLite) + KSP, DataStore Preferences |
| DI | Koin |
| Сборка | Gradle (Kotlin DSL), version catalog (`libs.versions.toml`) |
| Платформа | minSdk 24, targetSdk 34, JDK 17 |

## Архитектура

```
┌───────────────────────────────────────────────────────┐
│ app (presentation)                                    │
│   Compose-экраны, диалоги, MainViewModel, тема,       │
│   Koin-модули                                         │
└──────────────────────────┬────────────────────────────┘
                           │ зависит от
┌──────────────────────────▼────────────────────────────┐
│ domain  (чистый Kotlin/JVM, без Android-зависимостей) │
│   модели, интерфейсы репозиториев, use case'ы         │
└──────────────────────────▲────────────────────────────┘
                           │ реализует интерфейсы
┌──────────────────────────┴────────────────────────────┐
│ data                                                  │
│   репозитории, мапперы, TaskStorage / ThemeStorage,   │
│   Room (TaskDao, AppDatabase), DataStore              │
└───────────────────────────────────────────────────────┘
```

- **`domain`** не зависит от Android: подключена только библиотека корутин. Здесь лежат модели (`Task`, `ThemeConfiguration`), интерфейсы `TaskRepository` и `ThemeRepository` и отдельный use case на каждое действие (`AddTaskUseCase`, `SearchTodoTasksUseCase`, `DeleteCompletedTasksUseCase` и т. д.).
- **`data`** реализует репозитории поверх абстракций хранилища (`TaskStorage`, `ThemeStorage`), которые скрывают Room и DataStore. Между сущностями БД и доменными моделями данные преобразуют мапперы.
- **`app`** содержит Compose-интерфейс и `MainViewModel`. Он превращает `Flow` из use case'ов в `StateFlow` с `SharingStarted.WhileSubscribed(5000)`, а поиск реализован через `flatMapLatest` по изменяемому поисковому запросу.
- Зависимости собираются в трёх Koin-модулях: `appModule`, `domainModule`, `dataModule`.

### Оптимизация рекомпозиций

В Compose списки задач передаются через собственную обёртку `ImmutableList`: классы из модулей без Compose-плагина не считаются стабильными, и без обёртки экраны лишний раз перерисовываются. Рекомпозиции я проверял с помощью библиотеки [Rebugger](https://github.com/theapache64/rebugger).

## Сборка и запуск

Требования: Android Studio (Koala или новее) и JDK 17.

```bash
git clone https://github.com/TheShamil/Todo.git
cd Todo
./gradlew assembleDebug
```

Или откройте проект в Android Studio, дождитесь синхронизации Gradle и запустите конфигурацию `app` на эмуляторе или устройстве с Android 7.0 (API 24) и выше. Debug-APK появится в `app/build/outputs/apk/debug/`.

## Структура проекта

```
Todo/
├── app/        # UI (Compose), ViewModel, тема, DI
├── domain/     # модели, интерфейсы репозиториев, use case'ы
├── data/       # Room, DataStore, реализации репозиториев
└── gradle/libs.versions.toml
```

## Планы

- Unit-тесты для use case'ов и репозиториев.
- Приоритеты и сроки задач.
- Миграции Room при изменении схемы БД.
