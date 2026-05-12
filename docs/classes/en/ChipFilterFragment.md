# Class Description: ChipFilterFragment

## 1. General Information
*   **Class Name:** ChipFilterFragment
*   **Type:** Fragment (Part of a Screen)
*   **Purpose:** This fragment allows the user to filter a list of books by language. At the top of the screen, there are label-buttons called "Chips." When clicked, the list of books below updates instantly.
*   **Interaction:** Uses `BookRecyclerAdapter` to display the filtered list of books in a `RecyclerView`.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| allBooks | List<Book> | Holds the full list of books read from the XML file | loadBooksFromXml, filterList |
| adapter | BookRecyclerAdapter | Manages data display in the list | onCreateView, filterList |
| chipGroup | ChipGroup | Groups the language selection chips together | filterList |

## 3. Methods
### loadBooksFromXml()
*   **Type:** private
*   **Logic:** Uses `XmlPullParser` to read the `books.xml` file. It iterates through `<book>` tags, extracts the title, author, and language, and creates `Book` objects.
*   **When called:** In the `onCreate` method when the fragment is initialized.

### onCreateView(...)
*   **Logic:** 
    1. Inflates the UI from the XML layout.
    2. Configures the `RecyclerView` (sets a `LinearLayoutManager`).
    3. Attaches click listeners to the language Chips.
*   **When called:** When the Android system draws the fragment on the screen.

### filterList()
*   **Logic:** 
    1. Checks which Chips are currently "checked" by the user.
    2. Creates a new list containing only books with the selected languages (uses Java Streams for filtering).
    3. Tells the adapter to update the data shown on the screen.

## 4. Lifecycle
*   **onCreate():** Data loading happens here since it doesn't require a UI yet.
*   **onCreateView():** UI components and the list shown to the user are set up here.

## 8. Simple Explanation
**ChipFilterFragment** is like a smart bookshelf in a library. At the top of the shelf, there are three buttons: "English," "French," and "German." As soon as you press one or more buttons, an invisible assistant (the `filterList` method) quickly goes through all the books and leaves only the ones you want on the shelf.
