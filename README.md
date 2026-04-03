# 🎮 Brick Breaker Game (Java)

A classic Brick Breaker game developed using Java, Swing, and AWT, where the player controls a paddle to bounce a ball and break all the bricks.

---

## 🚀 Overview

This project is a desktop-based arcade game inspired by the traditional Brick Breaker concept. The player must prevent the ball from falling and clear all bricks to win.

---

## ✨ Features

* 🎯 Paddle movement using keyboard input
* ⚡ Real-time ball movement with collision detection
* 🧱 Dynamic brick layout using `MapGenerator`
* 📊 Score tracking system
* 🔄 Restart functionality after game over

---

## 🛠️ Tech Stack

* Java
* Java Swing (GUI)
* AWT (Event Handling)

---

## 📁 Project Structure

```
BrickBreaker/
│
├── Main.java          # Entry point (launches the game window)
├── GamePlay.java      # Core game logic (paddle, ball, collisions)
└── MapGenerator.java  # Generates and manages bricks
```

---

## ⚙️ How It Works

* The Main class (initializes the game window.)
* GamePlay class:

  * Handles rendering
  * Controls ball movement
  * Detects collisions (ball ↔ paddle, bricks, walls)
* MapGenerator class:

  * Creates brick layout
  * Updates bricks after collision

---

## ▶️ How to Run

### Compile

```
javac BrickBreaker/*.java
```

### Run

```
java BrickBreaker.Main
```

---

## 🎮 Controls

* ⬅️ Left Arrow → Move paddle left
* ➡️ Right Arrow → Move paddle right
* 🔄 Enter → Restart game

---

## 🧠 Concepts Used

* Object-Oriented Programming (OOP)
* Event Handling (KeyListener, ActionListener)
* GUI development using Swing
* Game loop logic using Timer

---

## 💡 Future Improvements

* Add multiple levels 🎯
* Add sound effects 🔊
* Add pause/resume feature
* Improve UI design

---

## 👨‍💻 Author

**Prithiraj Ghosh**

---

## ⭐ Support

If you like this project, consider giving it a ⭐ on GitHub!
