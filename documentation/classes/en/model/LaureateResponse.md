# LaureateResponse Documentation

## 1. General Information
- **Name:** LaureateResponse
- **Type:** Data Model (POJO / Wrapper)
- **Purpose:** This class matches the top-level structure of the JSON response from the Nobel Prize API. It acts as a "envelope" that contains the list of laureates and some metadata (like count).
- **Interaction:** Used by `NobelApiService` as the return type for internet calls.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `laureates` | `List<Laureate>` | The actual list of winners. | Extracted and saved to DB. |
| `meta` | `Meta` | Information about the response. | Contains the total number of items. |

## 3. Detailed Methods Description
### `getLaureates()`
- **Type:** Public Method
- **Return:** `List<Laureate>`
- **Logic:** Returns the list of laureates found inside the API response.

### `getMeta().getCount()`
- **Type:** Public Method
- **Return:** `int`
- **Logic:** Returns how many items were returned by the server.

## 4. Lifecycle
- Created temporarily when data is received from the internet, then discarded once the data is saved.

## 5. UI Interaction
- None directly.

## 6. Interaction with other components
- **Retrofit:** Uses this class to parse the entire JSON file received from the server.
- **LaureateRepository:** Extracts the list from this object to process it.

## 7. General Logic
The Nobel API doesn't just send a list of people; it sends a "Package" that includes the list plus some extra info. This class is designed to mirror that package structure.

## 8. Simplified Explanation
Imagine you ordered a **box of chocolates** online.
- **LaureateResponse** is the **delivery box**. 
- The **laureates** are the **chocolates** inside the box.
- The **meta** is the **packing slip** that says "This box contains 25 chocolates".
- You open the box, take out the chocolates (the laureates), and throw away the box.
