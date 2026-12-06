# Agent Evidence Log — Lab 4: Basic Sorting Algorithm (`DSA-WB-04`)

## 1. Plan (Before Build)

### Existing Files (empty templates):
- src/BasicSorts.java — 0 lines, all sorting methods + Student class to create
- src/test/LabTestRunner.java — 0 lines, test runner to create

### Expected Behavior
- Implement `bubbleSort` , `selectionSort`, and `insertionSort` on `int[]` in ascending order without library sort methods
- Sort `Student` (`String name`, `int grade`) in ascending order by `grade` and alphabetically by `name`, using insertion sort logic to preserve original input order on tied grades

### Student Class (from workbook):
class Student {
    String name;
    int grade;
}

### Pseudocode (To be Written In Code):

  - `bubbleSort`: outer passes, inner adjacent comparisons; swap if out of order (early exit if no swaps in a pass).
  - `selectionSort`: find min index in unsorted suffix; swap once per pass if needed.
  - `insertionSort`: shift elements right while `key` belongs earlier; insert `key`.
  - `Student` sorts: apply basic comparison-based sort logic comparing `grade` (ascending) or `name` (alphabetical), keeping relative order on equal `grade` values in insertion sort
  - Counters: `comparisons` increments on each element/key comparison; `writes` increments on each array element assignment/swap write.

### Counter Definitions
- Comparisons (comparisons): Increments by 1 each time two array/list elements (or keys) are compared (e.g., arr[j] > arr[j + 1], arr[j] < arr[minIndex], arr[j] > key).

- Writes / Swaps (writes or swaps): State clearly whether to count individual array writes (e.g., 3 writes per swap, 1 write per shift/insert) or logical swaps, and apply consistently across runs.

  
### Edge Cases and Their Expected Behavior:
- Empty Input(`[]`): Returns immediately without throwing IndexOutOfBoundsException; 0 comparisons and 0 writes/swaps.
- Single element (`[x]`): Remains unchanged; 0 comparisons and 0 writes/swaps.
- Already sorted: Order preserved; Bubble Sort (optimized) exits after 1 pass (n - 1 comparisons, 0 swaps); Insertion Sort performs n - 1 comparisons and 0 shifts.
- Reverse Sorted: Sorted ascending; triggers worst-case comparisons and writes/swaps for all three algorithms. 
- Duplicates: All equal values remain intact in sorted order without infinite loops. 
- Stable Ties (Student): Two Student objects with equal grade keep their original relative order after insertionSort.
- Null Input (If applicable): Throws IllegalArgumentException or handles per BasicSorts.java contract.

### Complexity Predictions

| Algorithm | Best Case Time | Avg Case Time | Worst Case Time | Auxiliary Space | 
| --- | --- | --- | --- | --- |
| Bubble Sort (optimized) | O(n) | O(n^2) | O(n^2) | O(1) |
| Selection Sort | O(n^2) | O(n^2) | O(n^2)| O(1) |
| Insertion Sort | O(n) | O(n^2) | O(n^2) | O(1) |

## Test-First Checkpoint
- Student assertion added/used before build: 

### Exact Failure Log
- LabTestRunner.java:27: error: package BasicSorts does not exist
        BasicSorts.Student[] students = {
                  ^
- LabTestRunner.java:28: error: package BasicSorts does not exist
            new BasicSorts.Student("Ana", 92),
                          ^
- LabTestRunner.java:29: error: package BasicSorts does not exist
            new BasicSorts.Student("Ben", 88),
                          ^
- LabTestRunner.java:30: error: package BasicSorts does not exist
            new BasicSorts.Student("Cara", 92),
                          ^
- LabTestRunner.java:31: error: package BasicSorts does not exist
            new BasicSorts.Student("Dan", 88)
                          ^
- LabTestRunner.java:34: error: cannot find symbol
        BasicSorts.insertionSortByGrade(students);
        ^
  symbol:   variable BasicSorts
  location: class LabTestRunner
6 errors

### Command

```
@echo off
cd /d "%~dp0"
if not exist "out" mkdir "out"
javac -d out src\*.java test\*.java
if errorlevel 1 exit /b 1
java -ea -cp out LabTestRunner
```