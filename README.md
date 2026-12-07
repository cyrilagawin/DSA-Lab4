# Lab 4: Basic Sorting (`DSA-WB-04`)

In-place Java 17+ implementations of foundational sorting algorithms with explicit comparison and array-write instrumentation, zero external sorting libraries, and $O(1)$ auxiliary space.

## Project Structure

starter-kit/labs/04-basic-sorting/
├── src/
│   └── BasicSorts.java       # Core sorting algorithms, Student model, and instrumentation counters
├── test/
│   └── LabTestRunner.java    # Assertion-based (-ea) test suite and acceptance matrix checks
├── AGENT_LOG.md              # Plan, test-first failure evidence, build diffs, and subagent audits
├── REFLECTION.md             # Post-lab technical reflection and submission checklist
└── run-tests.bat             # Windows compile and -ea test runner script

## Implemented Methods (BasicSorts.java)
All methods operate in-place (void return) with `O(1)` auxiliary space and validate inputs before mutating state:
- `bubbleSort(int[] arr)` — Early-exit optimization using a swapped flag; terminates immediately after a pass with zero swaps.
- `selectionSort(int[] arr)` — Scans for the minimum element per pass and skips self-swaps when minIndex == i.
- `insertionSort(int[] arr)` — Shifts elements while arr[j] > key and skips self-placement when j + 1 == i.
- `insertionSortByGrade(Student[] students)` — Sorts Student objects ascending by grade using strict > comparisons to preserve original input order on ties (stable).
- `insertionSortByName(Student[] students)` — Sorts Student objects ascending by name using lexicographic String.compareTo(...) > 0, preserving original order on equal names (stable).

## Input Validation Contract
Passing a null array, a null Student element, or a null Student.name (in insertionSortByName) throws IllegalArgumentException prior to any array mutation, leaving counters at 0.

## Instrumentation & Complexity
- Counters reset to 0 at the beginning of every sort call and are exposed via BasicSorts.getComparisons() and BasicSorts.getWrites():

- `comparisons`: Incremented once per element/key ordering comparison (excludes loop-bound checks such as j >= 0).

- `writes`: Incremented once per array slot assignment (arr[k] = ... or students[k] = ...). Local variables (temp, key) are excluded, so a swap counts as 2 writes.

| Algorithm | Best Case Time | Avg Case Time | Worst Case Time | Auxiliary Space | 
| --- | --- | --- | --- | --- |
| Bubble Sort (Early-exit) | O(n) | O(n^2) | O(n^2) | O(1) |
| Selection Sort | O(n^2) | O(n^2) | O(n^2)| O(1) |
| Insertion Sort | O(n) | O(n^2) | O(n^2) | O(1) |
| insertionSortByGrade / ByName | O(n) | O(n^2) | O(n^2) | O(1) |

(Note: $L$ represents string length for String.compareTo character comparisons.)

## Compiling & Running Tests
Run from starter-kit/labs/04-basic-sorting/ with assertions enabled (-ea):
```
.\run-tests.bat
```

(Or manually: javac -d out src/*.java test/*.java followed by java -ea -cp out LabTestRunner)


## Test Result
```
Passed: 5
Failed: 0
```

## Submission Checklist
- [✓] `src/` contains the completed implementation (`BasicSorts.java`) with no `TODO` exceptions remaining.
- [✓] `test/` contains meaningful normal, boundary, and invalid-operation tests (`LabTestRunner.java`)
- [✓] All tests compile and pass with assertions enabled (`-ea`)
- [✓] `AGENT_LOG.md` records the student plan before Build edits, session steps, and audit results
- [✓] Accepted and rejected agent suggestions include student reasons, plus at least one evaluated agent limitation or error
- [✓] Complexity predictions are compared with measured evidence across required cases/sizes
- [✓] No generated files, `out/` directory, credentials, personal data, or public session links are included in the submission
- [✓] I can explain and modify every submitted line during the live check