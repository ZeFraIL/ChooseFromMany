# Class Description: LanguagePagerAdapter

## 1. General Information
*   **Class Name:** LanguagePagerAdapter
*   **Type:** Adapter (FragmentStateAdapter)
*   **Purpose:** This adapter handles the swipable pages in a `ViewPager2`. Each page is a separate list of books in a specific language (English, French, or German).
*   **Interaction:** Used in `ViewPagerActivity`. It creates `BookListFragment` instances for each page.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| booksByLanguage | Map<String, ArrayList<Book>> | A map where books are grouped by language | createFragment |
| languages | String[] | An array of language names (defines page order) | createFragment, getItemCount |

## 3. Methods
### createFragment(int position)
*   **Type:** public
*   **Returns:** Fragment (a new page)
*   **Logic:** 
    1. Identifies the language based on the page position (0 - English, 1 - French, etc.).
    2. Retrieves the list of books for that language from the map.
    3. Creates and returns a new `BookListFragment` with that list.
*   **When called:** When the user swipes to a new page or when the app is first opened.

### getItemCount()
*   **Returns:** int (total number of pages). In this case, 3.

## 8. Simple Explanation
**LanguagePagerAdapter** is like a bookbinder who organizes a book into chapters. 
1. Chapter 1 — English books.
2. Chapter 2 — French books.
3. Chapter 3 — German books.
The adapter ensures that when you "flip" the screen, the correct "chapter" (book list) opens before you.
