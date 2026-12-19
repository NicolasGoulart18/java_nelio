# Java Nelio

Practical Java exercises and study notes developed while following Nelio Alves's course. The repository covers programming logic, arrays, object-oriented programming, and static members.

## Repository structure

Each directory contains an independent exercise:

- `Triangulo`: calculation and comparison of triangle areas.
- `Estoque`: product stock operations, including additions, removals, and total value.
- `EX1Retangulo`: rectangle area, perimeter, and diagonal.
- `EX2Employee`: employee salary and raise calculations.
- `EX3Nota`: final grade calculation and student status.
- `EX4Static`: dollar-to-real conversion with IOF.
- `CalculatorStatic`: circumference and volume calculations using static members.
- `VetoresPart1`: reading heights into an array and calculating their average.
- `POO`: object-oriented programming study notes.

## Requirements

- JDK 17 or newer.
- Visual Studio Code.
- Extension Pack for Java (Microsoft).

Check that the JDK is configured in VS Code before running an exercise.

## Running an exercise in VS Code

1. Open the repository root folder in VS Code.
2. Open the `Program.java` file inside the exercise you want to run.
3. Wait for the Java extension to finish loading the project.
4. Click the **Run** action above the `main` method.
5. Enter the requested data in the VS Code terminal.

Each exercise has its own `Program` class. Run the file belonging to the exercise you want to study.

## Automatic compilation

GitHub Actions compiles all Java source files with JDK 17 on pushes and pull requests to `master` or `main`. This helps catch compilation errors without changing the independent structure of the exercises.

## Study notes

The `POO` directory contains Markdown notes with concepts, Java examples, practical use cases, and revision summaries. These notes are intended to complement the exercises and support review while progressing through the course.
