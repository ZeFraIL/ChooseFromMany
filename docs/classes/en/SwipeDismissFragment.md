# Class Description: SwipeDismissFragment

## 1. General Information
*   **Class Name:** SwipeDismissFragment
*   **Type:** Fragment (Fragment)
*   **Purpose:** This fragment demonstrates the functionality of removing items from a list with a right-swipe gesture. It is a modern and fast way to clear items from a list.
*   **Interaction:** Uses `ItemTouchHelper` to handle gestures within a `RecyclerView`.

## 3. Methods
### onCreateView(...)
*   **Logic:**
    1. Sets up the list using `BookRecyclerAdapter`.
    2. Creates an `ItemTouchHelper` object.
    3. **Swipe Logic:** Inside the `onSwiped` method, the program identifies the position of the item the user swiped and calls `adapter.removeItem(position)`.
    4. Attaches the helper to the list with the `attachToRecyclerView` command.

## 5. UI Interaction
*   **Component:** `RecyclerView`.
*   **Gesture:** Swipe Right.
*   **Helper Class:** `ItemTouchHelper` — a special Android tool for easily handling drag-and-drop and swipe actions.

## 8. Simple Explanation
**SwipeDismissFragment** is like brushing dust off a table or clearing notifications on your phone. You don't need to tap a tiny "Delete" button or open a menu. You simply grab a book card with your finger and "throw" it past the right edge of the screen with a light motion. The book immediately vanishes from the list.
