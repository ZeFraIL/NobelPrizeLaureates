# ScientificDiasporaFragment Documentation

## 1. General Information
- **Name:** ScientificDiasporaFragment
- **Type:** Fragment (Screen)
- **Purpose:** Highlights Nobel laureates who were born in one country but won the prize while working in another country. It visualizes the "Brain Drain" or scientific migration.
- **Interaction:** Uses a complex database query to identify these specific laureates.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `binding` | `FragmentScientificDiasporaBinding` | UI access. | Accessing the list. |
| `dbHelper` | `DBHelper` | Database access. | Running the diaspora query. |

## 3. Detailed Methods Description
### `displayDiaspora()`
- **Type:** Private Method
- **Logic:** 
  1. Calls `dbHelper.getScientificDiaspora()`.
  2. This query compares `birthCountry` with `affiliationCountry`.
  3. The results are packed into a list.
  4. If the list is empty, it shows a Toast message suggesting a data refresh.
  5. Updates the adapter to show the migration route.

## 4. Lifecycle
- Standard fragment lifecycle.

## 5. UI Interaction
- Displays names and a route like "Poland ➔ France" (for Marie Curie).

## 6. Interaction with other components
- **DBHelper:** The heavy lifting of logic happens in the SQL query inside DBHelper.

## 7. General Logic
This is an educational screen that shows how science transcends borders and how scientists often move to different countries to conduct their research.

## 8. Simplified Explanation
Imagine a **World Map** with **Arrows**.
- This screen shows you the **journey of geniuses**.
- It tells you: "This person was born in **Country A**, but they discovered something amazing while working in **Country B**".
- It's like tracking a **superhero** who moved to a different city to set up their secret lab.
