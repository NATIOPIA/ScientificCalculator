# Scientific Calculator & Unit Converter

This project is a JavaFX-based desktop application that started as a simple calculator
assigned by a Java Programming instructor. Over time, it has been expanded into a full-featured 
scientific calculator and unit converter, with a modern UI and smooth animations.

## Features

* Scientific Calculator

   -Basic arithmetic: +, −, ×, ÷

   -Advanced functions: sin, cos, tan, log, ln, exponentials, square root, factorial, parentheses support, etc.

* Unit Converter

   -Convert between multiple units: length, weight, temperature, volume, and more.

* Modern UI

   -Smooth fade-in animation on startup

   -Dark theme with customizable CSS styles

   -Intuitive layout for easy usage

* Origin

   -Originally a simple calculator project from a Java Programming course

   -Expanded into a scientific calculator with unit conversion features

 ## Technologies Used

* Java 8+

* JavaFX (GUI toolkit)

* FXML (for UI layout)

* CSS (for styling)

  ## Project Structure

  ScientificCalculator/
├─ src/
│  └─ calculator/
│     ├─ CalculatorApp.java
│     ├─ UI/
│     │  └─ calculator.fxml
│     └─ styles/
│        └─ styles.css
├─ .gitignore
└─ README.md

## Requirements

* JDK 8 or higher

* JavaFX SDK (17+ recommended if using JDK 11 or newer)

* IntelliJ IDEA or Eclipse (recommended)

## How to Run

1. Clone the repository
   git clone https://github.com/username/ScientificCalculator.git
cd ScientificCalculator
2. Open in IntelliJ IDEA or Eclipse

3. Add JavaFX SDK library

  * Download JavaFX SDK: https://openjfx.io

  * Link the lib folder in your IDE.

4. Set VM options (if using JDK 11+)
   --module-path "path_to_javafx_sdk\lib" --add-modules javafx.controls,javafx.fxml
5.Run CalculatorApp.java
