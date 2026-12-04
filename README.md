# Tic Tac Toe Game 

A console Tic Tac Toe game in Java. You play as **X** against a Bot (**O**).

## How to Play
1. Run the game and choose a mode:
   - `1` One round
   - `2` Best of 3
2. The board shows spots numbered 1 to 9:
```
 1 | 2 | 3
---*---*---
 4 | 5 | 6
---*---*---
 7 | 8 | 9
```
3. Enter a spot number to place your X.
4. The Bot picks a random free spot for O.
5. Get 3 in a row (row, column or diagonal) to win.

## Features
- Game board built with a 2D array
- Numbered spots that change to X or O when played
- Input validation: invalid numbers, taken spots, and letters are rejected
- Bot picks a random valid spot
- Win and draw detection
- One round or best of 3 with a scoreboard and final champion

## Concepts Used
- 2D Arrays
- Methods (with parameters and return values)
- Loops and Conditions
- Scanner and Random
- Exception handling: `try`, `catch`, `finally`, `throw`, `throws`

## How to Run
1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Run `src/Main.java`.

## Author
Lama Bejad – Java Bootcamp, Tuwaiq Academy.
