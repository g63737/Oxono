# Oxono Game

A strategic board game implementation in Java with both console and JavaFX graphical interfaces.

## Table of Contents

- [About](#about)
- [Game Rules](#game-rules)
- [Features](#features)
- [Architecture](#architecture)
- [Getting Started](#getting-started)
- [How to Play](#how-to-play)
- [Design Patterns](#design-patterns)
- [Project Structure](#project-structure)

## About

Oxono is a two-player strategic board game played on a 6x6 grid. Players control Totems (special pieces) and place Tokens to form winning patterns. The game features a human player competing against a computer opponent with a random strategy.

## Game Rules

### Objective
Be the first player to align **4 tokens** in a row or column that share either:
- The same **color** (Pink or Black), OR
- The same **symbol** (X or O)

### Game Components
- **Board**: 6x6 grid
- **Totems**: Two special pieces (X and O) that can be moved
- **Tokens**: Player pieces (X and O) placed on the board
- **Players**: 
  - Pink Player (Human) - 8 X tokens and 8 O tokens
  - Black Player (Computer) - 8 X tokens and 8 O tokens

### Gameplay
Each turn consists of two phases:

1. **Move Phase**: 
   - Select one of your Totems (X or O)
   - Move it to a valid position on the board
   - Movement rules:
     - Can move in straight lines (up, down, left, right) to any empty cell
     - If blocked, can jump over obstacles to reach the next empty cell
     - If completely blocked, can move to any empty cell on the board

2. **Insert Phase**:
   - Place a token matching the Totem you just moved
   - Must place adjacent to the Totem if possible
   - If no adjacent cells are available, can place anywhere on the board

### Winning Conditions
- Align 4 tokens in a row (horizontally)
- Align 4 tokens in a column (vertically)
- Tokens match by color OR symbol
- Draw occurs if the board is full with no winner

## Features

- **Dual Interface**: Console and JavaFX graphical versions
- **Smart AI**: Computer opponent with random strategy
- **Undo/Redo**: Full command pattern implementation for move reversal
- **Visual Feedback**: 
  - Highlighted valid moves in the GUI
  - Color-coded tokens (Pink/Black)
  - Distinct Totem visualization (Blue circles)
- **Game State Management**: 
  - Move and Insert phases
  - Win detection
  - Draw detection
  - Surrender option
- **Observer Pattern**: Real-time UI updates

## Architecture

The project follows the **Model-View-Controller (MVC)** pattern:

### Model
- `Game`: Main game logic and state management
- `Board`: 6x6 grid management and validation
- `Player` / `ComputerPlayer`: Player representations
- `Pawn` (abstract): Base class for game pieces
  - `Totem`: Movable special pieces
  - `Token`: Placeable game tokens
- `CommandManager`: Undo/redo functionality

### View
- **Console View**: `OxonoConsoleView` - Terminal-based display
- **JavaFX View**: 
  - `GameView`: Main game window
  - `BoardView`: Grid display
  - `CellView`: Individual cell rendering
  - `ButtonView`: Game controls (Undo/Redo/Surrender)
  - `ContextView`: Game information display

### Controller
- `Controller`: Console game flow management
- `ControllerFx`: JavaFX event handling and game flow

## Getting Started

### Prerequisites
- Java 11 or higher
- JavaFX SDK (for graphical version)

### Running the Console Version
```bash
javac -d bin src/g63737/dev3/oxono/**/*.java
java -cp bin g63737.dev3.oxono.Main
```

### Running the JavaFX Version
```bash
javac -d bin --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls src/g63737/dev3/oxono/**/*.java
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -cp bin g63737.dev3.oxono.MainFx
```

## How to Play

### Console Version
1. The game displays the current board state
2. Choose which Totem to move (O or X)
3. Enter row and column coordinates for the move
4. Optionally use Undo/Redo commands
5. Enter coordinates to place your token
6. Type 'q' to surrender

### JavaFX Version
1. **Move Phase**: Click on a Totem (X or O) to select it
   - Valid move positions will be highlighted in green
2. Click on a highlighted cell to move the Totem
3. **Insert Phase**: Click on a cell to place your token
4. Use buttons for:
   - **Undo**: Reverse your last action
   - **Redo**: Restore an undone action
   - **Surrender**: End the game

## Design Patterns

### Command Pattern
- `Command` interface
- `MoveCommand`: Encapsulates Totem movement
- `InsertCommand`: Encapsulates Token insertion
- `CommandManager`: Manages undo/redo stacks

### Observer Pattern
- `Observable` interface
- `Observer` interface
- Views observe the Game model for automatic updates

### Strategy Pattern
- `Strategy` interface
- `RandomStrategy`: Computer AI implementation
- Allows for easy addition of new AI strategies

### MVC Pattern
- Clear separation between game logic, display, and user input
- Multiple view implementations (Console and JavaFX)

## Project Structure

```
src/g63737/dev3/oxono/
├── Main.java                    # Console application entry point
├── MainFx.java                  # JavaFX application entry point
├── Model/
│   ├── Game.java               # Main game logic
│   ├── Board.java              # Board management
│   ├── Player.java             # Player representation
│   ├── ComputerPlayer.java     # AI player
│   ├── Pawn.java               # Abstract piece
│   ├── Totem.java              # Movable piece
│   ├── Token.java              # Placeable piece
│   ├── CommandManager.java     # Undo/redo manager
│   ├── MoveCommand.java        # Move command
│   ├── InsertCommand.java      # Insert command
│   ├── Position.java           # Board coordinates
│   ├── Color.java              # Player colors
│   ├── Symbol.java             # X and O symbols
│   ├── GameState.java          # Game phases
│   ├── Directions.java         # Movement directions
│   └── RandomStrategy.java     # AI strategy
├── View/
│   ├── OxonoConsoleView.java   # Console display
│   ├── GameView.java           # Main JavaFX view
│   ├── BoardView.java          # Grid view
│   ├── CellView.java           # Cell rendering
│   ├── ButtonView.java         # Control buttons
│   ├── ContextView.java        # Game info display
│   └── InputView.java          # Input handling
├── Controller/
│   ├── Controller.java         # Console controller
│   └── ControllerFx.java       # JavaFX controller
└── Util/
    ├── Command.java            # Command interface
    ├── Observable.java         # Observer pattern
    ├── Observer.java           # Observer interface
    └── Strategy.java           # Strategy interface
```

## Game States

- **Move**: Player selects and moves a Totem
- **Insert**: Player places a Token
- **Win**: A player has won
- **Surrender**: A player has given up
- **Draw**: Board is full with no winner

## Technical Details

### Key Classes

**Game.java**
- Central game logic controller
- Manages game state transitions
- Implements Observable for view updates
- Handles win/draw conditions

**Board.java**
- 6x6 grid management
- Move validation logic
- Position tracking for Totems
- Empty cell detection

**CommandManager.java**
- Implements Command pattern
- Maintains undo/redo stacks
- Supports reversible operations

**Player.java / ComputerPlayer.java**
- Token inventory management
- Color assignment
- Strategy pattern integration for AI

## Contributors

Project developed as part of the DEV3 course (g63737)

## License

Educational project - Academic use only
