# MainActivity Documentation

## 1. General Information
- **Name:** MainActivity
- **Type:** Activity (Main Entry Point)
- **Purpose:** This class serves as the main window of the application. It sets up the navigation structure and the top action bar (toolbar).
- **Interaction:** It hosts the `NavHostFragment`, which is a container that swaps different screens (Fragments) as the user navigates through the app.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `binding` | `ActivityMainBinding` | Accesses UI elements without `findViewById`. | Used to set the content view and access the toolbar. |

## 3. Detailed Methods Description
### `onCreate(Bundle savedInstanceState)`
- **Type:** Override Method (Lifecycle)
- **Return:** `void`
- **Params:** `Bundle savedInstanceState` (Saved state of the activity).
- **Logic:**
  1. Inflates the layout using ViewBinding.
  2. Sets the activity's content view to the root of the binding.
  3. Sets the toolbar as the app's support action bar.
  4. Finds the Navigation Host Fragment.
  5. Sets up the Action Bar to work with the Navigation Controller (updates the title and shows the back button automatically).
- **When called:** When the app starts.

### `onSupportNavigateUp()`
- **Type:** Override Method
- **Return:** `boolean` (True if navigation was handled).
- **Logic:**
  1. Finds the Navigation Controller.
  2. Tells the controller to go back (navigate up).
  3. If navigation isn't possible, calls the parent method.
- **When called:** When the user clicks the "Back" button in the top bar.

## 4. Lifecycle
- **onCreate:** Initializes the UI and navigation. The starting point for the app's visual existence.

## 5. UI Interaction
- **Toolbar:** Displays the app name or current screen title.
- **NavHostFragment:** The area where all other screens (like the list of laureates) are shown.
- **ViewBinding:** Used to safely link the code with the XML layout.

## 6. Interaction with other components
- **Navigation Component:** Manages the switching between different Fragments (screens).
- **Fragments:** Swapped inside this activity.

## 7. General Logic
The `MainActivity` acts like a "frame" for a picture. It doesn't show the data itself but provides the structure (top bar and navigation container) where the data (the pictures) can be displayed.

## 8. Simplified Explanation
Imagine a **shopping mall**. 
- **MainActivity** is the **mall building** itself. 
- The **Toolbar** is the **information desk** at the top.
- The **NavHostFragment** is the **store space** that changes depending on which store you walk into.
- The **NavController** is the **map** or the **elevator** that takes you from one floor to another.
