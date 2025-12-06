# Test Scenarios

## Manual Testing Guide

### Test Case 1: Normal Flow
**Objective:** Complete a full test successfully

**Steps:**
1. Run the application
2. Enter name: "Test User"
3. Click "Start Test"
4. Answer all 10 questions
5. Click "Submit Test"
6. Confirm submission
7. View results

**Expected Result:**
- All screens display correctly
- Score is calculated accurately
- Results are saved to results.csv
- Can retake test

---

### Test Case 2: Empty Name Validation
**Objective:** Verify name validation

**Steps:**
1. Run the application
2. Leave name field empty
3. Click "Start Test"

**Expected Result:**
- Warning dialog appears: "Please enter your name to continue"
- Cannot proceed without entering name

---

### Test Case 3: Navigation
**Objective:** Test question navigation

**Steps:**
1. Start test with any name
2. On Question 1, verify "Previous" is disabled
3. Click "Next" to go to Question 2
4. Click "Previous" to return to Question 1
5. Navigate to Question 10
6. Verify "Next" is disabled

**Expected Result:**
- Navigation buttons work correctly
- Boundary conditions handled properly
- Question number updates correctly

---

### Test Case 4: Answer Persistence
**Objective:** Verify answers are saved during navigation

**Steps:**
1. Start test
2. Answer Question 1 (select option A)
3. Click "Next"
4. Answer Question 2 (select option B)
5. Click "Previous" to return to Question 1
6. Verify option A is still selected
7. Click "Next" to return to Question 2
8. Verify option B is still selected

**Expected Result:**
- Answers persist when navigating
- No data loss

---

### Test Case 5: Unanswered Questions Warning
**Objective:** Test submission with unanswered questions

**Steps:**
1. Start test
2. Answer only 5 out of 10 questions
3. Click "Submit Test"

**Expected Result:**
- Warning dialog: "You have 5 unanswered question(s)"
- Option to continue or cancel
- If continued, test submits successfully

---

### Test Case 6: Submission Confirmation
**Objective:** Verify submission requires confirmation

**Steps:**
1. Start test
2. Answer all questions
3. Click "Submit Test"
4. Click "No" on confirmation dialog

**Expected Result:**
- Test does not submit
- Can continue answering/reviewing
- Timer continues running

---

### Test Case 7: Score Calculation
**Objective:** Verify correct score calculation

**Steps:**
1. Start test
2. Answer questions with known correct answers:
   - Q1: Option B (Java) - Correct
   - Q2: Option B (extends) - Correct
   - Q3: False - Correct
   - Q4: Option D (package) - Correct
   - Q5: False - Correct
   - Q6: Option B (30Hello) - Correct
   - Q7: Option B (ArithmeticException) - Correct
   - Q8: True - Correct
   - Q9: Option C (ArrayList) - Correct
   - Q10: False - Correct
3. Submit test

**Expected Result:**
- Score: 10/10
- Percentage: 100%
- All questions marked correct

---

### Test Case 8: Timer Functionality
**Objective:** Verify timer works correctly

**Steps:**
1. Start test
2. Wait for 1 minute
3. Verify timer shows "01:00"
4. Submit test
5. Check results for time taken

**Expected Result:**
- Timer updates every second
- Time taken is recorded in results
- Approximately 60 seconds shown

---

### Test Case 9: Progress Bar
**Objective:** Test progress indicator

**Steps:**
1. Start test (10 questions)
2. On Question 1, verify progress shows 10%
3. Navigate to Question 5, verify 50%
4. Navigate to Question 10, verify 100%

**Expected Result:**
- Progress bar updates correctly
- Percentage matches current question

---

### Test Case 10: Result Details
**Objective:** Verify detailed results display

**Steps:**
1. Complete test with mixed correct/incorrect answers
2. View results screen

**Expected Result:**
- Shows candidate name
- Shows total questions, correct count, incorrect count
- Shows time taken
- Lists each question with:
  - Question text
  - User's answer
  - Correct/Incorrect status
- Results are scrollable

---

### Test Case 11: CSV File Creation
**Objective:** Verify results are saved to CSV

**Steps:**
1. Complete test
2. Check for results.csv file in application directory
3. Open results.csv

**Expected Result:**
- File exists
- Contains header row
- Contains result data with all fields
- Multiple test attempts append to file

