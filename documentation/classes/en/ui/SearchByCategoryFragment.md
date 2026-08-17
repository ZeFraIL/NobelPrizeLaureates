# SearchByCategoryFragment Documentation

## 1. General Information
- **Name:** SearchByCategoryFragment
- **Type:** Fragment (Screen)
- **Purpose:** Filters laureates by the category of their prize (e.g., Physics, Chemistry, Peace).
- **Interaction:** Uses `DBHelper` to find unique categories and filter the list.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `binding` | `FragmentSearchByCategoryBinding` | UI access. | Accessing the category dropdown. |
| `dbHelper` | `DBHelper` | Database access. | Getting the list of categories. |

## 3. Detailed Methods Description
### `setupCategorySpinner()`
- **Type:** Private Method
- **Logic:** Fetches categories from the `prizes` table and populates the autocomplete view.
- **When called:** On initialization.

### `displayLaureatesByCategory(String category)`
- **Type:** Private Method
- **Logic:** Queries the database for all people who won in the selected category and shows them in the RecyclerView.

## 4. Lifecycle
- Standard Fragment lifecycle.

## 5. UI Interaction
- **AutoCompleteTextView:** To choose a category.
- **RecyclerView:** To show the results.

## 6. Interaction with other components
- **DBHelper:** Provides filtered results from the local database.

## 7. General Logic
Simplifies browsing by scientific or social interest field.

## 8. Simplified Explanation
Imagine a **Science Fair** with different **Sections**.
- This Fragment is like the **signpost** at the entrance.
- You click on **"Physics"**, and it points you to all the booths of the famous physicists.
