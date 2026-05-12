# Class Description: SpinnerCardFragment

## 1. General Information
*   **Class Name:** SpinnerCardFragment
*   **Type:** Fragment (Fragment)
*   **Purpose:** This fragment demonstrates the use of a dropdown menu (Spinner) in a modern Material Design style. When a user selects a book title from the list, the details of that book are displayed in an elegant card below.
*   **Interaction:** Loads data from XML and displays it via an `AutoCompleteTextView` (which functions as a Spinner here).

## 3. Methods
### onCreateView(...)
*   **Logic:**
    1. Configures the `AutoCompleteTextView` to act as a dropdown selection list.
    2. Upon item selection, it finds the corresponding `Book` object and populates the text fields within the `MaterialCardView`.
    3. Makes the card visible after the first selection is made.

## 8. Simple Explanation
**SpinnerCardFragment** is like an interactive menu in a restaurant. Initially, you only see a single line saying "Select a dish" (the dropdown list). As soon as you pick a name, the waiter (the program) immediately brings you a card with a full description of the ingredients and a picture of that dish.
