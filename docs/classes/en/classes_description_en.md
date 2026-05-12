# Android Application Class Descriptions (Java)
> Language: English | Level: High School Students

---

# 1. `ListWithPickersActivity`

## 1. General Information

- **Class Name:** `ListWithPickersActivity`
- **Type:** Activity (an app screen)
- **Purpose:** Displays a list of books with picker elements (selectors). Loads book data from an XML file and passes it to a custom adapter.
- **Interaction:** Uses `BookWithPickerAdapter` to display data in a `ListView`. Reads data from the resource XML file `res/xml/books.xml`.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where Used |
|------|------|---------|------------|
| `books` | `ArrayList<Book>` | List of all books loaded from XML | `loadBooksFromXml()`, passed to adapter |

---

## 3. Class Methods

### Method: `onCreate`
- **Type:** `protected`
- **Return Value:** `void` (returns nothing)
- **Parameters:**

| Name | Type | Description |
|------|------|-------------|
| `savedInstanceState` | `Bundle` | Saved state of the activity (can be null) |

- **What it does:**
  1. Calls `super.onCreate()` — mandatory for correct Activity initialization.
  2. Sets the layout (`activity_list_with_pickers.xml`) using `setContentView`.
  3. Calls `loadBooksFromXml()` to load books.
  4. Finds the `ListView` by ID (`lvWithPickers`).
  5. Creates `BookWithPickerAdapter` and attaches it to the list.
- **When called:** Automatically when the screen is created (opened).

---

### Method: `loadBooksFromXml`
- **Type:** `private`
- **Return Value:** `void`
- **Parameters:** none

- **What it does:**
  1. Opens the XML file `R.xml.books` using `XmlResourceParser` — a special object for reading Android XML files.
  2. Reads through the XML event by event in a loop: looks for `<book>` tags.
  3. For each `<book>` tag, extracts attributes: `title`, `author`, `language`.
  4. Creates a `Book` object and adds it to the `books` list.
  5. In the `finally` block, closes the parser to free resources.
- **When called:** From `onCreate`, manually.
- **What's important:**
  - `XmlPullParser` is a "pull" parser: it reads XML sequentially, event by event.
  - The `try-catch` block handles possible file reading errors.
  - ⚠️ **Potential issue:** `e.printStackTrace()` is bad practice for production code. Better to use `Log.e(TAG, "Error", e)`.

---

## 4. Lifecycle

| Method | When Called | What Happens in This Class |
|--------|------------|---------------------------|
| `onCreate` | When Activity is created | Load XML, set up ListView |

---

## 5. UI Interaction

| Element | ID | How Used |
|---------|-----|----------|
| `ListView` | `lvWithPickers` | Displays the list of books with pickers |

- Connected via `findViewById`.
- Events are handled inside `BookWithPickerAdapter`.

---

## 6. Interaction with Other Components

- **`BookWithPickerAdapter`** — adapter that transforms the `books` list into list rows with selector elements.
- **`Book`** — data model (a container class for storing book information).
- **`R.xml.books`** — XML resource with book data.

---

## 7. Overall Class Logic

1. Screen opens.
2. Books are loaded from XML.
3. List is passed to the adapter.
4. Adapter displays books in the ListView.

---

## 8. Simple Explanation

> Imagine a library catalog on paper (the XML file). This Activity is the librarian who reads the catalog and puts all the books on a shelf (ListView) so each one can be conveniently viewed.

---
---

# 2. `DrawerPlaceholderFragment`

## 1. General Information

- **Class Name:** `DrawerPlaceholderFragment`
- **Type:** Fragment (a part of a screen)
- **Purpose:** A simple placeholder fragment for a Navigation Drawer. Displays a text message passed when creating it.
- **Interaction:** Used as content for a frame when navigation menu items are opened.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where Used |
|------|------|---------|------------|
| `ARG_TEXT` | `String` (constant) | Key for passing text via Bundle | `newInstance()`, `onCreateView()` |

---

## 3. Class Methods

### Method: `newInstance` (static factory method)
- **Type:** `public static`
- **Return Value:** `DrawerPlaceholderFragment`
- **Parameters:**

| Name | Type | Description |
|------|------|-------------|
| `text` | `String` | Text to display in the fragment |

- **What it does:**
  1. Creates a new fragment instance.
  2. Packs `text` into a `Bundle` (a data container) with key `ARG_TEXT`.
  3. Attaches the Bundle to the fragment via `setArguments`.
  4. Returns the ready fragment.
