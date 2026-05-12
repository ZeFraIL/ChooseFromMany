# Class Description: NavigationSection

## 1. General Information
*   **Class Name:** NavigationSection
*   **Type:** Activity (Screen with Side Menu / Drawer Layout)
*   **Purpose:** This screen implements classic navigation via a slide-out panel, also known as a "Hamburger Menu." It allows users to choose various components to test (dropdowns, autocomplete, toggles) through the side menu.
*   **Interaction:** Manages multiple fragments, replacing them in the central container based on the user's selection.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| drawerLayout | DrawerLayout | The container that allows the menu to slide in from the side | onCreate, onNavigationItemSelected, onBackPressed |

## 3. Methods
### onCreate(Bundle savedInstanceState)
*   **Logic:**
    1. Sets up the top bar (`Toolbar`).
    2. Links the side menu (`NavigationView`) with the click handler.
    3. Creates an `ActionBarDrawerToggle`. This is the special "hamburger" button that animates when the menu opens and syncs the `Toolbar` with the `DrawerLayout`.
    4. Sets the default fragment (`SpinnerCardFragment`).

### onNavigationItemSelected(MenuItem item)
*   **Logic:**
    1. Determines which menu item the user clicked.
    2. Creates the corresponding fragment (e.g., `AutocompleteFragment` or `ChipFilterFragment`).
    3. Performs the fragment replacement on the screen.
    4. Closes the side menu after the selection is made.

### onBackPressed()
*   **Logic:** If the side menu is open, the first press of the "Back" button simply closes the menu instead of exiting the entire app.

## 5. UI Interaction
*   **Components:** `DrawerLayout`, `NavigationView`, `Toolbar`.
*   **Events:** Menu item selection (`onNavigationItemSelected`).

## 8. Simple Explanation
**NavigationSection** is like a large book with tabs on the side. Instead of flipping through every page, you open the "table of contents" (slide out the menu from the left) and tap on the chapter you want. The book immediately opens to that spot. The three-line button at the top (the hamburger) is the handle you use to pull out the table of contents.
