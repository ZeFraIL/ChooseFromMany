# Class Description: BookRecyclerAdapter

## 1. General Information
*   **Class Name:** BookRecyclerAdapter
*   **Type:** Adapter (RecyclerView.Adapter)
*   **Purpose:** This class manages the display of the book list in a `RecyclerView`. It is responsible for creating visual cells, filling them with book data, and handling item clicks.
*   **Interaction:** Used in many fragments (e.g., `RecyclerViewFragment`, `ChipFilterFragment`) to render the list of books.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| context | Context | Reference to the app environment (needed for UI creation) | Constructor, onCreateViewHolder, AlertDialog |
| books | ArrayList<Book> | The list of books to be displayed | onBindViewHolder, updateList, getItemCount |
| languageIcons | Map<String, String> | A map to link a language name to a flag emoji | Constructor, onBindViewHolder |

## 3. Methods
### onCreateViewHolder(...)
*   **Type:** public
*   **Logic:** Creates a new `ViewHolder` object. It "inflates" the XML layout (`custom_list_item`) and turns it into a Java object that holds references to the text fields.
*   **When called:** When the system needs to create a new empty cell for the list.

### onBindViewHolder(...)
*   **Type:** public
*   **Logic:** "Binds" the data of a specific book to the created cell.
    - Sets the author, title, language, and flag.
    - Adds a click listener to the title: clicking it opens an `AlertDialog` with detailed info.
*   **When called:** When a cell becomes visible on the screen and needs to be populated with data.

### updateList(ArrayList<Book> newBooks)
*   **Type:** public
*   **Logic:** Completely updates the book list. Clears old data, adds new data, and tells the list to redraw itself (`notifyDataSetChanged`).
*   **When called:** For example, when applying filters (in `ChipFilterFragment`).

## 8. Simple Explanation
**BookRecyclerAdapter** is like a shop display manager. 
1. `onCreateViewHolder`: The manager builds an empty display case (the frame).
2. `onBindViewHolder`: The manager takes a product (a book) from the warehouse and neatly arranges it in the case, adding labels and a country flag.
3. If a customer clicks on the title, the manager shows them a detailed info card.