- **When called:** From an Activity when creating the fragment.
- **What's important:** This is a standard Android pattern — data is passed via `Bundle`, not through the constructor. This is necessary because Android may recreate fragments and the constructor is called without arguments.

---

### Method: `onCreateView`
- **Type:** `public`
- **Return Value:** `View` (the displayed interface)
- **Parameters:**

| Name | Type | Description |
|------|------|-------------|
| `inflater` | `LayoutInflater` | Creates a View from XML |
| `container` | `ViewGroup` | Parent container |
| `savedInstanceState` | `Bundle` | Saved state |

- **What it does:**
  1. Inflates (builds) the layout `fragment_drawer_placeholder.xml`.
  2. Finds the `TextView` by ID `tvPlaceholder`.
  3. If arguments were passed — sets the text.
  4. Returns the ready View.
- **When called:** Automatically when the fragment is displayed.

---

## 4. Lifecycle

| Method | When Called | What Happens |
|--------|------------|--------------|
| `onCreateView` | When fragment UI is created | Layout inflated, text set |

---

## 5. UI Interaction

| Element | ID | How Used |
|---------|-----|----------|
| `TextView` | `tvPlaceholder` | Displays the passed text |

---

## 6. Interaction with Other Components

- Created and placed into an Activity's container via `FragmentManager`.
- Data received via `Bundle` (fragment arguments).

---

## 7. Overall Logic

1. Activity calls `newInstance("Text")`.
2. Fragment is created with saved text.
3. When displayed, text is extracted from arguments and shown.

---

## 8. Simple Explanation

> It's like a blank bulletin board: someone writes a message on it (passes it via `newInstance`), and the board simply shows it to everyone looking at that screen.

---
---

# 3. `RadioFilterFragment`

## 1. General Information

- **Class Name:** `RadioFilterFragment`
- **Type:** Fragment
- **Purpose:** Displays a list of books filtered by language using radio buttons. Loads books from XML and groups them by language.
- **Interaction:** Uses `BookRecyclerAdapter` and `RecyclerView` for display, `RadioGroup` for language selection.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where Used |
|------|------|---------|------------|
| `booksByLanguage` | `Map<String, List<Book>>` | Dictionary: language → list of books | `loadAndGroupBooksFromXml()`, `updateRecyclerView()` |
| `recyclerView` | `RecyclerView` | List for displaying books | `onCreateView()`, `updateRecyclerView()` |
| `adapter` | `BookRecyclerAdapter` | Adapter for RecyclerView | `onCreateView()`, `updateRecyclerView()` |

---

## 3. Class Methods

### Method: `onCreate`
- **Type:** `public`
- **Return Value:** `void`
- **Parameters:** `savedInstanceState` (Bundle)
- **What it does:** Calls `loadAndGroupBooksFromXml()` to prepare data **before** the UI is created.
- **When called:** Automatically when the fragment is created.

---

### Method: `onCreateView`
- **Type:** `public`
- **Return Value:** `View`
- **What it does:**
  1. Inflates layout `fragment_radio_filter`.
  2. Finds `RadioGroup` and `RecyclerView`.
  3. Sets up RecyclerView: `LinearLayoutManager` + empty adapter.
  4. Sets a listener on `RadioGroup`.
  5. When a radio button is selected, determines the language and calls `updateRecyclerView`.

---

### Method: `updateRecyclerView`
- **Type:** `private`
- **Parameters:**

| Name | Type | Description |
|------|------|-------------|
| `language` | `String` | Selected language |

- **What it does:**
  1. Gets the list of books for the selected language from `booksByLanguage`.
  2. Creates a new adapter with the filtered list.
  3. Sets the new adapter on RecyclerView.
- **⚠️ Possible improvement:** Instead of creating a new adapter every time, it is better to update the existing adapter's data via `notifyDataSetChanged()` or `DiffUtil`. This is more memory efficient.

---

### Method: `loadAndGroupBooksFromXml`
- **Type:** `private`
- **What it does:**
  1. Initializes `booksByLanguage` as an empty HashMap.
  2. Parses the XML file `R.xml.books`.
  3. For each book: creates a `Book`, adds it to the correct group by language.
  4. `computeIfAbsent` — creates a new list if one doesn't exist for that language yet.

---

## 4. Lifecycle

| Method | When Called | What Happens |
|--------|------------|--------------|
| `onCreate` | Before UI is created | Books are loaded and grouped |
| `onCreateView` | When UI is created | RecyclerView and RadioGroup set up |

---

## 5. UI Interaction

