# Class Description: LiveSearchFragment

## 1. General Information
*   **Class Name:** LiveSearchFragment
*   **Type:** Fragment (Fragment)
*   **Purpose:** This fragment implements a "live search" function. As the user types in the search field, the book list is instantly filtered to show only titles containing the entered characters. It also displays a counter of the results found.
*   **Interaction:** Receives the book list upon creation and uses an `ArrayAdapter` with an integrated filter.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| books | ArrayList<Book> | The original list of books | onCreate, onCreateView |
| adapter | ArrayAdapter<String> | An adapter that knows how to filter strings | onCreateView |

## 3. Methods
### newInstance(ArrayList<Book> books)
*   **Type:** public static
*   **Logic:** Creates a new fragment and passes the book list through a `Bundle`. This is the standard way to initialize fragments with data.

### onCreateView(...)
*   **Logic:**
    1. Initializes the input field (`EditText`) and the list (`ListView`).
    2. Creates an adapter based on the book titles.
    3. **Live Filter:** Adds a `addTextChangedListener` to the input field. With every text change, `adapter.getFilter().filter()` is called.
    4. **Callback:** After filtering is complete, the `tvFilterCount` text field is updated to show how many books remain in the list.

## 8. Simple Explanation
**LiveSearchFragment** is like an incredibly fast librarian. Before you've even finished saying the first letter of a title, they've already removed every book from the shelf that doesn't start with it. You type the second letter, and even fewer books remain. The librarian also constantly calls out the number of books that still match your description.
