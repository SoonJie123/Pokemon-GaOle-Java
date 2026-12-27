# Pokémon Ga-Olé — Java OOP Console Game

A console-based **Pokémon Ga-Olé** arcade game built in **Java**, featuring player profiles, course and opponent selection, turn-based battles, extra battles, medals, high scores, and ASCII art.

## Overview

Developed as a group coursework project for Object-Oriented Programming Fundamentals, this application recreates the **Pokémon Ga-Olé** experience in the terminal through a modular, package-structured Java codebase separating core domain models (`core`) from gameplay and presentation logic (`mechanics`).

## Key Features & OOP Architecture

- **Modular Package Design:** Separates data models and persistence (`src/core/`) from battle flow and console presentation (`src/mechanics/`).
- **Core Domain Modeling (`core`):** Encapsulates game entities and rules across dedicated classes for `Pokemon`, `PokemonDatabase`, `Move`, `SpecialMove`, `Type`, `PokeBall`, `Player`, `PlayerProfile`, `Enemy`, `Course`, `Medal`, `Score`, and `HighScore`.
- **Battle & Visual Mechanics (`mechanics`):** Implements turn-based combat, catching, and trading in `Battle`, bonus encounters in `ExtraBattle`, and formatted console ASCII art in `VisualEnhancer`.
- **Persistent Profiles & High Scores:** Supports player profiles and high-score tracking, creating local save files in the working directory when run.

## Requirements

- **Java Development Kit (JDK):** JDK 16 or later

## Project Structure

```text
Pokemon-GaOle-Java/
├── .gitignore
├── README.md
└── src/
    ├── Main.java                 # Application entry point
    ├── core/
    │   ├── Course.java
    │   ├── Enemy.java
    │   ├── HighScore.java
    │   ├── Medal.java
    │   ├── Move.java
    │   ├── Player.java
    │   ├── PlayerProfile.java
    │   ├── PokeBall.java
    │   ├── Pokemon.java
    │   ├── PokemonDatabase.java
    │   ├── Score.java
    │   ├── SpecialMove.java
    │   └── Type.java
    └── mechanics/
        ├── Battle.java
        ├── ExtraBattle.java
        └── VisualEnhancer.java
```

## Compile and Run

### 1. Clone the Repository

```bash
git clone https://github.com/SoonJie123/Pokemon-GaOle-Java.git
cd Pokemon-GaOle-Java
```

### 2. Compile and Launch

From the project root:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/Main.java src/core/*.java src/mechanics/*.java
java -cp out Main
```

- **Windows UTF-8 Tip:** If accented letters or emoji render incorrectly in the terminal, run `chcp 65001` first and launch with `java "-Dstdout.encoding=UTF-8" -cp out Main` (JDK 19 or later).
- **Save Files:** Save files are generated automatically in the folder you run the game from.

## Disclaimer

*Unofficial, non-commercial student project created for educational and portfolio purposes. Pokémon and Pokémon Ga-Olé are trademarks of their respective owners (Nintendo, Creatures Inc., GAME FREAK inc. / The Pokémon Company). This project is not affiliated with or endorsed by them.*