| Element | ID | How Used |
|---------|-----|----------|
| `RadioGroup` | `radioGroupLanguages` | Language filter selection |
| `RadioButton` | `radioEnglish`, `radioFrench`, `radioGerman` | Specific languages |
| `RecyclerView` | `rvRadioFilter` | Displays filtered list |

---

## 6. Interaction with Other Components

- `BookRecyclerAdapter` — adapter for RecyclerView.
- `Book` — data model.
- `R.xml.books` — data source.

---

## 7. Overall Logic

1. On start — all books are loaded and sorted by language into a dictionary.
2. User selects a language → list is filtered → RecyclerView is updated.

---

## 8. Simple Explanation

> Imagine baskets of books: one has English books, another French, another German. When you press a radio button, the program simply picks the right basket and shows its contents.

---
---

# 4. `ListViewSection`

## 1. General Information

- **Class Name:** `ListViewSection`
- **Type:** Activity
- **Purpose:** The main screen for the ListView section. Contains 9 buttons, each of which opens a separate fragment demonstrating a different type of list.
- **Interaction:** Launches 9 different fragments via `FragmentManager`. Forces landscape orientation.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where Used |
|------|------|---------|------------|
| `books` | `ArrayList<Book>` | List of books from XML | Passed to all fragments |
| `bLV1`–`bLV9` | `Button` | 9 buttons to launch fragments | `onCreate()` |

---

## 3. Class Methods

### Method: `onCreate`
- **Type:** `protected`
- **What it does:**
  1. Sets the layout.
  2. Forces **landscape orientation** (`SCREEN_ORIENTATION_LANDSCAPE`).
  3. Loads books from XML.
  4. For each of the 9 buttons:
     - Finds it by ID.
     - Sets an `OnClickListener`.
     - On click, creates the corresponding fragment via `newInstance(books)`.
     - Places it into the `flContainer` container via `FragmentManager`.

---

### Method: `loadBooksFromXml`
- **Type:** `private`
- **What it does:** Same as in `ListWithPickersActivity` — parses XML and fills `books`.
- **⚠️ Code duplication:** The `loadBooksFromXml` method is duplicated across multiple classes. Good practice would be to extract it into a utility class `XmlBookLoader`.

---

## 4. Lifecycle

| Method | When Called | What Happens |
|--------|------------|--------------|
| `onCreate` | When Activity is created | Sets up all buttons, loads books |

---

## 5. UI Interaction

| Element | ID | How Used |
|---------|-----|----------|
| `Button` × 9 | `bLV1`–`bLV9` | Each opens its own fragment |
| `FrameLayout` | `flContainer` | Container for fragments |

---

## 6. Interaction with Other Components

| Button | Fragment Launched |
|--------|-------------------|
| bLV1 | `SimpleListFragment` |
| bLV2 | `IconListFragment` |
| bLV3 | `ChecklistFragment` |
| bLV4 | `CustomListFragment` |
| bLV5 | `LiveSearchFragment` |
| bLV6 | `ContextMenuFragment` |
| bLV7 | `ListWithButtonsFragment` |
| bLV8 | `ExpandableListFragment` |
| bLV9 | `DragDropListFragment` |

---

## 7. Overall Logic

This is a "demo menu": press a button and the corresponding list style appears on the right.

---

## 8. Simple Explanation

> It's a remote control with 9 buttons. Each button shows a different way of displaying the same list of books — like different "skins" for the same data.

---
---

# 5. `ExpandableListFragment`

## 1. General Information

- **Class Name:** `ExpandableListFragment`
- **Type:** Fragment
- **Purpose:** Displays a list of books as an expandable list. Uses `ExpandableBookAdapter`.
- **Interaction:** Receives the list of books from `ListViewSection`, passes it to `ExpandableBookAdapter`.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where Used |
|------|------|---------|------------|
| `ARG_BOOKS` | `String` (constant) | Key for Bundle | `newInstance()`, `onCreate()` |
| `books` | `ArrayList<Book>` | List of books | `onCreateView()` |

---

## 3. Class Methods

### Method: `newInstance`
- **Type:** `public static`
- **Parameters:** `ArrayList<Book> books`
- **What it does:** Creates a fragment and passes the book list via `Bundle` (serialization — packaging objects for transfer).
- **⚠️ Important:** `Book` must implement the `Serializable` interface, otherwise there will be an error.

---

### Method: `onCreate`
- **Type:** `public`
- **What it does:** Extracts `books` from `Bundle` via `getSerializable(ARG_BOOKS)`.
- **⚠️ Note:** `getSerializable` is deprecated in API 33+. Recommended to use `getSerializable(key, Class)` or `Parcelable` for better performance.

