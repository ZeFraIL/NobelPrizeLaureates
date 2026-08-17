# DBHelper Documentation

## 1. General Information
- **Name:** DBHelper
- **Type:** Class (Extends `SQLiteOpenHelper`)
- **Purpose:** Manages the local SQLite database. It handles table creation, updates, and provides methods to save and retrieve Nobel Prize data.
- **Interaction:** Used by the `LaureateRepository` to save downloaded data and by Fragments to search for specific laureates.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `DATABASE_NAME` | `String` | The filename of the database on the phone. | `nobel_prize.db` |
| `DATABASE_VERSION` | `int` | Version number to manage structure changes. | Currently `6`. |
| `TABLE_LAUREATES` | `String` | Name of the table storing person info. | SQL queries. |
| `TABLE_PRIZES` | `String` | Name of the table storing prize info. | SQL queries. |

## 3. Detailed Methods Description
### `onCreate(SQLiteDatabase db)`
- **Type:** Override
- **Logic:** Runs SQL commands to create two tables: `laureates` (for people) and `prizes` (for their awards).
- **When called:** The very first time the app tries to use the database.

### `insertLaureates(List<Laureate> laureates)`
- **Type:** Public Method
- **Logic:** Uses a "Transaction" (a safe way to do many things at once). For each laureate, it saves their personal info and then calls `insertPrize` for each of their Nobel prizes.
- **Pitfall:** If it fails halfway, the transaction ensures no partial/corrupt data is saved.

### `getUniqueCountries()` / `getUniqueYears()` / `getUniqueCategories()`
- **Type:** Public Methods
- **Return:** `List<String>`
- **Logic:** Runs a `SELECT DISTINCT` SQL query to get a list of all countries, years, or categories present in the database without duplicates.
- **When called:** Used to fill the dropdown menus (Spinners) in search screens.

### `getScientificDiaspora()`
- **Type:** Public Method
- **Return:** `Cursor`
- **Logic:** Complex SQL query that joins the person table with the prizes table. It looks for people whose "Birth Country" is different from their "Affiliation Country" (where they worked when they won).
- **Feature:** It filters out empty values and handles cases where countries might have slightly different names.

## 4. Lifecycle
- Not a lifecycle component itself, but it is created when needed (usually when a Fragment starts).

## 5. UI Interaction
- Does not interact with the UI directly. It provides `Cursor` objects which are like "lists of results" that the UI then displays using an `Adapter`.

## 6. Interaction with other components
- **LaureateRepository:** Receives data to be saved.
- **Fragments:** Responds to search requests (by year, country, etc.).

## 7. General Logic
This class is the "Memory" of the app. It makes sure that even if there is no internet, the app can still show the laureates it downloaded previously. It organizes data into two connected tables (a relational database).

## 8. Simplified Explanation
Imagine a **library**.
- **DBHelper** is the **librarian** and the **bookshelves**.
- **insertLaureates** is the process of **stocking the shelves** with new books.
- **getUniqueYears** is like the librarian making a **list of all publication years** found in the library.
- **getLaureatesByCountry** is like asking the librarian: "Show me all authors from France".
