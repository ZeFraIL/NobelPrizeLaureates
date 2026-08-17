# Laureate Documentation

## 1. General Information
- **Name:** Laureate
- **Type:** Data Model (POJO)
- **Purpose:** Represents a single Nobel Prize winner (a person or an organization). It holds all personal details and the list of prizes they won.
- **Interaction:** Created from JSON by Retrofit, saved to the database by `DBHelper`, and displayed in lists by the `LaureateAdapter`.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `id` | `String` | Unique identifier from the Nobel API. | Database Primary Key. |
| `knownName` | `Name` | The common name of the person. | Displayed in UI. |
| `gender` | `String` | Gender of the laureate. | Statistical info. |
| `birth` | `Birth` | Details about birth date and place. | Detail display. |
| `nobelPrizes` | `List<Prize>` | List of awards won by this laureate. | Database and UI. |

## 3. Detailed Methods Description
### `getName()`
- **Type:** Public Method
- **Return:** `String`
- **Logic:** Tries to get the English name of the person; if it's an organization, it gets the organization name.
- **When called:** Used by the adapter to show the name in the list.

### `getBirthCountry()`
- **Type:** Public Method
- **Return:** `String`
- **Logic:** Navigates through nested objects (`birth` -> `place` -> `country`) to find the country name in English. It also checks "countryNow" if the historical country name changed.

### `getWikiUrl()`
- **Type:** Public Method
- **Return:** `String`
- **Logic:** Returns the link to the English Wikipedia page of the laureate.

## 4. Lifecycle
- This is a simple data object. It exists as long as it's kept in a list or variable.

## 5. UI Interaction
- Used by ViewBinding in the `LaureateAdapter` to fill `TextViews` with names and birth details.

## 6. Interaction with other components
- **GSON Annotations:** Uses `@SerializedName` to match JSON fields from the internet to Java variables.
- **Prize class:** Contains a list of `Prize` objects.

## 7. General Logic
This class is a "Container". It doesn't perform actions, it just holds information in a structured way so the app can easily access "the name of the country where this specific person was born".

## 8. Simplified Explanation
Imagine a **Passport**.
- **Laureate** is the **passport** itself.
- It contains the **ID number**, **Name**, and **Birthplace**.
- It also has a special section (the `nobelPrizes` list) where **Visas** (the prizes) are stamped.
- When the app wants to know who someone is, it just "opens the passport" and reads the information inside.
