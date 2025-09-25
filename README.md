# Frustration Game Implementation

A Java implementation of the board game **Frustration**, created as part of the 1CWK60 Software Design and Architecture module.  
This project demonstrates object-oriented programming, software design patterns, and handling of game logic variations.

---

## Features
- Two board types: basic (18 positions) and large (36 positions)
- Variations:
   - Exact end rule
   - Hit/send-home rule
   - Single or double dice
- Supports up to 4 players
- Undo feature using the Memento pattern

---

## Design Patterns Used
- Strategy (movement rules, hit rules)
- Factory (game object creation)
- Builder (game configuration)
- Memento (undo feature)

---

## Key Classes and Responsibilities

### Core Game Structure

```mermaid
classDiagram
    Game --> Player
    Game --> Board
    Game --> Dice
    Game --> MovementRule
    Game --> HitRule
    Game --> GameConfig
    Game --> GameMemento
    
    class Game {
        -List~Player~ players
        -Board board
        -Dice dice
        -MovementRule movementRule
        -HitRule hitRule
        -GameConfig config
        -int currentPlayerIndex
        -boolean gameOver
        +playTurn()
        +undoLastMove()
    }
```

- **Game**: Central class that manages game state and coordinates interactions between components. Responsible for turn management, win condition checking, and hit detection.

- **Player**: Represents a player in the game. Tracks position, movement, and player-specific data. This was one of the most challenging classes to implement correctly due to the position tracking issues.

- **Board**: Interface for different board implementations. Defines methods for getting board dimensions and calculating positions.
  - **BasicBoard**: Implements an 18-position board with 3 tail positions.
  - **LargeBoard**: Implements a 36-position board with 6 tail positions.

- **Dice**: Interface for dice implementations.
  - **SingleDie**: Implements a single 6-sided die.
  - **TwoDice**: Implements two 6-sided dice.
  - **FixedDice**: Used for testing with predetermined sequences.

- **MovementRule**: Interface for different movement rule implementations.
  - **BasicMovementRule**: Allows landing on or beyond the END position.
  - **ExactEndMovementRule**: Requires landing exactly on the END position.

- **HitRule**: Interface for different hit rule implementations.
  - **NoHitRule**: Multiple players can occupy the same position.
  - **SendHomeHitRule**: Hit player is sent home.

- **GameConfig**: Configuration class using the Builder pattern to enable/disable variations.

- **GameMemento**: Implements the Memento pattern for the undo feature.
##  Known Issues & Future Improvements

This project was developed as part of a university module and, while functional, has areas that require refinement:

- **Initial move logic**  
  The basic game does not handle the initial move correctly.  
  Example: RED rolls a 5 and moves from HOME to position 5, but the correct position should be 6 (HOME = 1, +5 = 6).

- **Board subclassing**  
  Both `BasicBoard` and `LargeBoard` are implemented via subclassing, but their code is nearly identical.  
  This works but defeats the purpose of subclassing. A more flexible and reusable design is needed.

- **Large board implementation**  
  Contains errors that require correction.

- **Game rule placement**  
  Some rule logic is split between `Game` and the rule classes. This makes the code harder to maintain and should be consolidated into the appropriate rule classes.

- **Memento design**  
  Undo functionality is implemented using the Memento pattern. While it works, ideally the `Memento` should have been encapsulated within the `Player` class rather than exposed at the `Game` level.

- **General improvements**
   - Refactor duplicated code
   - Improve separation of concerns in rule handling
   - Revisit subclassing and consider composition or parameterized boards instead


## How to Run
1. Clone this repository
2. Compile and run with Java 17+:
   ```bash
   javac -d bin src/**/*.java
   java -cp bin Game

