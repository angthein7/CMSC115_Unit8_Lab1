# Lab Reflection: Git Version Control + Debugging (BuggyProgram)

## Student Name

Ang Thein

## GitHub Repository URL

https://github.com/angthein7/CMSC115_Unit8_Lab1

---

# Commit 1: Initial Commit

## What did you include in this commit?

- I included the BuggyProgram.java file, the three JUnit test classes, and the README.md file.

## What was the purpose of this commit?

- The purpose was to save the original starter project so I had a starting point to track my debugging changes.

---

# Commit 2: Task 1 (getGrade)

## Which tests in Task1Test were failing before your fix?

- Both initial JUnit tests failed. Later, the zyBooks grading tests also identified an issue with the boundary values.

## What was the issue in the code?

- The performance labels "Exceeds" and "Meets" were reversed. The comparison operators also excluded the exact boundary scores of 90 and 80.

## What change did you make to fix it?

- I corrected the performance labels and changed the comparison operators from greater than (>) to greater than or equal to (>=). Scores of 90 or higher now return "Exceeds," scores from 80 to 89 return "Meets," and scores below 80 return "Does Not Meet."

## How did the tests help guide your fix?

- The JUnit tests helped me identify the incorrect performance labels. The zyBooks grading tests helped me discover the remaining boundary issue. I updated my code and JUnit tests and verified the corrected behavior.

---

# Commit 3: Task 2 (sumEvenNumbers)

## Which tests in Task2Test were failing before your fix?

- The tests for arrays containing even numbers, arrays without even numbers, empty arrays, and negative even numbers helped check the method's behavior.

## What was the issue in the code?

- The sum started at 1 instead of 0, and the loop condition allowed the index to go beyond the last array element.

## What change did you make to fix it?

- I changed the starting sum to 0 and changed the loop condition from i <= values.length to i < values.length.

## How did the tests help guide your fix?

- The tests helped identify the incorrect starting value and verified that the method handled different arrays without going outside the array boundaries.

---

# Commit 4: Task 3 (sumRange)

## Which tests in Task3Test were failing before your fix?

- My initial custom JUnit tests passed. However, the zyBooks grading test called testSumRangeReverseOrder failed because the method returned 0 instead of 15 when the starting number was greater than the ending number.

## What was the issue in the code?

- The original loop assumed that the starting number was always less than or equal to the ending number. When the numbers were entered in reverse order, the loop did not execute.



## What change did you make to fix it?

- I added an if statement to check whether the starting number was greater than the ending number. If so, I used a temporary variable to swap the two values before executing the loop.

## How did the tests help guide your fix?

- The tests helped me verify positive ranges, negative ranges, single-number ranges, ranges containing zero, and reversed ranges. I learned that testing boundary conditions is important and that working code should not be changed unnecessarily.

---

# Overall Reflection

## Which task was the easiest to fix? Why?

- Task 1 was the easiest because the problem was caused by two return labels being reversed. Once I identified the issue, the correction was straightforward.

## Which task was the most difficult? Why?

- Task 2 was the most difficult because it involved understanding array indexes, loop conditions, and how an incorrect index can cause an error.

## How did Git help you track your progress through the debugging process?

- Git helped me save changes and keep a history of the work completed on each task. It also made it easier to review previous versions of my code.

## Why is it important to make small, frequent commits when debugging code?

- Small commits make it easier to identify which changes fixed a problem. They also make it easier to undo a change if something goes wrong.

## What did you learn about using JUnit tests to guide debugging?

- - I learned that JUnit tests help identify logical errors and verify that corrections work as expected. I also learned that passing my own tests does not necessarily mean the program is completely correct. The zyBooks grading tests revealed additional issues involving grade boundaries and reversed ranges. This experience taught me the importance of testing boundary values, considering different input conditions, and verifying expected behavior before completing a programming task.

---

# Commit 5: Final Reflection

## What did you complete or update before making this final commit?

- I completed the debugging tasks, ran the JUnit tests, and updated the README with my explanations and reflections.

## Why is it useful to document your work after completing a programming task?

- Documentation explains what was changed and why. It also helps other developers understand the project and makes it easier to maintain or troubleshoot the code later.