---

### Method: `onCreateView`
- **Type:** `public`
- **What it does:**
  1. Inflates layout `fragment_expandable_list`.
  2. Finds `ListView` with ID `lvExpandable`.
  3. If `books` is not null — creates `ExpandableBookAdapter` and sets it.
- **When called:** When the fragment is displayed.

---

## 4. Lifecycle

| Method | When Called | What Happens |
|--------|------------|--------------|
| `onCreate` | Before UI | Extracts books from Bundle |
| `onCreateView` | When UI is created | Configures ListView |

---

## 5. UI Interaction

| Element | ID | How Used |
|---------|-----|----------|
| `ListView` | `lvExpandable` | Shows the expandable list |

---

## 6. Interaction with Other Components

- Receives data from `ListViewSection` via Bundle.
- Passes data to `ExpandableBookAdapter`.

---

## 7. Overall Logic

1. `ListViewSection` creates the fragment, passing the book list.
2. The fragment unpacks the list and shows it as an expandable list.

---

## 8. Simple Explanation

> Like folders in a file explorer: you can click to expand their contents. The fragment receives books and displays them so each one can be "expanded" to view details.

---
---

# 6. `BookGridAdapter`

## 1. General Information

- **Class Name:** `BookGridAdapter`
- **Type:** Adapter (for RecyclerView)
- **Purpose:** Displays books in a grid layout. Each cell shows the author, title, language, and a country flag. On click — a dialog with details.
- **Interaction:** Used with `RecyclerView`, works with `Book` objects.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where Used |
|------|------|---------|------------|
| `context` | `Context` | Application context | Creating View, AlertDialog |
| `books` | `ArrayList<Book>` | List of books to display | `onBindViewHolder`, `getItemCount` |
| `languageIcons` | `Map<String, String>` | Dictionary: language → flag emoji | `onBindViewHolder` |

---

## 3. Class Methods

### Method: `onCreateViewHolder`
- **Type:** `public`
- **Return Value:** `BookGridViewHolder`
- **What it does:** Inflates the `grid_list_item.xml` layout and creates a `ViewHolder` — an object that holds references to all Views of an item.
- **When called:** When RecyclerView needs a new cell (created only a few times, then reused).

---

### Method: `onBindViewHolder`
- **Type:** `public`
- **Parameters:**

| Name | Type | Description |
|------|------|-------------|
| `holder` | `BookGridViewHolder` | ViewHolder of the current item |
| `position` | `int` | Index of the book in the list |

- **What it does:**
  1. Gets the book by position.
  2. Fills all `TextViews` with book data.
  3. Sets the flag via `languageIcons`.
  4. Sets `OnClickListener`: on click shows an `AlertDialog` with book details.

---

### Method: `getItemCount`
- **Type:** `public`
- **Return Value:** `int` — number of books.
- **When called:** RecyclerView calls this automatically to determine the list size.

---

### Inner Class: `BookGridViewHolder`
- **Type:** `public static class`
- **Purpose:** Holds references to Views within a single grid item (ViewHolder pattern for optimization).
- **Fields:** `tvAuthor`, `tvTitle`, `tvLanguage`, `tvFlag`.

---

## 4. UI Interaction

| Element | ID | How Used |
|---------|-----|----------|
| `TextView` | `tvAuthorGrid` | Book author |
| `TextView` | `tvTitleGrid` | Book title |
| `TextView` | `tvLanguageGrid` | Book language |
| `TextView` | `tvFlagGrid` | Language flag emoji |

---

## 5. Interaction with Other Components

- Used in a RecyclerView in a fragment or Activity with a grid.
- `AlertDialog` — standard Android dialog.

---

## 6. Overall Logic

RecyclerView requests a ViewHolder → adapter creates or reuses it → fills it with data from `books[position]` → user sees a grid of books.

---

## 7. Simple Explanation

> An adapter is like a translator between data (book list) and the screen (grid of cells). Each cell is a book "card" with a country flag. Tap it — learn the details.

---
---

# 7. `RecyclerViewFragment`

## 1. General Information

