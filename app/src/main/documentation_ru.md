# Документация проекта "ChooseFromMany"

Этот документ описывает ключевые классы и их назначение в проекте. Проект демонстрирует различные способы отображения списков и использования навигационных компонентов в Android.

---

## 1. Модель Данных

### `Book.java`

*   **Назначение:** Это простой класс-контейнер для данных, часто называемый POJO (Plain Old Java Object) или Модель. Он не содержит сложной логики, его единственная задача — хранить информацию об одной книге.
*   **Ключевые моменты:**
    *   Имеет три приватных поля: `title` (название), `author` (автор) и `language` (язык).
    *   Конструктор `Book(String title, String author, String language)` позволяет создавать новые объекты-книги с начальными данными.
    *   Методы `get...` (геттеры) позволяют получить данные из объекта, а `set...` (сеттеры) — изменить их.

---

## 2. Активности (Экраны)

### `MainActivity.java`

*   **Назначение:** Главный экран приложения. Служит в качестве основного меню для перехода в другие, более специализированные разделы.
*   **Ключевые моменты:**
    *   Содержит несколько кнопок (`Button`) для каждой основной секции проекта.
    *   Реализует интерфейс `View.OnClickListener` для централизованной обработки всех нажатий в одном методе `onClick`.
    *   В методе `onClick` с помощью конструкции `if-else if` определяется, какая кнопка была нажата, и создается соответствующий `Intent` для запуска новой `Activity`.

### `ListViewSection.java`, `RecyclerViewSection.java`, `ChooseComponentsSection.java`

*   **Назначение:** Это активности-контейнеры. У них у всех одинаковая структура: слева — прокручиваемый список кнопок, справа — область (`FrameLayout`) для отображения контента.
*   **Ключевые моменты:**
    *   Они демонстрируют популярный паттерн **Master-Detail**, когда на одном экране есть и список для выбора, и область для отображения деталей.
    *   При нажатии на кнопку слева, они загружают в `FrameLayout` соответствующий **фрагмент** (`Fragment`), который и содержит конкретную реализацию (например, список с иконками или с чекбоксами).

### `NavigationSection.java`

*   **Назначение:** Демонстрирует использование `Navigation Drawer` (бокового навигационного меню).
*   **Ключевые моменты:**
    *   Layout активности (`activity_navigation_section.xml`) основан на `DrawerLayout`.
    *   Использует `Toolbar` в качестве `ActionBar` для отображения иконки-"гамбургера".
    *   `ActionBarDrawerToggle` связывает `Toolbar` и `DrawerLayout`, обеспечивая анимацию и открытие/закрытие меню.
    *   Активность реализует `NavigationView.OnNavigationItemSelectedListener` для обработки нажатий на пункты в боковом меню и загрузки соответствующего фрагмента в `FrameLayout`.

### `SideNavigationBar.java`

*   **Назначение:** Демонстрирует использование `NavigationRailView` (боковой навигационной панели из Material Design 3), которая отлично подходит для планшетов.
*   **Ключевые моменты:**
    *   Layout активности содержит `NavigationRailView` слева и `FrameLayout` для контента справа.
    *   Обрабатывает нажатия на иконки в панели, загружая в `FrameLayout` фрагмент со списком книг на выбранном языке.
    *   Также обрабатывает нажатие на кнопку "назад", которая находится в "шапке" (`headerLayout`) панели.

### `ViewPagerActivity.java`

*   **Назначение:** Демонстрирует использование `ViewPager2` и `TabLayout` для создания свайпаемых вкладок.
*   **Ключевые моменты:**
    *   Использует `TabLayoutMediator` для связи `TabLayout` и `ViewPager2`.
    *   `LanguagePagerAdapter` (кастомный адаптер) поставляет нужный фрагмент для каждой вкладки.

### `WheelPickerSection.java` и `ListWithPickersActivity.java`

*   **Назначение:** Демонстрируют использование `NumberPicker` (колеса выбора).
*   `WheelPickerSection`: Использует один `NumberPicker` как основной элемент управления для фильтрации списка.
*   `ListWithPickersActivity`: Показывает, как использовать `NumberPicker` **внутри** каждого элемента `ListView`, и как сохранять его состояние при прокрутке.

