# Online Examination System

A Java-based desktop application for conducting online tests with a graphical user interface.

## Features

- Multiple question types (MCQ and True/False)
- Object-oriented design with inheritance and polymorphism
- Exception handling for invalid inputs
- Swing-based GUI with navigation
- Question loading from JSON file
- Result persistence to CSV
- Timer functionality
- Progress tracking

## Requirements

- Java 8 or higher
- No external dependencies required (uses built-in libraries)

## Project Structure

```
src/
├── model/
│   ├── Question.java (abstract base class)
│   ├── MCQQuestion.java
│   ├── TrueFalseQuestion.java
│   └── Exam.java
├── service/
│   ├── QuestionLoader.java
│   └── ResultSaver.java
├── exception/
│   ├── QuestionLoadException.java
│   └── InvalidAnswerException.java
├── gui/
│   ├── MainWindow.java
│   ├── StartPanel.java
│   ├── QuestionPanel.java
│   └── ResultPanel.java
└── Main.java
```

## How to Compile and Run

### Using Command Line

```bash
# Compile
javac -d bin src/**/*.java src/*.java

# Run
java -cp bin Main
```

### Using IDE (Eclipse/IntelliJ)

1. Import the project
2. Run `Main.java`

## Sample Usage

1. Enter your name on the start screen
2. Click "Start Test" to begin
3. Answer questions using radio buttons
4. Navigate using "Previous" and "Next" buttons
5. Click "Submit Test" when finished
6. View your results and detailed feedback

## Files

- `questions.json` - Contains test questions (sample included)
- `results.csv` - Stores test results (auto-generated)

## Design Decisions

- **Inheritance**: `Question` abstract class with `MCQQuestion` and `TrueFalseQuestion` subclasses
- **Polymorphism**: `isCorrect()` method overridden in each question type
- **Exception Handling**: Custom exceptions for file operations and validation
- **GUI**: Swing CardLayout for smooth panel transitions
- **Persistence**: JSON for questions, CSV for results
