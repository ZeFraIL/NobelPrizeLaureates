# LaureateAdapter Documentation

## 1. General Information
- **Name:** LaureateAdapter
- **Type:** RecyclerView Adapter
- **Purpose:** This class is a "bridge" that takes a list of Laureate objects and turns them into visual rows in a list on the screen.
- **Interaction:** Used by almost all Fragments in the app to display search results.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `laureates` | `List<Laureate>` | The current list being displayed. | Used by RecyclerView. |
| `laureatesFull` | `List<Laureate>` | A backup of the full list. | Used for searching/filtering. |
| `listener` | `OnItemClickListener` | Handles clicks on list items. | Navigates to details. |

## 3. Detailed Methods Description
### `filter(String query)`
- **Type:** Public Method
- **Logic:** 
  1. Takes a search string.
  2. If empty, restores the full list.
  3. If not, loops through the full list and picks only laureates whose name contains the search string.
  4. Calls `notifyDataSetChanged()` to refresh the screen.
- **When called:** When the user types in the search bar.

### `onBindViewHolder(ViewHolder holder, int position)`
- **Type:** Override
- **Logic:** 
  1. Gets the laureate data for the current row.
  2. Sets the name in a `TextView`.
  3. Formats the birth date and country (e.g., "1921 | Germany").
  4. **Special Feature:** If the person moved to another country, it shows a "Migration Arrow" (Birth Country ➔ Affiliation Country).
  5. Sets up the click listener for the row.
- **When called:** Automatically by Android when a row becomes visible.

## 4. Lifecycle
- Created when a fragment starts. It is cleared when the list is no longer needed.

## 5. UI Interaction
- **ItemLaureateBinding:** Accesses the XML elements of a single row (`tvName`, `tvDetails`).
- **Events:** Handles the click event on each row to trigger an action in the fragment.

## 6. Interaction with other components
- **Laureate Model:** Reads data from this object.
- **Fragments:** Sends click events back to them.

## 7. General Logic
The adapter is like a **Translator**. It doesn't know what a "Laureate" is, but it knows how to put a name into a specific box on the screen. It also handles the logic for the "Live Search".

## 8. Simplified Explanation
Imagine a **Photo Album**.
- **LaureateAdapter** is the **page creator**. 
- It takes a **stack of photos** (the data list) and **sticks them into the slots** of the album page one by one.
- If you ask for a "Filter", it's like asking the album creator to **hide all photos except those of people with glasses**. 
- The **onBindViewHolder** is the step where the creator **writes the name under each photo**.
