# Class Description: ToggleGroupFragment

## 1. General Information
*   **Class Name:** ToggleGroupFragment
*   **Type:** Fragment (Fragment)
*   **Purpose:** This fragment demonstrates the use of a toggle button group (`MaterialButtonToggleGroup`). The user can toggle "Title," "Author," and "Language" buttons to control which data fields are visible in the book list below.
*   **Interaction:** Works in conjunction with `ToggleableFieldsAdapter`.

## 3. Methods
### onCreateView(...)
*   **Logic:**
    1. Initializes the toggle group and the `RecyclerView`.
    2. Adds an `addOnButtonCheckedListener` to the toggle group. This event triggers every time any button in the group is pressed.
    3. Calls the `updateListVisibility()` method upon any change.

### updateListVisibility()
*   **Logic:**
    1. Queries the toggle group: "Which of you are currently checked?" (`getCheckedButtonIds`).
    2. Forms three boolean values (yes/no) for the title, author, and language.
    3. Passes these values to the adapter, which then hides or shows the corresponding text fields in every row of the list.

## 5. UI Interaction
*   **Component:** `MaterialButtonToggleGroup`. This is a modern UI element that acts like a set of switches: buttons can stay in a "pressed" state.

## 8. Simple Explanation
**ToggleGroupFragment** is like a control panel for layers on a map or in a graphics editor. You have three toggle switches. If you turn off the "Author" switch, the authors' names magically disappear from the entire list below the buttons, leaving more room for the titles. You can combine these switches in any way you like.
