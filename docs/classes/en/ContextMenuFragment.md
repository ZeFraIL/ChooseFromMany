# Class Description: ContextMenuFragment

## 1. General Information
*   **Class Name:** ContextMenuFragment
*   **Type:** Fragment (Fragment)
*   **Purpose:** This fragment demonstrates the use of a context menu. When the user performs a long press on a book title, a popup menu appears with various action options (Delete, Update, Send, etc.).
*   **Interaction:** Registers the `ListView` to work with the context menu system.

## 3. Methods
### onCreateView(...)
*   **Logic:** Creates the book list and executes the command `registerForContextMenu(listView)`. This tells the Android system: "If the user performs a long press on this list, show them a menu."

### onCreateContextMenu(...)
*   **Logic:** Configures the menu's appearance at the moment it appears:
    1. Loads menu items from the `book_context_menu` XML file.
    2. Sets the menu header to the title of the book the user long-pressed.

### onContextItemSelected(MenuItem item)
*   **Logic:** Handles the menu item selection. The program identifies which specific row was clicked and shows a `Toast` notification with the selected action and the book's title.

## 5. UI Interaction
*   **Event:** Long Click. This is the primary way to trigger a context menu.
*   **Component:** `ContextMenu`. A special window that appears directly "over" the selected item.

## 8. Simple Explanation
**ContextMenuFragment** is like right-clicking with a mouse on a computer. You point your cursor (finger) at an object, hold the button, and a list of actions appears that you can perform on that specific object. This keeps the screen clean by hiding extra buttons "inside" a long press.
