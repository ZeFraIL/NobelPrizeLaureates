# RetrofitClient Documentation

## 1. General Information
- **Name:** RetrofitClient
- **Type:** Class (Singleton Pattern)
- **Purpose:** This class sets up the Retrofit library. Retrofit is the "engine" that allows the app to connect to the internet and download data.
- **Interaction:** Other classes (like `LaureateRepository`) call this class to get a working instance of the `NobelApiService`.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `BASE_URL` | `String` | The root address of the Nobel Prize API. | `https://api.nobelprize.org/` |
| `retrofit` | `Retrofit` | The main engine object. | Keeps a single instance of the connection engine. |

## 3. Detailed Methods Description
### `getApiService()`
- **Type:** Static Public Method
- **Return:** `NobelApiService`
- **Logic:** 
  1. Checks if the `retrofit` engine is already created.
  2. If not, it builds it using the `BASE_URL`.
  3. It adds a "Converter" (Gson) which is a tool that automatically translates JSON (server language) into Java objects (app language).
  4. Returns the service implementation.
- **When called:** Whenever the app needs to prepare for an internet request.

## 4. Lifecycle
- It follows the **Singleton** pattern, meaning it is created once when the app first needs it and stays "alive" in memory until the app is closed.

## 5. UI Interaction
- None. This is a configuration class.

## 6. Interaction with other components
- **Gson:** Used to translate data formats.
- **NobelApiService:** This class "builds" the code for that interface.

## 7. General Logic
The class ensures that the app doesn't waste energy and memory creating multiple internet connections. It creates one "bridge" to the server and lets everyone use it.

## 8. Simplified Explanation
Imagine you want to **call a friend abroad**.
- **RetrofitClient** is the **International Phone System**.
- Instead of building a new phone line every time you call, the system keeps one stable connection ready for you. 
- The **BASE_URL** is like the **country code** you need to dial first.
- The **Gson Converter** is like a **simultaneous translator** who makes sure you and your friend understand each other even if you speak different languages (JSON vs Java).
