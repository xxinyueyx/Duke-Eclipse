# 🎮 Eclipse & Duke

A 2D cooperative puzzle platformer built with JavaFX. Inspired by the classic "Fireboy and Watergirl", this game is set in a thrilling Cybernetic World theme.

Two heroes, one mission. Survive deadly traps, trigger mechanisms, and reach the exits together!

## 🕹️ Controls

* **Eclipse**: Use Arrow Keys (`<` `>` to move, `^` to jump).


* **Duke**: Use WASD (`A` `D` to move, `W` to jump).


* **Goal**: Get both characters to their matching doors to complete the level.



## ✨ Features & Game Mechanics

* **Co-op Gameplay**: Control two unique characters simultaneously or play with a friend.


* **Progressive Levels**: Features 3 distinct levels, with each level introducing a new mechanism.


* **Dynamic Interactions**: Navigate through teleportation portals, collect keys, and unlock doors.


* **Physics Mechanics**: Custom realistic gravity handling for falling and jumping.


* **Timer System**: In-game timer to track level completion speed.


* **Immersive Audio**: Background music and sequence tracking via `MusicManager`.



## 🏗️ Project Architecture

The project consists of 11 core Java classes:

* `Main.java`: The entry point of the game application.


* `GameManager.java`: Handles core game loops, states, and death/win events.


* `WholeMap.java`: Manages the map layout and entity rendering.


* `Tile.java`: Defines the identity and hazard behaviors of tiles.


* `Eclipse.java` & `Duke.java`: Character logic, movement, and animations.


* `MenuManager.java`: UI manager for the startup screen and menus.


* `LevelManager.java`: Handles level selection and layout generation.


* `MusicManager.java`: Controls background music and media players.


* `GameTimer.java`: Tracks and updates the in-game time.


* `Tutorial_Screen.java`: Displays game instructions to the player.



## 💻 OOP Concepts Applied

This game was developed applying fundamental Object-Oriented Programming concepts:

* **Encapsulation**.


* **Inheritance**.


* **Polymorphism**.


* **Abstraction**.



## 👥 Developers

**Group 12 - OOP JAVA CST210 2025/04**

* Tung Xin Yue (CST2309677)


* Diesca Jessica (CST2309261)


* Xie Wanen (CST2309176)
