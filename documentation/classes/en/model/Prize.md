# Prize Documentation

## 1. General Information
- **Name:** Prize
- **Type:** Data Model (POJO)
- **Purpose:** Represents a single Nobel Prize award. It stores information about the year, category, motivation (reason for winning), and where the person worked.
- **Interaction:** Nested inside the `Laureate` class.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `year` | `String` | The year the prize was awarded. | Displayed in UI. |
| `category` | `Category` | The field of science or peace. | Physics, Medicine, etc. |
| `motivation` | `Motivation` | The official reason for the award. | Long text description. |
| `affiliations` | `List<Affiliation>` | The universities or organizations where the winner worked. | Used for "Scientific Diaspora" logic. |

## 3. Detailed Methods Description
### `getCategoryName()`
- **Type:** Public Method
- **Return:** `String`
- **Logic:** Returns the English name of the category (e.g., "Physiology or Medicine").

### `getMotivationText()`
- **Type:** Public Method
- **Return:** `String`
- **Logic:** Returns the official motivation text in English.

### `getAffiliationCountry()`
- **Type:** Public Method
- **Return:** `String`
- **Logic:** Checks the first organization the person worked for and returns the name of the country where that organization is located.
- **Feature:** Crucial for identifying laureates who won while working in a country different from their birth country.

## 4. Lifecycle
- Exists as a child of a `Laureate` object.

## 5. UI Interaction
- Used in the "Scientific Diaspora" screen to show the route from birth country to affiliation country (e.g., "Germany -> USA").

## 6. Interaction with other components
- **DBHelper:** Information from this class is saved into the `prizes` table.
- **GSON:** Maps JSON data from the Nobel API to these fields.

## 7. General Logic
This class captures the "What" and "Where" of the Nobel Prize. While the `Laureate` class focus on the "Who", this class focuses on the achievement itself.

## 8. Simplified Explanation
Imagine a **Medal**.
- **Prize** is the **medal** itself.
- On the front, it has the **Year** and the **Category** (like Physics).
- On the back, it has the **Reason** it was given.
- Attached to it is a small **Note** saying: "I won this while working at this University".
