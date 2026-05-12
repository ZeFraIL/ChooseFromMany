# Class Description: AutocompleteFragment

## 1. General Information
*   **Class Name:** AutocompleteFragment
*   **Type:** Fragment (Fragment)
*   **Purpose:** This fragment demonstrates the functionality of an autocomplete text field (`AutoCompleteTextView`). When the user starts typing a book title, the app suggests matching options. After a book is selected, a card appears on the screen with its detailed description.
*   **Interaction:** Loads data from XML and uses an `ArrayAdapter` to provide suggestions.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| books | ArrayList<Book> | List of all available books | loadBooksFromXml, onCreateView |
| languageIcons | Map<String, String> | Map of flags for languages | onCreate, onCreateView |

## 3. Methods
### onCreate(Bundle savedInstanceState)
*   **Logic:** Loads the book list from resources and prepares the icon map.

### onCreateView(...)
*   **Logic:**
    1. Sets up the `AutoCompleteTextView`.
    2. Creates a list of book titles to be used for suggestions.
    3. Sets an `setOnItemClickListener`.
    4. **Selection Logic:** When the user selects a book from the suggestions, the program finds the corresponding `Book` object, populates a detailed card (`MaterialCardView`) with its info, and makes it visible (`VISIBLE`).

## 5. UI Interaction
*   **Component:** `AutoCompleteTextView`. An input field that can show a dropdown list of options.
*   **Component:** `MaterialCardView`. Used to elegantly display details of the selected book.

## 8. Simple Explanation
**AutocompleteFragment** is like the search bar in Google or a library catalog. You don't need to remember the exact title of a book. You start typing "Ni...", and the app suggests "Nineteen Eighty-Four." As soon as you tap the suggestion, an invisible librarian brings out a card with all the information about that book.
