# Quick Start Guide

## Prerequisites
- Java 8 or higher installed
- Command prompt or terminal access

## Running the Application

### Option 1: Using Batch Files (Windows)
1. Double-click `compile.bat` to compile
2. Double-click `run.bat` to run the application

### Option 2: Using Command Line
```bash
# Compile
javac -d bin src\model\*.java src\exception\*.java src\service\*.java src\gui\*.java src\Main.java

# Run
java -cp bin Main
```

## Using the Application

### Step 1: Start Screen
- Enter your name in the text field
- Click "Start Test" to begin

### Step 2: Taking the Test
- Read each question carefully
- Select your answer using radio buttons
- Use "Next" to move to the next question
- Use "Previous" to go back and review
- Watch the timer and progress bar at the top

### Step 3: Submitting
- Click "Submit Test" when finished
- Confirm any unanswered questions
- Confirm final submission

### Step 4: View Results
- See your score and percentage
- Review detailed per-question feedback
- Results are automatically saved to `results.csv`
- Click "Retake Test" to try again or "Exit" to close

## Customizing Questions

Edit `questions.json` to add your own questions:

```json
{
  "type": "MCQ",
  "id": "Q11",
  "text": "Your question here?",
  "marks": 1,
  "options": ["Option 1", "Option 2", "Option 3", "Option 4"],
  "correct": 0
}
```

For True/False questions:
```json
{
  "type": "TF",
  "id": "Q12",
  "text": "Your true/false statement?",
  "marks": 1,
  "correct": true
}
```

## Troubleshooting

**Problem:** "Error Loading Questions"
- **Solution:** Ensure `questions.json` exists in the same directory as the application

**Problem:** Compilation errors
- **Solution:** Check that Java is installed: `java -version`

**Problem:** Results not saving
- **Solution:** Ensure you have write permissions in the application directory

## Sample Test Data

The included `questions.json` contains 10 Java programming questions:
- 7 Multiple Choice Questions
- 3 True/False Questions
- Total: 10 marks

## Features

✓ Multiple question types  
✓ Question navigation  
✓ Timer  
✓ Progress tracking  
✓ Answer persistence  
✓ Detailed results  
✓ Result export to CSV  
✓ Retake functionality  

Enjoy your exam!
