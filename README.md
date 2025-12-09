Battleship Game 
The battleship game will feature two-player that was implemented using Java with deep use of data structures and algorithms.

The Project Overview

The project implementation will feature a console battleship board game for two players. Each player will take turns placing ships on a grid of 10 x 10 and will take turns attempting to sink the opponent's fleet by guessing the opponent's ship coordinates. 

Team Members
1.
2.
3.

 Battleship Game Features
1. It will be a two-player game. 
2. Each player will have 5 types of ships: carrier, battleship, cruiser, submarine, and destroyer. 
3. The grid implemented was 10 x 10. 
4. Ships cannot be placed on the same coordinate, preventing overlapping, and cannot be placed out of the grid. 
5. Visual feedback will be provided showing ship coordinates, Hit (X), Miss (O), as well as ships (S).
6. When one player manages to sink the opponent's ship, the game will automatically end. 
7. The binary search tree algorithm will track all attacks in a well-sorted manner.  

Data Structures and Algorithms

1. Stack ADT (Board.Java)  It will implement the last-in-first-out feature that will enable all moves to be tracked. These methods, such as push(), isEmpty(), and pop(), will also enable undo functionality to be effective.

2. Queue ADT (Ship.java)  It will implement first-in-first-out methodology to manage ship parts.

3. Binary Search Tree (AttackTree.java)   Methods used include insert(), search(), and insert(),search(),displayinOrder(). This method will ensure a sorted attack history is maintained.

4. HashMap ADT (Board.java, GameStatictics.java)   It will ensure average time complexity is achieved whereby the number of entries will not affect the time used to run the program.

5. Sort (GameStaticstics.java)   Quicksort will maintain O(n log n) average time complexity, and mergesort will maintain O(n log n) time complexity. Will act as a stabilizer.   

6. HashSet (Board.java)   It will be responsible for tracking attacked positions, preventing players from attacking the same position twice.

Running Requirements.

 Java JDK 25 or higher.
 JUnit 5 is for running tests.
 
 Compile
  javac -d bin src\*.java                                             
  
Run the game.
cd bin
Java BattleshipGame 

Playing MenuPhase 
1: Setup Playersenter their names. Each player will be required to place 5 ships on the grid. The player will also be required to choose a starting position, either horizontal or vertical. 

Phase 2: BattlePlayers will take turns.The player will enter coordinates to attack, e.g., (2 4).. To view attack history, the player will type (stats).The game will notify the player by displaying "Miss," "Hit," or "Sunk."

Phase 3: EndgameThe first player to sink all of the opponent's will win.. A board will be displayed for all statistics.

Testing
All 62 test cases passed successfully.