### `CircularListActivity.java`

*   **Назначение:** Демонстрирует создание полностью кастомного `View` с использованием `Canvas` (холста).
*   **Ключевые моменты:**
    *   Не использует стандартные `ListView` или `RecyclerView`.
    *   Вся логика отрисовки и обработки жестов находится в классе `CircularListView`.

---

## 3. Кастомные View

### `CircularListView.java`

*   **Назначение:** Кастомный `View`, который рисует список названий книг по кругу и позволяет вращать его.
*   **Ключевые моменты:**
    *   `onDraw(Canvas canvas)`: Главный метод, где происходит вся "магия". Он вычисляет координаты для каждого элемента на окружности и рисует текст с помощью `canvas.drawText()`.
    *   `onTouchEvent(MotionEvent event)`: Обрабатывает жесты пользователя. Отличает короткое нажатие (тап) от свайпа (перетаскивания), позволяя и вращать "колесо", и нажимать на элементы.
    *   **Интерфейс `OnItemClickListener`**: Позволяет `View` "сообщить" активности, что на элемент нажали, отделяя логику отрисовки от логики обработки нажатий.

---

## 4. Фрагменты (`Fragment`) и их Адаптеры (`Adapter`)

Здесь описаны фрагменты и адаптеры, которые загружаются в `FrameLayout`'ы наших активностей-контейнеров.

### Для `ListView`:

*   `SimpleListFragment`: Простой список с `ArrayAdapter`.
*   `IconListFragment` и `IconAuthorAdapter`: Список с иконкой и текстом, требует кастомного адаптера для связывания данных с двумя `TextView`.
*   `ChecklistFragment`: Список с чекбоксами. Использует `ListView` в режиме `CHOICE_MODE_MULTIPLE`.
*   `CustomListFragment` и `CustomBookAdapter`: Список с полностью кастомным дизайном для каждого элемента.
*   `LiveSearchFragment`: Демонстрирует фильтрацию списка в реальном времени с помощью `EditText` и `TextWatcher`.
*   `ContextMenuFragment`: Показывает, как создавать контекстное меню (по долгому нажатию) для элементов `ListView`.
*   `ListWithButtonsFragment` и `BookWithButtonsAdapter`: Список, где каждый элемент содержит кликабельные кнопки.
*   `ExpandableListFragment` и `ExpandableBookAdapter`: "Раскрывающийся" список, где по клику появляется дополнительная информация.
*   `DragDropListFragment` и `DragDropAdapter`: Демонстрирует перетаскивание (Drag & Drop) элементов для изменения их порядка.

### Для `RecyclerView`:

*   `RecyclerViewFragment` и `BookRecyclerAdapter`: Демонстрация `RecyclerView` с `LinearLayoutManager` (вертикальная/горизонтальная прокрутка).
*   `GridRecyclerViewFragment` и `BookGridAdapter`: Демонстрация `GridLayoutManager` (сетка) и `SpanSizeLookup` (объединение ячеек).
*   `StaggeredGridFragment` и `BookStaggeredGridAdapter`: Демонстрация `StaggeredGridLayoutManager` (асимметричная сетка, как в Pinterest).
*   `AnimatorFragment`: Показывает, как работают анимации `DefaultItemAnimator` при добавлении/удалении элементов.
*   `SwipeDismissFragment`: Демонстрирует удаление элемента свайпом с помощью `ItemTouchHelper`.

### Для `ChooseComponentsSection` и `NavigationSection`:

*   `SpinnerCardFragment`, `AutocompleteFragment`, `LanguageFilterFragment`, `ToggleGroupFragment`, `ChipFilterFragment`, `RadioFilterFragment`: Каждый из этих фрагментов демонстрирует работу одного конкретного Material-компонента в связке со списком или карточкой.
*   `ToggleableFieldsAdapter`: Специальный адаптер, который умеет на лету менять видимость полей в `RecyclerView`.
*   `BottomNavigationFragment`: Фрагмент-контейнер, который сам управляет `BottomNavigationView` и переключает **дочерние** фрагменты.
*   `BookListFragment` и `SimpleBookListFragment`: Универсальные фрагменты для отображения списков, которые переиспользуются в разных частях приложения.