---

### Test Case 12: Retake Functionality
**Objective:** Test retaking the exam

**Steps:**
1. Complete test
2. View results
3. Click "Retake Test"

**Expected Result:**
- Returns to start screen
- Name field is cleared
- Can start fresh test
- Previous answers not retained

---

### Test Case 13: Missing Questions File
**Objective:** Test error handling for missing file

**Steps:**
1. Rename or delete questions.json
2. Run application

**Expected Result:**
- Error dialog appears with clear message
- Application exits gracefully
- No crash

---

### Test Case 14: Malformed JSON
**Objective:** Test error handling for invalid JSON

**Steps:**
1. Edit questions.json to have invalid syntax
2. Run application

**Expected Result:**
- Error dialog with helpful message
- Application exits gracefully
- No crash

---

### Test Case 15: Window Resize
**Objective:** Test GUI responsiveness

**Steps:**
1. Start application
2. Resize window to smaller size
3. Resize to larger size
4. Navigate through all screens

**Expected Result:**
- GUI remains usable at different sizes
- Scroll bars appear when needed
- No overlapping elements

---

## Automated Testing (Future Enhancement)

### Unit Tests to Implement

```java
// QuestionTest.java
@Test
public void testMCQCorrectAnswer() {
    MCQQuestion q = new MCQQuestion("Q1", "Test?", 1, 
        Arrays.asList("A", "B", "C"), 1);
    assertTrue(q.isCorrect("1"));
    assertFalse(q.isCorrect("0"));
}

@Test
public void testTrueFalseCorrectAnswer() {
    TrueFalseQuestion q = new TrueFalseQuestion("Q2", "Test?", 1, true);
    assertTrue(q.isCorrect("true"));
    assertFalse(q.isCorrect("false"));
}

// ExamTest.java
@Test
public void testScoreCalculation() {
    List<Question> questions = createTestQuestions();
    Exam exam = new Exam(questions, "Test User");
    exam.recordAnswer("Q1", "1");
    exam.recordAnswer("Q2", "true");
    assertEquals(2, exam.calculateScore());
}

@Test
public void testPercentageCalculation() {
    // Test percentage calculation
}
```

---

## Test Results Template

| Test Case | Status | Notes |
|-----------|--------|-------|
| TC1: Normal Flow | ☐ Pass ☐ Fail | |
| TC2: Empty Name | ☐ Pass ☐ Fail | |
| TC3: Navigation | ☐ Pass ☐ Fail | |
| TC4: Answer Persistence | ☐ Pass ☐ Fail | |
| TC5: Unanswered Warning | ☐ Pass ☐ Fail | |
| TC6: Submission Confirm | ☐ Pass ☐ Fail | |
| TC7: Score Calculation | ☐ Pass ☐ Fail | |
| TC8: Timer | ☐ Pass ☐ Fail | |
| TC9: Progress Bar | ☐ Pass ☐ Fail | |
| TC10: Result Details | ☐ Pass ☐ Fail | |
| TC11: CSV Creation | ☐ Pass ☐ Fail | |
| TC12: Retake | ☐ Pass ☐ Fail | |
| TC13: Missing File | ☐ Pass ☐ Fail | |
| TC14: Malformed JSON | ☐ Pass ☐ Fail | |
| TC15: Window Resize | ☐ Pass ☐ Fail | |

---

## Bug Report Template

**Bug ID:**  
**Test Case:**  
**Severity:** Critical / High / Medium / Low  
**Description:**  
**Steps to Reproduce:**  
**Expected Result:**  
**Actual Result:**  
**Screenshots:**  
**Environment:** Java version, OS  

---

## Performance Testing

1. **Load Test:** Test with 100+ questions
2. **Stress Test:** Rapid navigation between questions
3. **Memory Test:** Monitor memory usage during long test
4. **File Size Test:** Test with large questions.json file

---

## Accessibility Testing

1. Keyboard navigation (Tab, Enter, Space)
2. Screen reader compatibility
3. Color contrast for readability
4. Font size and clarity

---

## Cross-Platform Testing

Test on:
- Windows 10/11
- macOS
- Linux (Ubuntu)

Verify:
- File paths work correctly
- GUI renders properly
- Batch files work (Windows) or provide shell scripts (Unix)
