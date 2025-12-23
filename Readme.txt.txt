Muhammad Rayyan Aamir
2212406
BSCS-6B
===========================================================================
ANDROID ASSIGNMENT 04 - API INTEGRATION & DATA PERSISTENCE
Department of Robotics & Artificial Intelligence
Shaheed Zulfikar Ali Bhutto Institute of Science & Technology (SZABIST)
===========================================================================

PROJECT OVERVIEW:
-----------------
This Android application demonstrates the integration of a public REST API
(DummyJSON) with local SQLite persistence. It implements a full user 
authentication flow, dynamic theme switching, and advanced UI components
like RecyclerView with DiffUtil for high performance.

STUDENT INFORMATION:
--------------------
Course: Mobile Application Development
Assignment: #04
Semester: Fall 2025

FUNCTIONAL SPECIFICATIONS (SECTIONS 1-9):
------------------------------------------
Section 1: Theme Management
- Implements Light and Dark themes.
- Theme state persists in SharedPreferences and is applied on app restart.

Section 2: User State & Authentication
- Features a Login Screen with a persistence flag (isLoggedIn).
- Auto-redirects users based on their login status at startup.

Section 3: API Integration (Retrofit)
- Fetches real-time post data from "https://dummyjson.com/posts".
- Uses Retrofit 2 and GSON to parse JSON data into Java objects.

Section 4: SQLite Data Persistence
- Custom SQLiteOpenHelper handles local storage.
- Supports full CRUD: Insert API data, Retrieve for offline use, Update title, 
  and Delete posts locally.

Section 5: Adapter & RecyclerView
- Custom RecyclerView.Adapter implementation.
- Uses DiffUtil to update the list efficiently without refreshing the 
  entire UI.

Section 6: Menu Implementation
- Options Menu: Global actions (Theme Toggle, Logout).
- Context Menu: Floating menu on items (Delete action).
- Popup Menu: Quick actions on long-press (Local Title Update).

Section 7: WebView Integration
- Integrated WebViewActivity to display external post details.
- JavaScript enabled and internal WebViewClient handles in-app browsing.

Section 8: Input Controls & Interaction
- Input validation on Login (prevents empty username).
- Multi-component interaction (Buttons, EditTexts, and Menus).

Section 9: Lifecycle & State Management
- Handles configuration changes (Rotation) using onSaveInstanceState.
- Restores UI state and local data without redundant API calls.

NAVIGATION FLOW:
----------------
1. Startup: App checks SharedPreferences for login status.
2. Login: User enters username (Validated) and clicks Login.
3. Main: 
   - Top Right: Toggle Theme or Logout.
   - List Click: Opens WebView to see online post details.
   - Long Press: Shows Popup/Context menu to edit or delete the post locally.
4. Logout: Session is cleared; user is returned to Login screen.

SETUP INSTRUCTIONS:
-------------------
1. Open this project folder in Android Studio.
2. Ensure the build.gradle.kts file syncs correctly (requires internet).
3. Ensure "AndroidManifest.xml" includes the INTERNET permission.
4. Run on an emulator or device with API Level 24 or higher.

EXTERNAL LIBRARIES USED:
------------------------
- Retrofit (Networking)
- GSON (JSON Parsing)
- Material Design Components (UI)
- RecyclerView (List Display)

===========================================================================
EOF - END OF FILE
===========================================================================