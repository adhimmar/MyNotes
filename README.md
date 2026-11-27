**My Notes – Android Notes Application**

MyNotes is a simple Notes application developed using Kotlin and Jetpack Compose as part of my Android App Development Internship Task 1 at MainCrafts.

The application allows users to create, view, and delete notes through a clean and user-friendly interface.

**Features**

- Create notes with a title and description.
- Display all notes in a scrollable list.
- Delete notes with a confirmation dialog.
- Display note creation date and time.
- Validate empty title and description fields.
- Limit note titles to 50 characters.
- Cancel note creation without saving.
- Material 3 blue-themed user interface.
- Empty-state message when no notes are available.

**Technologies Used**

- Kotlin
- Jetpack Compose
- Material 3
- Android Studio
- ViewModel
- StateFlow

**Application Screenshots**

**1. Home Screen**
![Home Screen](screenshots/Home_Screen.png)

**2. Add Note Dialog**
![Add Note Dialog](screenshots/Add_Notes.png)

**3. Notes List**
![Notes List](screenshots/Notes_preview.png)

**4. Delete Confirmation**
![Delete Confirmation](screenshots/Delete_Confirmation.png)

**How to Run the Project**

1. Clone this repository:

   `git clone https://github.com/adhimmar/MyNotes.git`

2. Open the project in Android Studio.
3. Allow Gradle synchronization to complete.
4. Connect an Android device or start an emulator.
5. Click the Run button to launch the application.

**Storage**

This version uses in-memory storage through ViewModel and StateFlow. Notes are not permanently stored and will be lost when the app process is destroyed.

**Future Improvements**

- Room Database for permanent note storage.
- Search notes.
- Edit existing notes.

**Developer**

**Aditya Dhimmar**

GitHub: https://github.com/adhimmar
