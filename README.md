# FIGURA LAB

Android-приложение на Kotlin с Material Design 3 для расчёта ИМТ и суточной калорийности.

## Возможности

- **Калькулятор ИМТ** — расчёт индекса массы тела и категории по классификации ВОЗ
- **Калькулятор калорий** — формула Mifflin-St Jeor с учётом уровня активности
- Светлая и тёмная тема (следует системным настройкам)
- Русский интерфейс
- Валидация ввода
- Нижняя навигация между экранами

## Требования

- Android Studio Ladybug (2024.2.1) или новее
- JDK 17
- Android SDK 35

## Открытие проекта

1. Запустите Android Studio
2. **File → Open** → выберите папку `figura-lab-imt`
3. Дождитесь синхронизации Gradle (Android Studio скачает зависимости автоматически)

## Сборка APK

### Через Android Studio

1. **Build → Build Bundle(s) / APK(s) → Build APK(s)**
2. Готовый APK: `app/build/outputs/apk/debug/app-debug.apk`

### Через командную строку

```bash
# Windows
gradlew.bat assembleDebug

# macOS / Linux
./gradlew assembleDebug
```

Release-сборка:

```bash
gradlew.bat assembleRelease
```

## Запуск на устройстве

1. Подключите Android-смартфон с включённой отладкой по USB  
   или создайте эмулятор в **Device Manager**
2. Нажмите **Run** (зелёный треугольник) в Android Studio

## Структура проекта

```
app/src/main/java/com/figuralab/imt/
├── MainActivity.kt          — точка входа
├── FiguraLabApp.kt          — навигация и каркас UI
├── navigation/              — маршруты экранов
├── ui/bmi/                  — экран ИМТ
├── ui/calories/             — экран калорий
├── ui/components/           — общие компоненты
├── ui/theme/                — тема Material 3
├── model/                   — модели данных
└── util/                    — расчёты и валидация
```

## Формулы

**ИМТ:** `вес (кг) / (рост (м))²`

**BMR (Mifflin-St Jeor):**
- Мужчины: `10 × вес + 6.25 × рост − 5 × возраст + 5`
- Женщины: `10 × вес + 6.25 × рост − 5 × возраст − 161`

**Поддержание веса:** `BMR × коэффициент активности`

## Лицензия

Проект создан в учебных целях.
