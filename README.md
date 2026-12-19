# Student Grade Analyzer

Student Grade Analyzer is a simple Java console application that calculates a student's total and average marks from the marks entered for a given number of subjects. It also assigns a letter grade based on the average.

## Features

- Accepts the number of subjects from the user.
- Reads the marks for each subject.
- Calculates the total marks.
- Calculates the average mark.
- Displays grades using the following scale:

  | Average marks | Grade |
  | --- | --- |
  | 90 or above | A |
  | 80 to 89.99 | B |
  | 70 to 79.99 | C |
  | 60 to 69.99 | D |
  | Below 60 | F |

## Requirements

- Java Development Kit (JDK) 8 or later
- A terminal or command prompt

No external libraries are required.

## Compile and Run

From the repository root, compile the Java source file:

```bash
javac StudentGradeAnalyzer.java
```

Run the compiled program:

```bash
java StudentGradeAnalyzer
```

## Example Interaction

Enter a positive number of subjects and integer marks.

```text
Enter number of subjects: 3
Enter marks for subject 1: 85
Enter marks for subject 2: 90
Enter marks for subject 3: 75
```

## Sample Output

```text

---- Student Grade Report ----
Total Marks     : 250
Average Marks   : 83.33333333333333
Grade           : B
```
