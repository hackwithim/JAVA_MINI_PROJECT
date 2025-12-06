# Online Examination System - Project Index

## 📚 Quick Navigation Guide

### 🚀 Getting Started (Start Here!)
1. **README.md** - Main project overview and setup instructions
2. **QUICK_START.md** - Step-by-step user guide
3. **compile.bat** - Compile the project
4. **run.bat** - Run the application

---

## 📖 Documentation Files

### Essential Reading
| File | Purpose | Read Time |
|------|---------|-----------|
| **README.md** | Project overview, features, setup | 5 min |
| **QUICK_START.md** | User guide for running the app | 3 min |
| **PROJECT_REPORT.md** | Detailed technical report (for grading) | 10 min |

### Reference Documentation
| File | Purpose | When to Read |
|------|---------|--------------|
| **FEATURES.md** | Complete feature list with details | When reviewing features |
| **TEST_SCENARIOS.md** | Testing guide with 15+ test cases | Before/during testing |
| **PROJECT_STRUCTURE.txt** | Visual project structure diagram | Understanding architecture |
| **APPLICATION_FLOW.txt** | Flow diagrams and state machines | Understanding logic flow |
| **SUBMISSION_CHECKLIST.md** | Pre-submission verification | Before submitting |
| **FINAL_SUMMARY.md** | Comprehensive project summary | Final review |

---

## 💻 Source Code

### Core Application
```
src/Main.java                    - Application entry point
```

### Model Layer (Data & Logic)
```
src/model/Question.java          - Abstract base class
src/model/MCQQuestion.java       - Multiple choice implementation
src/model/TrueFalseQuestion.java - True/false implementation
src/model/Exam.java              - Exam logic and scoring
```

### Service Layer (Business Logic)
```
src/service/QuestionLoader.java  - Load questions from JSON
src/service/ResultSaver.java     - Save results to CSV
```

### Exception Layer (Error Handling)
```
src/exception/QuestionLoadException.java  - File loading errors
src/exception/InvalidAnswerException.java - Validation errors
```

### GUI Layer (User Interface)
```
src/gui/MainWindow.java          - Main application frame
src/gui/StartPanel.java          - Welcome screen
src/gui/QuestionPanel.java       - Question display & navigation
src/gui/ResultPanel.java         - Results screen
```

---

## 🗂️ Data Files

| File | Type | Purpose |
|------|------|---------|
| **questions.json** | Input | Sample questions (10 Java questions) |
| **results.csv** | Output | Test results (auto-generated) |

---

## 🔧 Build & Run Scripts

| File | Platform | Purpose |
|------|----------|---------|
| **compile.bat** | Windows | Compile all Java files |
| **run.bat** | Windows | Run the application |
| **create-jar.bat** | Windows | Create executable JAR file |

---

## 📊 Project Organization

### By Purpose
```
Documentation (10 files)
├── User Guides (2)
│   ├── README.md
│   └── QUICK_START.md
├── Technical Docs (3)
│   ├── PROJECT_REPORT.md
│   ├── PROJECT_STRUCTURE.txt
│   └── APPLICATION_FLOW.txt
├── Reference (4)
│   ├── FEATURES.md
│   ├── TEST_SCENARIOS.md
│   ├── SUBMISSION_CHECKLIST.md
│   └── FINAL_SUMMARY.md
└── Navigation (1)
    └── INDEX.md (this file)

Source Code (13 files)
├── Main (1)
├── Model (4)
├── Service (2)
├── Exception (2)
└── GUI (4)

Data & Scripts (5 files)
├── Data (1)
├── Scripts (3)
└── Config (1)
```

---

## 🎯 Reading Path by Role

### For Students (First Time)
1. README.md - Understand the project
2. QUICK_START.md - Learn how to run it
3. Run compile.bat and run.bat
4. Try the application
5. Read PROJECT_REPORT.md for technical details

### For Instructors/Reviewers
1. FINAL_SUMMARY.md - Quick overview
2. PROJECT_REPORT.md - Technical assessment
3. Review source code in src/
4. Run the application
5. Check TEST_SCENARIOS.md for testing

### For Developers (Contributing)
1. PROJECT_STRUCTURE.txt - Architecture
2. APPLICATION_FLOW.txt - Logic flow
3. Source code with comments
4. FEATURES.md - Feature list
5. TEST_SCENARIOS.md - Testing approach

---

## 📝 File Descriptions

### Documentation

**README.md**
- Project overview
- Features list
- Setup instructions
- File formats
- Design decisions

**QUICK_START.md**
- Installation steps
- Running instructions
- Usage guide
- Troubleshooting
- Customization tips

**PROJECT_REPORT.md** (2 pages)
- Student information
- Design decisions
- OOP concepts explained
- Exception handling
- Class structure
- Testing performed
- Self-assessment

**FEATURES.md**
- Core features (required)
- Additional features (optional)
- Feature comparison table
- Future enhancements
- Technical highlights

**TEST_SCENARIOS.md**
- 15+ manual test cases
- Expected results
- Bug report template
- Performance testing
- Accessibility testing

