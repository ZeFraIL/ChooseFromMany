# Class Description: DragDropAdapter

## 1. General Information
*   **Class Name:** DragDropAdapter
*   **Type:** Adapter (ArrayAdapter)
*   **Purpose:** This adapter doesn't just display a list; it allows the user to "grab" items and move them. It adds a special "handle" icon to each row for dragging.
*   **Interaction:** Works in conjunction with the Android Drag and Drop mechanism.

## 2. Variables (Fields)
Uses standard fields inherited from the base `ArrayAdapter` class.

## 3. Methods
### getView(int position, View convertView, ViewGroup parent)
*   **Logic:** 
    1. Creates the visual row from the `list_item_drag_handle` layout.
    2. Sets the book title in the `TextView`.
    3. Configures the drag handle icon (`ivDragHandle`).
*   **Drag & Drop Logic (inside getView):**
    - Sets a long-click listener (`setOnLongClickListener`).
    - When the user long-presses the handle, a `DragShadowBuilder` is created. This is a "shadow" or semi-transparent copy of the item that follows the user's finger.
    - Calls `startDragAndDrop`, notifying the system that the movement process has begun.

## 5. UI Interaction
*   **Layout:** `R.layout.list_item_drag_handle`.
*   **Elements:** `tvDragItemTitle` (text), `ivDragHandle` (grab icon).

## 7. General Logic
The adapter marks items as "draggable." When you grab the handle, it creates a copy of the item seen under your finger and passes the item's index to the system so it knows exactly what is being moved.

## 8. Simple Explanation
**DragDropAdapter** is like an organizer with cards on Velcro. Each card has a special tab. The adapter makes it so that if you pull on that tab, the card "detaches," and you can move it to another spot. Without this adapter, the cards would be permanently "glued" to the screen.