- **Class Name:** `RecyclerViewFragment`
- **Type:** Fragment
- **Purpose:** Displays a list of books in a RecyclerView with the ability to change orientation (vertical/horizontal) and order (normal/reversed) via RadioGroup and CheckBox.
- **Interaction:** Uses `BookRecyclerAdapter`, `LinearLayoutManager`.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where Used |
|------|------|---------|------------|
| `ARG_BOOKS` | `String` (constant) | Bundle key | `newInstance`, `onCreate` |
| `books` | `ArrayList<Book>` | List of books | Passed to adapter |
| `recyclerView` | `RecyclerView` | On-screen list | `onCreateView` |
| `layoutManager` | `LinearLayoutManager` | Manages item layout | Changed by RadioButton/CheckBox |

---

## 3. Class Methods

### Method: `newInstance`
- **Type:** `public static`
- **What it does:** Creates a fragment with books via Bundle.

---

### Method: `onCreate`
- **Type:** `public`
- **What it does:** Extracts the `books` list from Bundle.

---

### Method: `onCreateView`
- **Type:** `public`
- **What it does:**
  1. Inflates layout `fragment_recycler_view`.
  2. Finds RecyclerView, RadioGroup, CheckBox.
  3. Sets up `LinearLayoutManager` and `BookRecyclerAdapter`.
  4. RadioGroup listener: switches orientation (`VERTICAL`/`HORIZONTAL`).
  5. CheckBox listener: toggles reverse order (`setReverseLayout`).

---

## 4. Lifecycle

| Method | When Called | What Happens |
|--------|------------|--------------|
| `onCreate` | Before UI | Data extraction |
| `onCreateView` | When UI is created | Sets up RecyclerView and controls |

---

## 5. UI Interaction

| Element | ID | How Used |
|---------|-----|----------|
| `RecyclerView` | `rvBooks` | Book list |
| `RadioGroup` | `rgOrientation` | Orientation selection |
| `RadioButton` | `rbVertical`, `rbHorizontal` | Vertical / Horizontal |
| `CheckBox` | `cbReverse` | Reverse order |

---

## 6. Overall Logic

The user controls the list view in real time: changes orientation and order — RecyclerView instantly rearranges.

---

## 7. Simple Explanation

> Like a photo feed: you can scroll vertically or horizontally, and you can flip it — starting from the end. All without reloading data.

---
---

# 8. `CustomBookAdapter`

## 1. General Information

- **Class Name:** `CustomBookAdapter`
- **Type:** Adapter (extends `ArrayAdapter<Book>`)
- **Purpose:** A custom adapter for `ListView`. Displays books with author, title, language, and flag. Click on the title — `AlertDialog`.
- **Interaction:** Used in `CustomListFragment` with `ListView`.

---

## 2. Variables (Class Fields)

| Name | Type | Purpose | Where Used |
|------|------|---------|------------|
| `languageIcons` | `Map<String, String>` | Language → flag emoji | `getView()` |

---

## 3. Class Methods

### Method: Constructor `CustomBookAdapter`
- **Parameters:**

| Name | Type | Description |
|------|------|-------------|
| `context` | `Context` | Context |
| `books` | `ArrayList<Book>` | List of books |

- **What it does:**
  1. Calls the `ArrayAdapter` constructor with `layout = 0` (custom layout).
  2. Initializes the flag dictionary.

---

### Method: `getView`
- **Type:** `public`
- **Return Value:** `View`
- **Parameters:**

| Name | Type | Description |
|------|------|-------------|
| `position` | `int` | Position in the list |
| `convertView` | `View` | Reusable View (may be null) |
| `parent` | `ViewGroup` | Parent container |

- **What it does:**
  1. If `convertView == null` — inflates `custom_list_item.xml` (view recycling pattern).
  2. Gets the book by position.
  3. Fills TextViews with data.
  4. Sets `OnClickListener` on `tvTitle` with `AlertDialog`.
- **What's important:** The **view recycling** pattern (`convertView`) is an optimization: instead of creating a new View each time, an old one is reused.
- **⚠️ Recommendation:** Best practice is to use the **ViewHolder** pattern (save references from `findViewById`) to avoid calling `findViewById` every time.

---

## 4. UI Interaction

| Element | ID | How Used |
|---------|-----|----------|
| `TextView` | `tvAuthor` | Book author |
| `TextView` | `tvTitle` | Title (clickable) |
| `TextView` | `tvLanguage` | Language |
| `TextView` | `tvFlag` | Flag emoji |

---

## 5. Overall Logic

ListView requests a View for each position → adapter reuses or creates View → fills it with book data.

---

## 6. Simple Explanation

> An adapter is like a cook in a restaurant: takes ingredients (book data) and prepares a dish (a list row). If a plate (View) already exists — just adds new ingredients, doesn't get a new plate.

---

*This document was prepared for the defense of an Android development educational project.*
