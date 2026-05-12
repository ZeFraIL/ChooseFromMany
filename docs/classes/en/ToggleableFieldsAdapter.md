# Class Description: ToggleableFieldsAdapter

## 1. General Information
*   **Class Name:** ToggleableFieldsAdapter
*   **Type:** Adapter (RecyclerView.Adapter)
*   **Purpose:** This adapter allows for dynamic control over the visibility of individual fields within the list. For instance, you can hide all authors or book titles with a single button click.
*   **Interaction:** Used in `ToggleGroupFragment`.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| showTitle, showAuthor, showLanguage | boolean | Flags determining whether to show the corresponding fields | onBindViewHolder, setFieldVisibility |

## 3. Methods
### onBindViewHolder(ViewHolder holder, int position)
*   **Logic:** 
    1. Populates text fields with book data.
    2. **Visibility Management:** Uses the values of `showTitle`, `showAuthor`, and `showLanguage`. If a flag is `false`, the corresponding field is completely hidden from the screen (`View.GONE`).

### setFieldVisibility(boolean showTitle, boolean showAuthor, boolean showLanguage)
*   **Type:** public
*   **Logic:** Updates the visibility flags and forces the entire list to redraw.
*   **When called:** When the user interacts with toggle buttons in the UI.

## 8. Simple Explanation
**ToggleableFieldsAdapter** is like a light switch for different parts of the text. Imagine that every row in the list has three invisible light bulbs: "Title," "Author," and "Language." This adapter allows you to flip a switch and instantly turn off all the "Author" bulbs throughout the entire list at once.
