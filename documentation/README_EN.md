# 📱 NobelPrizeLaureates Documentation (Level 10/10)

________________________________________

## 🧾 General Information
**Project Name:** NobelPrizeLaureates  
**Author(s):** Zeev Fraiman  
**Date:** August 17, 2026  
**Language:** Java  
**Development Environment:** Android Studio  
**Android Version:** minSdk 28 / targetSdk 37  

________________________________________

## 🎯 Project Goal
*   **Problem Solved:** Providing a comprehensive, searchable, and interactive offline-first database of all Nobel Prize laureates from 1901 to the present.
*   **Importance:** Facilitates scientific literacy and offers historical insights into the world's most prestigious awards.
*   **Target Audience:** Students, researchers, history enthusiasts, and curious minds.

________________________________________

## 📌 Application Requirements

### Functional Requirements
*   Automatic synchronization with the official Nobel Prize API (v2.1).
*   Multilevel filtering: by Name, Country, Year, and Category.
*   "Scientific Diaspora" feature tracking laureate migration.
*   Interactive AI-powered quiz using Gemini 3.5 Flash.
*   Integration with Wikipedia and YouTube for deep dives.

### Non-Functional Requirements
*   **Performance:** Instant filtering using local SQLite indexing.
*   **Usability:** Material 3 design with intuitive navigation.
*   **Reliability:** Robust error handling for network and database operations.

________________________________________

## 🧠 General Architecture
*   **Approach:** Repository Pattern with Fragment-based Navigation.
*   **Why Chosen:** Ensures a clear separation of concerns between the UI, data logic, and external sources (API/DB).
*   **Main Components:**
    *   `MainActivity`: Navigation host and UI entry point.
    *   `DBHelper`: Manages SQLite schema and complex SQL queries.
    *   `LaureateRepository`: Orchestrates data fetching and local persistence.
    *   `LaureateAdapter`: Handles dynamic list rendering and click events.
    *   `QuizFragment`: Integrates the Gemini AI generative model.

________________________________________

## 🧩 UML Diagram & Structure
**[MainActivity]** ➔ **[Fragments]** ➔ **[Repository]** ➔ **[DBHelper / API]**

*   **Packages:**
    *   `.api`: Retrofit definitions.
    *   `.model`: GSON/POJO data structures.
    *   `.repository`: Data synchronization logic.
    *   `.ui`: Fragments and Adapters.
*   **Scaling:** New features (like "Statistics") can be added by creating a new Fragment and adding a specific query to `DBHelper`.

________________________________________

## 🧩 Detailed Class Description

### 📌 Class: MainActivity
*   **Role:** Single Activity Architecture host.
*   **Responsibility:** Toolbar management, Navigation controller initialization.
*   **Key Methods:** `onCreate()`, `onSupportNavigateUp()`.

### 📌 Class: DBHelper
*   **Role:** Local Data Layer.
*   **Responsibility:** Table creation, transaction management, and complex filtering (Diaspora, Years, Categories).
*   **Key Methods:** `insertLaureates()`, `getScientificDiaspora()`, `getFilteredLaureates()`.

### 📌 Class: QuizFragment
*   **Role:** Gamification Controller.
*   **Responsibility:** Communicating with Gemini 3.5 Flash, parsing hidden AI tags for live list filtering.
*   **Interaction:** Uses `GenerativeModelFutures` for asynchronous AI responses.

________________________________________

## 🔄 App Workflow
1.  **Launch:** App checks for new data via `LaureateRepository`.
2.  **Sync:** API data is saved in SQLite using transactions for speed.
3.  **Explore:** User browses, filters, or starts the AI Quiz.
4.  **Interaction:** User clicks a laureate to open Wikipedia or YouTube.

________________________________________

## 🎨 UI/UX Analysis
*   **Simplicity:** Clean list views with CardView components.
*   **Logic:** Menu-driven navigation for different filter modes.
*   **Accessibility:** High contrast text and clear icons.
*   **Improvements:** Dark mode optimization and skeletal loading animations.

________________________________________

## ⚙️ Multithreading
*   **Used:** `Executor` and `Retrofit` internal threads.
*   **Why:** Prevents blocking the Main Thread during heavy database insertions and AI processing.
*   **ANR Prevention:** All DB writes are wrapped in Background Executors; UI updates use `runOnUiThread`.

________________________________________

## 💾 Data Management
*   **Storage:** SQLite Database.
*   **Why:** Relational data (Laureates linked to Prizes) is best handled by SQL for efficient joining and filtering.
*   **Integrity:** Database versioning (currently v6) ensures schema migrations are handled correctly.

________________________________________

## 🌐 Networking
*   **Retrofit:** Used for REST API calls.
*   **Pagination:** Implements an offset/limit strategy to fetch 1000+ records in batches.
*   **Error Handling:** Retrofit callbacks handle timeout and no-connection scenarios gracefully.

________________________________________

## 🔐 Security
*   **API Keys:** Managed within the code (Note: For production, should be moved to local.properties/secrets).
*   **Data:** No user-sensitive data is collected.

________________________________________

## 🧪 Testing
*   **Unit Tests:** Data model parsing (JSON to POJO).
*   **UI Tests:** Navigation verification between fragments.

________________________________________

## 🐞 Error Handling
*   **Database:** Transactional integrity checks.
*   **API:** HTTP error code mapping and Toast notifications for users.
*   **AI:** Fallback messages if Gemini is unavailable.

________________________________________

## ⚡ Performance
*   **Optimization:** SQLite Transactions reduced data insertion time by 90%.
*   **Bottlenecks:** Initial full sync (handled with a Progress Bar).

________________________________________

## 🚀 Future Extensions
*   **Visualizations:** Map integration to show laureate locations globally.
*   **Statistics:** Charts showing prizes over time by category.
*   **Push Notifications:** Alerts for new Nobel Prize announcements in October.
