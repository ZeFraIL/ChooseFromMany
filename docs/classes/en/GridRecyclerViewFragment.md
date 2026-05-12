# Class Description: GridRecyclerViewFragment

## 1. General Information
*   **Class Name:** GridRecyclerViewFragment
*   **Type:** Fragment (Fragment)
*   **Purpose:** This fragment demonstrates displaying a book list in a grid layout. A key feature is that the user can change the number of columns in real-time using a slider (`SeekBar`). It also shows how to make specific items span the full width of the grid.
*   **Interaction:** Uses `GridLayoutManager` to manage the grid and `BookGridAdapter` to render the cards.

## 3. Methods
### onCreateView(...)
*   **Logic:**
    1. Configures the `GridLayoutManager` (defaulting to 2 columns).
    2. **Smart Grid (SpanSizeLookup):** Sets a rule where every 5th book in the list spans the entire width of the screen, while others occupy only one column. This creates an interesting visual rhythm.
    3. **Live Configuration:** Adds a listener to the `SeekBar`. As the user moves the slider, the column count changes (from 2 to 4), and the list instantly rearranges itself.

## 5. UI Interaction
*   **Component:** `SeekBar` (slider). Allows for smooth adjustment of numeric values.
*   **Component:** `RecyclerView` with `GridLayoutManager`. Enables placing items side-by-side as well as vertically.

## 8. Simple Explanation
**GridRecyclerViewFragment** is like rearranging furniture in a room or zooming in and out of a photo gallery. You can make the book tiles large (in 2 columns) or small (in 4 columns) simply by dragging a slider. To keep the list from looking boring, every fifth book becomes a "featured" item and stretches across the full width, like a large poster among smaller photos.
