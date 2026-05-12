# Тысячи курсов

Android-приложение для просмотра онлайн-курсов. Пользователь проходит экран входа, попадает в каталог, просматривает карточки курсов, сортирует их по дате публикации и может перейти на экран деталей. В проекте также заложены разделы избранного и профиля.

## Стек

- Kotlin, Gradle 9.3.1, Android Gradle Plugin 9.1.0
- Android SDK: `minSdk 26`, `targetSdk 36`, `compileSdk 36.1`
- XML layouts, ViewBinding, AppCompat, Fragment KTX
- Lifecycle ViewModel/LiveData, Kotlin Coroutines и Flow
- Navigation Component и Material Components
- Koin для dependency injection
- Retrofit 3, OkHttp Logging Interceptor, Gson Converter
- AdapterDelegates4, RecyclerView, DiffUtil
- JUnit, AndroidX Test, Espresso

## Архитектура

Проект разбит на Gradle-модули:

- `app` - `MainActivity`, главный navigation graph, bottom navigation, запуск Koin.
- `core-network` - Retrofit API, OkHttp-клиент, сетевые модели.
- `core-ui` - общие UI-компоненты, adapter delegates, item-модели, ресурсы и утилиты.
- `domain` - доменная модель `CourseDTO`.
- `data` - use case получения курсов и маппинг сетевых моделей в доменные.
- `feature-auth` - экран входа.
- `feature-courses` - каталог курсов и экран деталей.
- `feature-favorites` - раздел избранного.
- `feature-profile` - раздел профиля.

Поток данных каталога:

```text
CoursesFragment -> CoursesViewModel -> GetCoursesUseCase -> ApiService
    -> CoursesResponseBody -> CourseDTO -> CourseItem -> RecyclerView
```

## Бизнес-логика

### Авторизация

`AuthViewModel` локально проверяет email и пароль. Для тестового входа подходит любой email валидного формата, например `test@example.com`, и любой непустой пароль. Кнопка входа активируется только при валидных данных.

После входа `MainActivity` переводит пользователя из `AuthFragment` в граф курсов и удаляет авторизацию из back stack. Кнопки VK и Одноклассников открывают внешние ссылки через общий browser handler.

### Каталог курсов

`CoursesViewModel` загружает список курсов при старте экрана. Данные приходят из Google Drive JSON-файла через Retrofit и содержат id, название, описание, цену, рейтинг, дату старта, флаг избранного и дату публикации.

Data-слой отбрасывает невалидные курсы без `id` или `title`. Остальные поля считаются опциональными и передаются дальше как nullable-значения.

### Сортировка и отображение

`sortCoursesByDate()` сортирует текущий список по `publishDate` в порядке убывания. Дата ожидается в ISO-формате `yyyy-MM-dd`; некорректная дата не роняет приложение.

Карточка курса показывает обложку, рейтинг, дату старта в формате `dd MMMM yyyy`, название, описание, цену в рублях и состояние избранного. Список построен на `AsyncListDifferDelegationAdapter`, UI-модель `CourseItem` создается из `CourseDTO`.

### Избранное, детали и профиль

В карточке уже есть обработчик избранного и метод `toggleFavorite(itemId: Int)`, но сохранение состояния пока не реализовано.

Экран деталей подключен к навигации и открывается из списка, но выбранный курс туда пока не передается. Модуль профиля содержит отдельный экран и заготовки сценариев поддержки, настроек, выхода и списка курсов пользователя.

## Навигация

Стартовый экран - `AuthFragment`. После входа пользователь попадает в `courses_nav_graph`.

Bottom navigation:

- `Главная` - каталог курсов;
- `Избранное` - сохраненные курсы;
- `Аккаунт` - профиль пользователя.

На экране авторизации bottom navigation скрывается.

## Запуск

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
./gradlew :app:compileDebugKotlin
```

## Точки развития

- Сохранение избранных курсов.
- Передача выбранного курса на экран деталей.
- Loading/error-состояния для каталога.
- Локальное хранилище пользовательского состояния.
- Unit-тесты для ViewModel и маппинга.
