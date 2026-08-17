# QuizFragment Documentation

## 1. General Information
- **Name:** QuizFragment
- **Type:** Fragment (Screen)
- **Purpose:** An interactive game where the user has to guess a "Secret Laureate" by asking questions. It uses AI (Gemini) to provide hints.
- **Interaction:** Uses `DBHelper` to pick a random person and filter the list, and Google's Generative AI to chat with the user.

## 2. Variables Table
| Name | Type | Purpose | Usage |
| :--- | :--- | :--- | :--- |
| `targetLaureate` | `Laureate` | The person to be guessed. | Secret target. |
| `model` | `GenerativeModelFutures` | Google Gemini AI interface. | Generating hints. |
| `hintsLeft` | `int` | Game counter. | Limits the number of questions to 4. |

## 3. Detailed Methods Description
### `startNewQuiz()`
- **Type:** Private Method
- **Logic:** 
  1. Picks a random laureate from the database using `dbHelper.getRandomLaureate()`.
  2. Resets the hints counter to 4.
  3. Shows the full list of candidates in the RecyclerView.
  4. Resets the AI chat box message.

### `handleUserQuestion()`
- **Type:** Private Method
- **Logic:** 
  1. Sends the user's text to the Gemini AI.
  2. Tells the AI: "The secret person is [Name]. Answer the user's question with a hint, but don't say the name".
  3. Asks the AI to add special tags (like `[FILTER_YEAR: 1921]`) if the user's question correctly identified a fact.

### `processAiResponse(String aiText)`
- **Type:** Private Method
- **Logic:** 
  1. Cleans the AI text (removes the secret tags).
  2. Displays the hint to the user.
  3. If tags were found, it updates the list (e.g., if the AI confirms the person is from Germany, the list will now only show Germans).
  4. Subtracts 1 from `hintsLeft`.

## 4. Lifecycle
- Standard lifecycle, with AI cleanup in `onDestroyView`.

## 5. UI Interaction
- **EditText:** For typing questions to the AI.
- **Button (Send):** Triggers the AI request.
- **TextView (AiMessage):** Shows the hint.
- **RecyclerView:** Shows the "Possible Candidates" that fit the confirmed hints.

## 6. Interaction with other components
- **Google Gemini API:** External service for natural language processing.
- **DBHelper:** For picking a random person and performing "Multi-filter" searches (category + year + country).

## 7. General Logic
The fragment implements a "20 Questions" style game. It leverages AI to make the game dynamic and interactive, and uses database filtering to help the user visually see their progress as the list of candidates gets smaller.

## 8. Simplified Explanation
Imagine you are playing **"Who is it?"**.
- **QuizFragment** is the **game master**.
- The master picks a **secret card** (the target laureate).
- You ask: "Is it a woman?".
- The master (with the help of a **smart robot** - the AI) says: "Yes!".
- Suddenly, all the **cards of men fall down** (the list is filtered), and you only see the women.
- You have only **4 turns** to guess correctly!
