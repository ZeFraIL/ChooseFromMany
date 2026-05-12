# Class Description: WheelPickerSection

## 1. General Information
*   **Class Name:** WheelPickerSection
*   **Type:** Activity (Screen)
*   **Purpose:** This screen demonstrates category (language) selection using a rotating wheel (`NumberPicker`). When the user spins the wheel, the list of books below updates.
*   **Interaction:** Loads books, groups them by language, and displays them in a `ListView`.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| booksByLanguage | Map<String, ArrayList<Book>> | Stores books separated into language folders | loadAndGroupBooksFromXml, updateListView |
| languages | String[] | List of available languages for the wheel | onCreate, updateListView |
| listView | ListView | UI element for showing the list of book titles | onCreate, updateListView |

## 3. Methods
### onCreate(Bundle savedInstanceState)
*   **Logic:**
    1. Initializes the UI.
    2. Configures the `NumberPicker` (the wheel): sets its range and labels (language names).
    3. Enables `setWrapSelectorWheel(true)` to allow infinite circular scrolling.
    4. Sets a listener: whenever the wheel's value changes, `updateListView` is called.

### updateListView(String language)
*   **Parameters:** language (the selected language).
*   **Logic:** Retrieves the book list for that language, extracts only the titles, and loads them into a simple list on the screen.

### loadAndGroupBooksFromXml()
*   **Logic:** Reads the XML file and immediately organizes books into "piles" (groups them in a `HashMap` by language key).

## 8. Simple Explanation
**WheelPickerSection** is like a combination lock or an old rotary phone dial, but with language names. You spin the wheel with your finger, and as soon as it stops on a language, a "magic assistant" (the `updateListView` method) immediately puts a pile of books in that language in front of you. It's a very convenient way to choose when there aren't too many options (like only 3-5 languages).
