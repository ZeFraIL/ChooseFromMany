# Class Description: CircularListView

## 1. General Information
*   **Class Name:** CircularListView
*   **Type:** Custom View (Custom Graphical Element)
*   **Purpose:** This is an unusual list where items (text) are arranged in a circle. The user can rotate the circle with their finger to select an item.
*   **Interaction:** Used in `CircularListActivity`. Notifies about item selection via the `OnItemClickListener` interface.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| items | List<String> | List of strings to display in the circle | onDraw, setItems |
| textPaint | Paint | Drawing settings for text (color, size) | init, onDraw |
| selectedTextPaint | Paint | Drawing settings for the selected item (red color) | init, onDraw |
| rotationAngle | float | The current rotation angle of the circle | onDraw, onTouchEvent |
| selectedItemIndex | int | Index of the item currently at the bottom (selected) | onDraw, handleItemClick |

## 3. Methods
### onDraw(Canvas canvas)
*   **Type:** protected (Override)
*   **Logic:** This is the "heart" of the class. It performs mathematical calculations for the coordinates of each word:
    1. Calculates the center of the screen and the radius of the circle.
    2. Uses trigonometry (sin/cos) to find the position of each item on the circumference.
    3. Draws the text on the `Canvas`. The text closest to the bottom point is colored red and enlarged.
*   **When called:** Every time the screen needs redrawing (e.g., during rotation).

### onTouchEvent(MotionEvent event)
*   **Type:** public
*   **Logic:** Processes touch events:
    - `ACTION_DOWN`: Remembers where the finger touched the screen.
    - `ACTION_MOVE`: Calculates finger displacement and updates the `rotationAngle`.
    - `ACTION_UP`: If it was a short tap, handles the item click.
*   **When called:** Whenever the user touches this element on the screen.

## 8. Simple Explanation
**CircularListView** is like a "Wheel of Fortune." Instead of prizes, it has book titles written on it. You spin the wheel with your finger, the words move in a circle, and whichever word lands at the very bottom is the one selected. We "draw" this wheel manually on the screen using math.
