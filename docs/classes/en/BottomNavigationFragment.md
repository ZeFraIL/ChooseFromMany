# Class Description: BottomNavigationFragment

## 1. General Information
*   **Class Name:** BottomNavigationFragment
*   **Type:** Fragment (Fragment)
*   **Purpose:** This fragment demonstrates the use of a bottom navigation bar (`BottomNavigationView`). It allows users to switch between language categories using icons located at the bottom of the screen.
*   **Interaction:** Manages child fragments by replacing them within the `bottom_nav_fragment_container`.

## 3. Methods
### onCreateView(...)
*   **Logic:**
    1. Finds the `BottomNavigationView` and sets an item selection listener for it.
    2. If the fragment is being created for the first time, it automatically loads the English book section.

### loadFragmentForLanguage(String language)
*   **Logic:** Creates a new `BookListFragment` with books in the selected language and inserts it into the bottom container.
*   **Important Detail:** It uses `getChildFragmentManager()` because it is managing fragments within another fragment (establishing a hierarchy).

## 5. UI Interaction
*   **Component:** `BottomNavigationView`. This is the standard icon bar at the bottom of the screen, familiar to users from apps like YouTube or Instagram.

## 8. Simple Explanation
**BottomNavigationFragment** is like a TV channel remote, but the buttons are at the bottom of the screen. Each button represents a different language category. Tap "French," and French books immediately appear in the main area of the screen. This is the most convenient way to navigate using only one hand.
