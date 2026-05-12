# Class Description: SideNavigationBar

## 1. General Information
*   **Class Name:** SideNavigationBar
*   **Type:** Activity (Screen with Side Navigation)
*   **Purpose:** This screen demonstrates the use of a vertical navigation bar called a `Navigation Rail`. It is typically positioned at the side of the screen and allows for quick switching between the main sections of the app.
*   **Interaction:** Works with fragments. When an item is selected on the side rail, the main content area updates to show the corresponding book list.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| booksByLanguage | Map<String, ArrayList<Book>> | Stores books grouped by language | loadAndGroupBooksFromXml, loadBookListFragment |

## 3. Methods
### onCreate(Bundle savedInstanceState)
*   **Logic:** 
    1. Initializes the UI and loads data.
    2. Finds the `NavigationRailView` (the vertical bar).
    3. Accesses the bar's Header to find the "Back" button and set its click action (`finish()`).
    4. Sets up an item selection listener: when a user taps a language icon, `loadBookListFragment` is triggered.
*   **Key Detail:** If the app is starting fresh (`savedInstanceState == null`), it defaults to selecting the English language.

### loadBookListFragment(String language)
*   **Logic:** Retrieves the book list for the chosen language and replaces the current fragment in the `side_nav_fragment_container` with a new `SimpleBookListFragment`.

## 5. UI Interaction
*   **Component:** `NavigationRailView`. This is a modern Material Design component for side navigation.
*   **Event:** `OnItemSelectedListener` — triggers when menu items are clicked.

## 8. Simple Explanation
**SideNavigationBar** is like a bookshelf with tabs stuck to the side. Instead of searching through every shelf, you just tap the "English" or "German" tab on the narrow strip at the side, and the correct shelf of books immediately appears before you in the center of the room.
