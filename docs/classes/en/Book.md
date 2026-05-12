# Class Description: Book

## 1. General Information
*   **Class Name:** Book
*   **Type:** Normal Class (Data Model / POJO)
*   **Purpose:** This class represents a data model for a book. It stores basic information: title, author, and language.
*   **Interaction:** Objects of this class are created when reading data (e.g., from XML) and passed to list adapters to be displayed on the screen.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| title | String | Stores the book title | getTitle, setTitle methods |
| author | String | Stores the author's name | getAuthor, setAuthor methods |
| language | String | Stores the language of the book | getLanguage, setLanguage methods |

## 3. Methods
### Constructor: Book
*   **Type:** public
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | title | String | Title |
    | author | String | Author |
    | language | String | Language |
*   **Logic:** Initializes a new book instance and sets the provided data.
*   **When called:** When a new book object is created in the code.

### Getters and Setters
*   **Type:** public
*   **Logic:** Provide safe access to modify or retrieve field values.
*   **Why:** Encapsulation — protecting data from direct, uncontrolled access.

### toString()
*   **Type:** public (Override)
*   **Returns:** String
*   **Logic:** Converts the object into a readable string format. Useful for debugging.

## 7. General Logic
This class acts as a data "container." It doesn't perform complex actions; it simply holds information so other parts of the program can use it.

## 8. Simple Explanation
Think of a library card where you write the book's title, who wrote it, and what language it's in. The **Book** class is that card. When we want to add a book to our list, we "fill out the card" (create an object) and put it in the collection.
