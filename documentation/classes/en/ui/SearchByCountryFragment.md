# SearchByCountryFragment Documentation

## 1. General Information
- **Name:** SearchByCountryFragment
- **Type:** Fragment (Screen)
- **Purpose:** Allows users to filter Nobel laureates by their country of birth. It features an "Autocomplete" text box where the user can pick a country.
- **Interaction:** Uses `DBHelper` to get the list of available countries and filter laureates based on the selection.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `binding` | `FragmentSearchByCountryBinding` | UI access. | Accessing the AutocompleteTextView and the list. |
| `dbHelper` | `DBHelper` | Database access. | Getting the list of countries. |

## 3. Detailed Methods Description
### `setupCountrySpinner()`
- **Type:** Private Method
- **Logic:** 
  1. Asks `DBHelper` for a list of "Unique Countries" (countries that have at least one laureate).
  2. Sets up an `ArrayAdapter` to show these countries in a dropdown list as the user types.
  3. When a country is selected, it calls `displayLaureatesByCountry()`.
- **When called:** When the screen is first shown.

### `displayLaureatesByCountry(String country)`
- **Type:** Private Method
- **Logic:** 
  1. Calls `dbHelper.getLaureatesByCountry(country)`.
  2. Converts the results into a list of objects.
  3. Updates the adapter to show only these people.

## 4. Lifecycle
- **onCreateView:** Inflates the layout.
- **onViewCreated:** Initializes the search logic.

## 5. UI Interaction
- **AutoCompleteTextView:** A text box that suggests country names as you type.
- **RecyclerView:** Displays the filtered results.

## 6. Interaction with other components
- **DBHelper:** Provides the specific SQL query for country filtering.

## 7. General Logic
The class focuses on "Narrowing down". It provides a list of valid options (countries) so the user doesn't have to guess the correct spelling.

## 8. Simplified Explanation
Imagine you are in a **Travel Agency**.
- You tell the agent: "I want to see people from **Italy**".
- The agent (this Fragment) looks into their **directory** (the database) and pulls out only the files of laureates born in Italy.
- The **AutoComplete** is like the agent **finishing your sentence** as you start saying "Ital...".
