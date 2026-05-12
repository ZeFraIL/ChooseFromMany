# Class Description: ExpandableBookAdapter

## 1. General Information
*   **Class Name:** ExpandableBookAdapter
*   **Type:** Adapter (ArrayAdapter)
*   **Purpose:** This adapter creates an "expandable" list. In the normal view, the user only sees book titles. However, clicking on a title expands the cell to reveal additional details, such as the author and language.
*   **Interaction:** Used in `ExpandableListFragment`.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| expandedPositions | Set<Integer> | A collection of indices for cells that are currently expanded | getView, onClick |

## 3. Methods
### getView(int position, View convertView, ViewGroup parent)
*   **Logic:** 
    1. Creates or reuses a row from the `list_item_expandable` layout.
    2. Sets the text for the title, author, and language.
    3. **Visibility Logic:** Checks if the current cell index is in the `expandedPositions` set. If it is, the details block is shown (`VISIBLE`); otherwise, it is hidden (`GONE`).
    4. **Click Handling:** When a row is clicked, its index is either added to or removed from the set of expanded items. Then, `notifyDataSetChanged()` is called to refresh the list.

## 5. UI Interaction
*   **Component:** `LinearLayout` (detailsLayout). This container holds the hidden information and changes its visibility state.
*   **Important Detail:** Using a `Set` to track states allows the list to "remember" which books are expanded, even when the user scrolls through the list.

## 8. Simple Explanation
**ExpandableBookAdapter** is like an accordion or a folding folder. When the folder is closed, you only see the title on the cover. But if you pull on the cover (click the title), the folder expands, and you can see all the contents inside. Click it again, and the folder folds back up, saving space.
