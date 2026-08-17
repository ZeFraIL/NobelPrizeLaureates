# LaureateRepository Documentation

## 1. General Information
- **Name:** LaureateRepository
- **Type:** Repository Class
- **Purpose:** Acts as a data coordinator. It decides when to fetch data from the internet and manages the process of saving it into the local database.
- **Interaction:** Used by Fragments (like `LaureatesListFragment`) to refresh data.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `dbHelper` | `DBHelper` | Access to the local database. | Saving downloaded data. |

## 3. Detailed Methods Description
### `refreshLaureates(OnDataLoadedListener listener)`
- **Type:** Public Method
- **Logic:** Starts the data download process from page 0. It uses a "Listener" to tell the UI when it's done or if it failed.
- **When called:** When the user opens the list or clicks "refresh".

### `fetchPage(int offset, OnDataLoadedListener listener)`
- **Type:** Private Method (Recursive)
- **Params:** `offset` (where to start), `listener`.
- **Logic:** 
  1. Calls the API to get 100 laureates.
  2. If successful, it tells `DBHelper` to save them.
  3. **Crucial:** It then calls itself again (`fetchPage`) with a higher offset (e.g., 100, then 200) until the server says there are no more laureates.
  4. If it fails, it reports an error via the listener.
- **Feature:** This "Paging" logic ensures the app can download thousands of records without crashing.

## 4. Lifecycle
- Created by fragments. It doesn't have its own lifecycle but performs background work.

## 5. UI Interaction
- Uses an Interface (`OnDataLoadedListener`) to communicate back to the UI (to hide progress bars or show error messages).

## 6. Interaction with other components
- **RetrofitClient:** To make network requests.
- **DBHelper:** To store the results.

## 7. General Logic
This class is the "Project Manager". It knows that data exists in two places: the Internet (slow/unreliable) and the Database (fast/local). Its job is to sync the two.

## 8. Simplified Explanation
Imagine a **Water Tank** system.
- The **Internet** is the **river** far away.
- The **Database** is your **water tank** at home.
- **LaureateRepository** is the **pump and pipes**.
- When you "refresh", the repository pumps water from the river into your tank in small buckets (pages of 100). 
- Once your tank is full, you can use the water (see the laureates) even if the river dries up (you go offline).
