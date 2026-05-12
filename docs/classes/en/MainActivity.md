# Class Description: MainActivity

## 1. General Information
*   **Class Name:** MainActivity
*   **Type:** Activity (App Screen)
*   **Purpose:** This is the main entry point of the app. It serves as a menu from which the user can navigate to different demonstration sections (lists, filters, navigation).
*   **Interaction:** Starts other Activities using the **Intent** system.

## 2. Variables (Fields)
| Name | Type | Purpose | Where used |
| :--- | :--- | :--- | :--- |
| bLVmain, bRVmain, etc. | Button | Buttons to navigate to different sections | Initialized in onCreate, handled in onClick |

## 3. Methods
### onCreate(Bundle savedInstanceState)
*   **Type:** protected
*   **What it does:**
    1. Sets the UI layout (`setContentView`).
    2. Finds buttons by their IDs in the XML file.
    3. Sets click listeners (`setOnClickListener`) for each button.
    4. Calls `showVideoSplashScreen()`.
*   **When called:** Automatically by the Android system when the app starts.

### showVideoSplashScreen()
*   **Type:** private
*   **Logic:** Creates a full-screen dialog and plays a video splash screen. When the video ends, the dialog is dismissed.
*   **Key Detail:** Uses a `VideoView` to play media from the project's raw resources.

### onClick(View v)
*   **Type:** public
*   **Logic:** Identifies which button was clicked, creates an **Intent** (a command to open a new screen), and starts that Activity.

## 4. Lifecycle
*   **onCreate():** Entry point. Sets up everything the user sees.

## 5. UI Interaction
*   Uses standard `Button` components.
*   Linked via `findViewById`.
*   Handles click events via the `View.OnClickListener` interface.

## 8. Simple Explanation
**MainActivity** is like a lobby or a main menu in a game. Its primary job is to show the user buttons and, when a button is pressed, send them to the correct "room" (another screen). It also plays a nice intro video when you first open it.
