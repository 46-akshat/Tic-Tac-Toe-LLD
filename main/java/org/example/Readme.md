# Tic Tac Toe (Java LLD)

## 🎯 Problem Statement

Design and implement a **Tic Tac Toe** game in Java that supports:

* Multiple players (X, O, A, B, etc.)
* Configurable board size
* Win/draw detection
* Turn-based play using a queue (`Deque<Player>`)

---

## 📂 Class Design (UML)

```mermaid
classDiagram
    class Game {
        - GameBoard gameBoard
        - Deque<Player> players
        - Player player
        + startGame()
        - switchPlayer()
    }

    class GameBoard {
        - int size
        - PlayingPiece[][] board
        + printBoard()
        + placePiece(row:int, col:int, piece:PlayingPiece) boolean
        + checkWin(piece:PlayingPiece) boolean
        + isFull() boolean
    }

    class Player {
        - String name
        - PlayingPiece piece
        + getName()
        + getPlayingPiece()
    }

    enum PlayingPiece {
        X('X')
        O('O')
        A('A')
        B('B')
        C('C')
        EMPTY(' ')
        + getSymbol()
    }

    Game --> GameBoard
    Game --> Player
    Player --> PlayingPiece
    GameBoard --> PlayingPiece
```

---

## 🔄 Sequence Diagram (One Turn Flow)

```mermaid
sequenceDiagram
    participant Main
    participant Game
    participant Player
    participant GameBoard

    Main ->> Game: startGame()
    Game ->> Player: get current player
    Game ->> GameBoard: printBoard()
    Game ->> Player: prompt for (row, col)
    Player ->> Game: input row, col
    Game ->> GameBoard: placePiece(row, col, piece)
    GameBoard -->> Game: success/failure
    alt success
        Game ->> GameBoard: checkWin(piece)
        GameBoard -->> Game: true/false
        Game ->> GameBoard: isFull()
        GameBoard -->> Game: true/false
        Game ->> Game: switchPlayer()
    else failure
        Game ->> Player: "Cell occupied"
    end
```

---

## 🛠️ Design Patterns to Improve Design

1. **Strategy Pattern**: For supporting different win-checking algorithms or board rules.
2. **Observer Pattern**: To notify players of board updates or game state changes in real-time.
3. **Singleton Pattern**: Ensures a single `Game` instance, useful for centralized game management.
4. **Factory Pattern**: Dynamically creates `Player` or `PlayingPiece` instances, supporting extensibility.
5. **Command Pattern**: Encapsulates player moves, enabling undo/redo functionality.
6. **Template Method Pattern**: Could define skeleton of game flow in `Game` while allowing subclasses to customize certain steps.
7. **Decorator Pattern**: Can add additional behavior to players or pieces, e.g., scoring, highlighting moves, without modifying core classes.

---

## 📌 Key Concepts

* **Turn Management**: Using `Deque<Player>` to rotate players.
* **Board Abstraction**: `GameBoard` class encapsulates board state, win detection, and placement logic.
* **Extensibility**: Supports multiple players and custom board sizes.
* **Separation of Concerns**: `Game` manages flow, `GameBoard` handles board logic, `Player` stores player info.

---

