# Sudoku (Java)

A command-line Sudoku game written in Java.

## Requirements
- Java 21+
- Maven

## How to Run

```bash
git clone https://github.com/helloimvincent7/sudoku-app-java.git
cd sudoku-app-java
mvn package
java -jar target/sudoku-app-1.0-SNAPSHOT.jar
```

## How to Play

| Command    | Description                        |
|------------|------------------------------------|
| `A1 1`     | Place value 1 in row A, column 1   |
| `A1 clear` | Clear the value in row A, column 1 |
| `hint`     | Fill in the next empty cell        |
| `check`    | Check for rule violations          |
| `quit`     | Exit the game                      |

## Design & Assumptions

### Architecture
The project is split into three packages:
- `model` — Core data structures: `Grid`, `Cell`, `Command`
- `game` — Game logic: `GridGenerator`, `Validator`, `GameController`
- `io` — Input/output: `CommandParser`, `GridPrinter`

### Design Decisions
- **Sealed `Command` class** — Uses a sealed class with pattern matching to represent the different command types (`Place`, `Clear`, `Hint`, `Check`, `Quit`), making invalid states unrepresentable and exhaustive handling compiler-enforced.
- **`GridGenerator` holds the solution** — The generator retains the completed solution grid internally so it can provide hints without exposing the solution to the rest of the game.
- **Validation is separate from the grid** — `Validator` is kept independent of `Grid` so it can be reused for both the `check` command and win detection.

### Assumptions
- The puzzle always starts with 30 pre-filled cells (51 removed from a complete grid).
- A win is only detected after every cell is filled and passes validation.
- Pre-filled cells cannot be modified or cleared by the player.