**PROJECT_STRUCTURE.txt**
- Visual directory tree
- Class relationships
- Data flow diagrams
- Design patterns
- File formats

**APPLICATION_FLOW.txt**
- Application flow diagrams
- Screen transitions
- Data flow
- Polymorphism visualization
- Exception handling flow

**SUBMISSION_CHECKLIST.md**
- Deliverables checklist
- Requirements coverage
- Grading criteria
- Pre-submission verification
- Submission instructions

**FINAL_SUMMARY.md**
- Complete project overview
- Learning objectives
- Key features
- Design highlights
- Statistics

**INDEX.md** (this file)
- Navigation guide
- File organization
- Reading paths
- Quick reference

---

## 🔍 Finding Specific Information

### "How do I run this?"
→ QUICK_START.md

### "What features are included?"
→ FEATURES.md or README.md

### "How is the code structured?"
→ PROJECT_STRUCTURE.txt

### "How does the application flow?"
→ APPLICATION_FLOW.txt

### "What should I test?"
→ TEST_SCENARIOS.md

### "Is this ready to submit?"
→ SUBMISSION_CHECKLIST.md

### "What's the overall summary?"
→ FINAL_SUMMARY.md

### "Technical details for grading?"
→ PROJECT_REPORT.md

---

## 📦 What to Submit

### Minimum Required
```
✓ src/ folder (all Java files)
✓ questions.json
✓ README.md
✓ PROJECT_REPORT.md
✓ compile.bat
✓ run.bat
```

### Recommended Additional
```
✓ All documentation files
✓ .gitignore
✓ create-jar.bat
```

### Do NOT Submit
```
✗ bin/ folder (compiled files)
✗ results.csv (generated file)
✗ .class files
✗ IDE-specific files
```

---

## 🎓 Learning Resources

### Understanding OOP
- See: src/model/Question.java (inheritance)
- See: src/model/Exam.java (polymorphism)
- Read: PROJECT_REPORT.md Section 2.1

### Understanding Exception Handling
- See: src/exception/*.java (custom exceptions)
- See: src/service/QuestionLoader.java (usage)
- Read: PROJECT_REPORT.md Section 2.2

### Understanding GUI
- See: src/gui/*.java (Swing components)
- Read: PROJECT_REPORT.md Section 2.3
- Try: Run the application

### Understanding File I/O
- See: src/service/QuestionLoader.java (reading)
- See: src/service/ResultSaver.java (writing)
- Check: questions.json format

---

## 🔧 Customization Guide

### Add New Questions
→ Edit questions.json
→ See: QUICK_START.md "Customizing Questions"

### Change GUI Colors
→ Edit src/gui/*.java
→ Look for: Color, setBackground, setForeground

### Add New Question Type
→ Create new class extending Question
→ Update QuestionLoader
→ See: PROJECT_STRUCTURE.txt "Extensibility"

### Modify Scoring
→ Edit src/model/Exam.java
→ Method: calculateScore()

---

## 📊 Project Statistics

**Total Files:** 28+
- Java source: 13
- Documentation: 10
- Data: 1
- Scripts: 3
- Config: 1

**Lines of Code:** ~1,500
**Documentation Pages:** 15+
**Test Scenarios:** 15+
**Features:** 16

---

## ✅ Quick Checklist

Before running:
- [ ] Java 8+ installed
- [ ] questions.json exists
- [ ] Compiled using compile.bat

Before submitting:
- [ ] All files included
- [ ] Code compiles
- [ ] Application runs
- [ ] Documentation complete
- [ ] README has instructions

---

## 🆘 Troubleshooting

**Problem:** Can't compile
→ Check: Java version (java -version)
→ See: QUICK_START.md "Troubleshooting"

**Problem:** Can't find questions
→ Check: questions.json in same directory
→ See: Error message for file path

**Problem:** Results not saving
→ Check: Write permissions
→ See: Error dialog message

**Problem:** GUI not displaying correctly
→ Try: Different screen resolution
→ Check: Java Swing support

---

## 📞 Support

For questions about:
- **Setup:** See QUICK_START.md
- **Features:** See FEATURES.md
- **Code:** See PROJECT_STRUCTURE.txt
- **Testing:** See TEST_SCENARIOS.md
- **Submission:** See SUBMISSION_CHECKLIST.md

---

## 🎉 Project Status

✅ All requirements met  
✅ Code compiles successfully  
✅ Application runs correctly  
✅ Documentation complete  
✅ Ready for submission  

**Last Updated:** December 2024  
**Status:** COMPLETE ✓

---

## 📌 Quick Links

| Need | Go To |
|------|-------|
| Start using | QUICK_START.md |
| Understand design | PROJECT_REPORT.md |
| See all features | FEATURES.md |
| Test the app | TEST_SCENARIOS.md |
| Submit project | SUBMISSION_CHECKLIST.md |
| Get overview | FINAL_SUMMARY.md |

---

**Happy Coding! 🚀**
