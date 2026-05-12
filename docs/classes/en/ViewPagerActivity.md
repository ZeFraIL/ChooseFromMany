# Class Description: ViewPagerActivity

## 1. General Information
*   **Class Name:** ViewPagerActivity
*   **Type:** Activity (Screen with Tabs)
*   **Purpose:** This screen organizes book viewing using tabs and swiping. Each tab corresponds to a specific book language. The user can either tap the language name at the top or simply swipe the screen left or right.
*   **Interaction:** Uses `TabLayout` and `ViewPager2` for navigation.

## 3. Methods
### onCreate(Bundle savedInstanceState)
*   **Logic:**
    1. Initializes the `ViewPager2` and `TabLayout` visual components.
    2. Creates a `LanguagePagerAdapter` that provides the fragments for the pages.
    3. Uses a `TabLayoutMediator`. This is a "connector" that links tabs and pages. It ensures that when a page is swiped, the active tab at the top changes accordingly, and vice versa.

## 5. UI Interaction
*   **Component:** `ViewPager2`. Allows for smooth screen swiping.
*   **Component:** `TabLayout`. Displays a horizontal bar with section names.

## 8. Simple Explanation
**ViewPagerActivity** is like a modern magazine or photo album divided into three large sections (English, French, German). You can quickly jump to a specific section by tapping its name in the "table of contents" at the top, or simply flip through the pages one by one with your finger.
