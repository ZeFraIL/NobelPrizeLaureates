# SearchByYearFragment Documentation

## 1. General Information
- **Name:** SearchByYearFragment
- **Type:** Fragment (Screen)
- **Purpose:** Allows users to find Nobel laureates who won in a specific year.
- **Interaction:** Similar to the Country fragment, but filters by the `year` field in the `prizes` table.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `binding` | `FragmentSearchByYearBinding` | UI access. | Accessing the year selection box. |
| `dbHelper` | `DBHelper` | Database access. | Getting the list of years. |

## 3. Detailed Methods Description
### `setupYearSpinner()`
- **Type:** Private Method
- **Logic:** Retrieves all years from the database where a prize was awarded and shows them in an autocomplete list.
- **When called:** On screen startup.

### `displayLaureatesByYear(String year)`
- **Type:** Private Method
- **Logic:** Calls the database to find all laureates associated with the selected year and updates the list.

## 4. Lifecycle
- **onCreateView / onViewCreated:** Standard fragment initialization.

## 5. UI Interaction
- **AutoCompleteTextView:** For choosing a year.
- **RecyclerView:** For showing the winners of that year.

## 6. Interaction with other components
- **DBHelper:** Executes the JOIN query between laureates and prizes.

## 7. General Logic
This fragment helps users explore history year by year.

## 8. Simplified Explanation
Imagine a **Time Machine**.
- You set the dial to **"1921"**.
- The time machine (this Fragment) shows you everyone who received a Nobel Prize that year (like Albert Einstein).
