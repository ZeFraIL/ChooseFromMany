# 📱 Android Application Documentation "ChooseFromMany" (LEVEL 10/10)

________________________________________
🧾 **General Information**
**Project Name:** ChooseFromMany
**Author(s):** Zeev Fraiman
**Date:** May 2024
**Language:** Java
**IDE:** Android Studio
**Android Version (minSdk / targetSdk):** 28 / 36
________________________________________
🎯 **Project Goal**
•	**Problem the app solves:** Demonstrates various ways to select items from a list and filter data in Android.
•	**Why this task is important:** Efficient data selection is a critical part of the UX in any app. Developers need examples of various UI patterns.
•	**Target Audience:** Android developers, students.
________________________________________
📌 **App Requirements**
**Functional Requirements**
•	Displaying book lists via ListView and RecyclerView.
•	Implementation of Drag & Drop for reordering items.
•	Data filtering using Chips.
•	Use of specific components: Wheel Picker, Circular List, ViewPager.
•	Navigation via side menu (Side Navigation).
**Non-functional Requirements**
•	**Performance:** Smooth scrolling of lists.
•	**Usability:** Intuitive interface for data selection.
•	**Reliability:** Correct handling of the Activity lifecycle.
________________________________________
🧠 **General Architecture**
•	**Approach chosen:** MVC (Model-View-Controller).
•	**Why it was chosen:** For a demo project, this approach allows for a clear separation between the data model and UI components without unnecessary complexity.
•	**Main system components:**
    - Model: `Book` class.
    - View: XML layouts in the `res/layout` folder.
    - Controller: Activities (`MainActivity`, `ListViewSection`, `RecyclerViewSection`, etc.).
________________________________________
🧩 **UML Diagram**
`[MainActivity]` -> `[ListViewSection]`, `[RecyclerViewSection]`, `[ChooseComponentsSection]`
`[RecyclerViewSection]` -> `[IconAuthorAdapter]` -> `[Book]`
`[ListViewSection]` -> `[Book]`
________________________________________
**Package Structure:**
- `zeev.fraiman.choosefrommany`: contains all main classes (Activities, Adapters, Models).
- `res/xml`: contains static data (`books.xml`).
________________________________________
🧩 **Detailed Class Description**
📌 **Class: MainActivity**
**Role:** Main entry point.
**Responsibility:** Navigation between various demo sections.
**Main Methods:** 
- `onCreate()` — initializes buttons and starts the Splash screen.
- `showVideoSplashScreen()` — shows the introductory video.
- `onClick()` — handles transitions between sections.

📌 **Class: Book**
**Role:** Data model.
**Responsibility:** Storing book information (title, author, language).

📌 **Class: IconAuthorAdapter / DragDropAdapter**
**Role:** Adapters for RecyclerView.
**Responsibility:** Binding `Book` data to list UI elements.
________________________________________
🔄 **App Workflow Diagram**
1. App Launch -> Video Splash screen.
2. Main Menu -> Selection of list type (e.g., RecyclerView).
3. Section Screen -> Interaction with the list (scrolling, selecting, dragging).
________________________________________
🎨 **UI/UX Analysis**
•	**Why the interface is made this way:** Each screen focuses on one specific selection method to avoid overwhelming the user.
•	**Principles used:** Simplicity, Logic.
•	**What can be improved:** Add dark theme support and tablet optimization.
________________________________________
⚙️ **Threading**
•	**Used:** Mainly UI thread. Video is played via standard `VideoView`, which manages its own state.
•	**Why chosen:** Simplicity of implementation for demo purposes.
•	**Prevention of freezes/leaks:** Using Activity lifecycle to stop heavy resources.
________________________________________
💾 **Data Management**
•	**Storage:** In XML file `res/xml/books.xml`.
•	**Why chosen:** Convenience of storing a static data set for a demo app.
________________________________________
🌐 **Networking**
•	Not used. The app works offline.
________________________________________
🔐 **Security**
•	No sensitive data involved.
________________________________________
🧪 **Testing**
•	**Unit tests:** Verifying the `Book` model.
•	**UI tests:** Basic verification of transitions between Activities.
________________________________________
🐞 **Error Handling**
•	Checking for resource availability (video).
•	Handling empty lists.
________________________________________
⚡ **Performance**
•	Use of `ViewHolder` in adapters for list optimization.
________________________________________
🚀 **Expansion Possibilities**
•	Adding search functionality.
•	Integration with external APIs (e.g., Google Books).
•	Adding a Jetpack Compose version.
________________________________________
📊 **Project Self-Assessment**
| Criterion | Rating (1–10) |
| :--- | :--- |
| Architecture | 8 |
| Code | 9 |
| UI/UX | 8 |
| Reliability | 9 |
| Overall Level | 8.5 |
________________________________________
🏁 **Conclusion**
•	**Best part:** Variety of presented selection components.
•	**Challenges:** Configuring Drag & Drop in RecyclerView.
•	**Skills acquired:** Custom adapters, video in Dialog, navigation organization.
________________________________________
📎 **Appendices**
•	Screenshots: (in assets folder)
•	Repository: [Link]
