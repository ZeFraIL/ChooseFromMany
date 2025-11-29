# "ChooseFromMany" Project Documentation

This document describes the key classes and their purpose within the project. The project demonstrates various ways to display lists and use navigation components in Android.

---

## 1. Data Model

### `Book.java`

*   **Purpose:** This is a simple data container class, often called a POJO (Plain Old Java Object) or a Model. It contains no complex logic; its sole purpose is to hold information about a single book.
*   **Key Points:**
    *   It has three private fields: `title`, `author`, and `language`.
    *   The constructor `Book(String title, String author, String language)` allows creating new book objects with initial data.
    *   `get...` methods (getters) are used to retrieve data from an object, while `set...` methods (setters) are used to change it.

---

## 2. Activities (Screens)

### `MainActivity.java`

*   **Purpose:** The main screen of the application. It serves as the primary menu to navigate to other, more specialized sections.
*   **Key Points:**
    *   Contains several `Button`s for each main section of the project.
    *   Implements the `View.OnClickListener` interface for centralized handling of all button clicks in a single `onClick` method.
    *   In the `onClick` method, an `if-else if` structure determines which button was pressed and creates the corresponding `Intent` to launch a new `Activity`.

### `ListViewSection.java`, `RecyclerViewSection.java`, `ChooseComponentsSection.java`

*   **Purpose:** These are container activities. They all share the same structure: a scrollable list of buttons on the left and a content area (`FrameLayout`) on the right.
*   **Key Points:**
    *   They demonstrate the popular **Master-Detail** pattern, where a single screen contains both a list for selection and an area to display details.
    *   When a button on the left is clicked, they load the corresponding **Fragment** into the `FrameLayout`, which contains the specific implementation (e.g., a list with icons or checkboxes).

### `NavigationSection.java`

*   **Purpose:** Demonstrates the use of a `Navigation Drawer` (a sliding side menu).
*   **Key Points:**
    *   The activity's layout (`activity_navigation_section.xml`) is based on `DrawerLayout`.
    *   It uses a `Toolbar` as its `ActionBar` to display the "hamburger" icon.
    *   An `ActionBarDrawerToggle` links the `Toolbar` and `DrawerLayout`, providing the animation and handling the opening/closing of the menu.
    *   The activity implements `NavigationView.OnNavigationItemSelectedListener` to handle clicks on menu items and load the appropriate fragment into the `FrameLayout`.

### `SideNavigationBar.java`

*   **Purpose:** Demonstrates the use of `NavigationRailView` (a Material Design 3 side navigation bar), which is ideal for tablets and landscape orientation.
*   **Key Points:**
    *   The activity's layout contains a `NavigationRailView` on the left and a `FrameLayout` for content on the right.
    *   It handles clicks on the rail's icons, loading a fragment with a list of books for the selected language into the `FrameLayout`.
    *   It also handles the click on the back button located in the `headerLayout` of the rail.

### `ViewPagerActivity.java`

*   **Purpose:** Demonstrates the use of `ViewPager2` and `TabLayout` to create swipeable tabs.
*   **Key Points:**
    *   Uses `TabLayoutMediator` to link the `TabLayout` and `ViewPager2`.
    *   `LanguagePagerAdapter` (a custom adapter) provides the correct fragment for each tab.

### `WheelPickerSection.java` & `ListWithPickersActivity.java`

*   **Purpose:** Demonstrate the use of `NumberPicker` (a selection wheel).
*   `WheelPickerSection`: Uses a single `NumberPicker` as the main control to filter a list.
*   `ListWithPickersActivity`: Shows how to use a `NumberPicker` **inside** each `ListView` item and how to persist its state during scrolling.

### `CircularListActivity.java`

*   **Purpose:** Demonstrates creating a fully custom `View` using the `Canvas`.
*   **Key Points:**
    *   Does not use standard `ListView` or `RecyclerView`.
    *   All drawing and gesture handling logic is contained within the `CircularListView` class.

---

## 3. Custom Views

### `CircularListView.java`

*   **Purpose:** A custom `View` that draws a list of book titles in a circle and allows it to be rotated.
*   **Key Points:**
    *   `onDraw(Canvas canvas)`: The main method where all the "magic" happens. It calculates the coordinates for each item on a circle and draws the text using `canvas.drawText()`.
    *   `onTouchEvent(MotionEvent event)`: Handles user gestures. It distinguishes between a short tap and a swipe (drag), allowing both wheel rotation and item clicks.
    *   **`OnItemClickListener` Interface**: Allows the `View` to "notify" the activity that an item has been clicked, separating the drawing logic from the click handling logic.

---

## 4. Fragments and their Adapters

These are the fragments and adapters loaded into the `FrameLayout`s of our container activities.

### For `ListView`:

*   `SimpleListFragment`: A basic list with a standard `ArrayAdapter`.
*   `IconListFragment` & `IconAuthorAdapter`: A list with an icon and text, requiring a custom adapter to bind data to two `TextView`s.
*   `ChecklistFragment`: A list with checkboxes, using `ListView` in `CHOICE_MODE_MULTIPLE`.
*   `CustomListFragment` & `CustomBookAdapter`: A list with a fully custom design for each item.
*   `LiveSearchFragment`: Demonstrates real-time list filtering using an `EditText` and `TextWatcher`.
*   `ContextMenuFragment`: Shows how to create a context menu (on long-press) for `ListView` items.
*   `ListWithButtonsFragment` & `BookWithButtonsAdapter`: A list where each item contains clickable buttons.
*   `ExpandableListFragment` & `ExpandableBookAdapter`: An "expandable" list where clicking an item reveals more details.
*   `DragDropListFragment` & `DragDropAdapter`: Demonstrates Drag & Drop functionality to reorder items.

### For `RecyclerView`:

*   `RecyclerViewFragment` & `BookRecyclerAdapter`: Demonstrates `RecyclerView` with a `LinearLayoutManager` (vertical/horizontal scrolling).
*   `GridRecyclerViewFragment` & `BookGridAdapter`: Demonstrates `GridLayoutManager` (a grid) and `SpanSizeLookup` (spanning multiple columns).
*   `StaggeredGridFragment` & `BookStaggeredGridAdapter`: Demonstrates `StaggeredGridLayoutManager` (a masonry-like grid, similar to Pinterest).
*   `AnimatorFragment`: Shows how `DefaultItemAnimator` animations work when adding/removing items.
*   `SwipeDismissFragment`: Demonstrates item removal via a swipe gesture using `ItemTouchHelper`.

### For `ChooseComponentsSection` & `NavigationSection`:

*   `SpinnerCardFragment`, `AutocompleteFragment`, `LanguageFilterFragment`, `ToggleGroupFragment`, `ChipFilterFragment`, `RadioFilterFragment`: Each of these fragments demonstrates a specific Material Component working in conjunction with a list or a card.
*   `ToggleableFieldsAdapter`: A special adapter that can change the visibility of fields in a `RecyclerView` on the fly.
*   `BottomNavigationFragment`: A container fragment that manages a `BottomNavigationView` and switches between **child** fragments.
*   `BookListFragment` & `SimpleBookListFragment`: Universal fragments for displaying lists, reused in different parts of the application.
