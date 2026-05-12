# Class Description: LanguageFilterFragment

## 1. General Information
*   **Class Name:** LanguageFilterFragment
*   **Type:** Fragment (Fragment)
*   **Purpose:** This fragment implements a complex two-step filtering system. First, the user selects a language using chips. This action enables a dropdown menu that contains only the books available in that chosen language.
*   **Interaction:** Groups books by language during the initial data load.

## 3. Methods
### onCreateView(...)
*   **Logic:**
    1. Sets up the `ChipGroup` for language selection.
    2. **Chip Logic:** Clicking a language (e.g., "French") unlocks the dropdown menu (`TextInputLayout`) and populates it with titles of French books.
    3. When a specific book is selected from the dropdown, a card with its details appears at the bottom.

### loadAndGroupBooksFromXml()
*   **Logic:** Reads the XML and categorizes the books by language in the app's memory.

## 5. UI Interaction
*   **Components:** `ChipGroup`, `AutoCompleteTextView`, `MaterialCardView`.
*   **Scenario:** Select language -> Unlock book list -> Select book -> Show details.

## 8. Simple Explanation
**LanguageFilterFragment** is like visiting a large bookstore. First, you look at the directory (the chips) and pick a department, such as "Foreign Literature." Only then do you gain access to the list of shelves (the dropdown menu) belonging specifically to that department. You pick a book, and the clerk shows you its cover and description (the card).
