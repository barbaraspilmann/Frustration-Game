# Frustration Game Implementation

## Introduction

This document outlines my implementation of the Frustration board game for the 1CWK60 assessment. The project involved creating a Java implementation of the game with various rule variations and advanced features. Throughout this project, I faced several challenges, particularly with position tracking and movement logic, which I'll discuss in detail.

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

## Program Execution Flow

The game follows this general flow:

1. **Initialization**:
   - Create a GameConfig with desired variations
   - Initialize the Game with the config and dice
   - Set up players, board, and rules based on config

2. **Game Loop**:
   - Current player rolls dice
   - Calculate new position based on movement rules
   - Apply boundary checking (especially important for exact end rule)
   - Move player to new position
   - Check for hits and handle accordingly
   - Check win condition
   - Move to next player

3. **Game End**:
   - When a player reaches the end (according to the rules), game ends
   - Winner is determined and announced

## Challenges Faced and Solutions

### Position Tracking Issues

The most significant challenge I faced was correctly implementing the position tracking system. Initially, I struggled with two main issues:

1. **Step Index vs. Board Position Confusion**:
   I was mixing up the step index (position in the player's path array) with the actual board position (the number on the board). This caused incorrect hit detection and movement.

   **Solution**: I clearly separated these concepts by:
   - Using `getStepIndex()` for the player's position in their path array
   - Using `getBoardPosition()` to get the actual board position
   - Adding `getPositionFromStep()` to convert between them

2. **Win Condition Logic**:
   I initially had issues with the win condition logic, especially with the exact end variation. The game was incorrectly determining a win when a player reached the tail start index rather than the end position.

   **Solution**: I fixed this by properly checking if the player has reached or passed the end position:
   ```java
   // Changed from:
   won = (newStep >= player.getTailStartIndex());
   
   // To:
   won = (newStep >= player.getMaxStepIndex());
   ```

3. **Hit Detection Issues**:
   The hit detection was comparing step indices instead of actual board positions, causing the hit detection to fail.

   **Solution**: I modified the hit detection to compare board positions:
   ```java
   // Changed from:
   victim.getStepIndex() == newStep
   
   // To:
   victim.getBoardPosition() == currentPlayer.getBoardPosition()
   ```

## Variations and Advanced Features

### Required Variations

1. **Player must land exactly on END position**:
   - Implemented in `ExactEndMovementRule.java`
   - Added "bounce back" logic when a player overshoots
   - This was challenging to implement correctly, especially handling the boundary cases

2. **Player will be sent HOME when HIT**:
   - Implemented in `SendHomeHitRule.java`
   - Enhanced hit detection in `Game.java`
   - Had to be careful to check board positions, not step indices

3. **Single Die**:
   - Implemented in `SingleDie.java`
   - Simple implementation but required careful integration with the game logic

4. **Large Board**:
   - Implemented in `LargeBoard.java`
   - Required adjusting path generation and tail length calculations

### Advanced Features

5. **Four Players**:
   - Modified `Game.java` to support 4 players
   - Added home position mapping for all player colors
   - Implemented generic path generation for any player color

6. **Undo Feature**:
   - Implemented using the Memento pattern
   - Created `GameMemento.java` to store game state
   - Added undo functionality to `Game.java`
   - This was complex to implement, especially handling special cases like undoing hits

## Design Patterns Used

1. **Strategy Pattern**:
   - Used for movement rules (`MovementRule` interface with `BasicMovementRule` and `ExactEndMovementRule` implementations)
   - Used for hit rules (`HitRule` interface with `NoHitRule` and `SendHomeHitRule` implementations)
   - This allowed for easy swapping of different rule implementations based on game configuration

2. **Factory Pattern**:
   - Used in `Game` constructor to create appropriate objects based on configuration
   - This simplified the creation of different game components based on the selected variations

3. **Memento Pattern**:
   - Used for the undo feature
   - `GameMemento` class captures the game state
   - `Game` class creates and restores mementos
   - This allowed for cleanly implementing the undo functionality without exposing internal state

4. **Builder Pattern**:
   - Used in `GameConfig` to create configurations with different variations
   - This made it easy to enable/disable specific variations independently

## Testing Approach

I created two test classes:

1. **ScenarioTester.java**:
   - Tests specific scenarios as described in the assessment brief
   - Uses fixed dice sequences for predictable testing

2. **VariationTester.java**:
   - Tests all variations individually and in combination
   - Verifies that all features work correctly together

## Conclusion

Implementing the Frustration game was challenging, particularly dealing with position tracking and movement logic. The most difficult aspects were correctly implementing the hit detection and the exact end movement rule. Through careful design and the use of appropriate design patterns, I was able to create a flexible implementation that supports all the required variations and advanced features.

The key lessons I learned were:
1. Clearly separating step indices from board positions
2. Properly implementing boundary checking for movement
3. Using design patterns to create a flexible and maintainable design

If I were to improve this implementation further, I would add a graphical user interface and possibly implement additional variations like different board shapes or special board positions with unique effects.
