# Agent Evidence Log — Lab 4: Basic Sorting Algorithm (`DSA-WB-04`)

## 1. Plan (Reconciled Before Build)

### Exact Signatures & Counter Exposure (`BasicSorts.java`)
- **Data type:** `public static class Student { public final String name; public final int grade; }`
- **Metrics tracking:** Maintain static counters `private static long comparisons = 0;` and `private static long writes = 0;` exposed via `public static long getComparisons()` and `public static long getWrites()`.
  - **Reset rule:** Both counters reset to `0` at the start of every sort method call (never accumulated across calls).
- **Required methods (all in-place, `void` return, no `Arrays.sort` / `Collections.sort`):**
  1. `public static void bubbleSort(int[] arr)`
  2. `public static void selectionSort(int[] arr)`
  3. `public static void insertionSort(int[] arr)`
  4. `public static void insertionSortByGrade(Student[] students)`
  5. `public static void insertionSortByName(Student[] students)`

### Counter Definitions (Unambiguous Units)
- `comparisons`: Increments by `1` each time two elements/keys are compared for ordering (`arr[j] > arr[j + 1]`, `arr[j] < arr[minIndex]`, `arr[j] > key`, `students[j].grade > key.grade`, `students[j].name.compareTo(key.name) > 0`).
  - Loop-bound checks (`j >= 0`, `j < limit`) are not counted; if `j >= 0` is false and short-circuits `&&`, `0` comparisons are added for that check.

- `writes` (array slot assignments): Increments by `1` each time a value/reference is written into an array index (`arr[k] = ...` or `students[k] = ...`). Temporary variable assignments (`int temp = ...`, `Student key = ...`) are not counted.
  - A standard 3-line swap (`temp = a[x]; a[x] = a[y]; a[y] = temp;`) = `2` writes.
  - In `selectionSort`, skip the swap when `minIndex == i` (`0` writes when already in place).
  - In `insertionSort` / `Student` insertion sorts, each shift (`a[j + 1] = a[j]`) = `1` write, and final placement (`a[j + 1] = key`) = **`1` write** (skipped if `j + 1 == i`, i.e., `0` shifts occurred, so already-sorted input yields `0` writes).

### Loop Bounds, Invariants & Student Sorting Rules
- `bubbleSort(int[] arr)` (optimized early-exit):
  - Bounds: Outer pass `p` from `0` to `n - 2`; reset `swapped = false` per pass; inner `j` from `0` to `n - 2 - p`; if `arr[j] > arr[j + 1]`, swap (`2` writes) and set `swapped = true`; break outer loop if `!swapped`.
  - Invariant: After pass `p`, suffix `n - 1 - p .. n - 1` holds the `p + 1` largest elements in final sorted order.
- `selectionSort(int[] arr)`:
  - Bounds: Outer `i` from `0` to `n - 2`; `minIndex = i`; inner `j` from `i + 1` to `n - 1`; if `arr[j] < arr[minIndex]`, set `minIndex = j`; after inner loop, if `minIndex != i`, swap `arr[i]` and `arr[minIndex]` (`2` writes).
  - Invariant: Before iteration `i`, prefix `0 .. i - 1` is sorted and holds the `i` globally smallest elements. (Unstable.)
- `insertionSort(int[] arr)`:
  - Bounds: Outer `i` from `1` to `n - 1`; `key = arr[i]`, `j = i - 1`; while `j >= 0` and `arr[j] > key`, shift `arr[j + 1] = arr[j]` (`1` write) and decrement `j`; if `j + 1 != i`, set `arr[j + 1] = key` (`1` write).
  - Invariant: Before iteration `i`, prefix `0 .. i - 1` is sorted and preserves original relative order of equal keys because comparison is strict (`>`).
- `insertionSortByGrade(Student[] students)`:
  - Sorts ascending by `grade` using insertion sort with strict `students[j].grade > key.grade` so equal grades preserve original input order (stable). Updates `comparisons` and `writes` under the same rules.
- `insertionSortByName(Student[] students)`:
  - Separate operation sorting ascending by `name` using lexicographic Unicode order (`students[j].name.compareTo(key.name) > 0`), preserving original relative order on equal names (stable). Updates `comparisons` and `writes` under the same rules.
  
### Edge Cases and Their Expected Behavior:
- Null handling:
  - If `arr == null` or `students == null`, throw `IllegalArgumentException` immediately (counters remain `0`).
  - In `Student` sorts, if any element `students[k] == null` or `students[k].name == null` (in `insertionSortByName`), throw `IllegalArgumentException` before mutating the array.
- Boundary & edge cases:
  - Empty (`n = 0`) & single element (`n = 1`): No-op; `0` comparisons, `0` writes.
  - Two elements (`[2, 1]` vs `[1, 2]`): Verifies loop bounds without out-of-bounds reads.
  - Already sorted (`[1, 2, 3, 4, 5]`):
    - `bubbleSort`: `4` comparisons, `0` writes.
    - `selectionSort`: `10` comparisons, `0` writes.
    - `insertionSort`: `4` comparisons, `0` writes.
  - Reverse sorted (`[3, 2, 1]`):
    - `bubbleSort`: `3` comparisons, `6` writes (`3` swaps).
    - `selectionSort`: `3` comparisons, `2` writes (`1` swap).
    - `insertionSort`: `3` comparisons, `5` writes (`3` shifts + `2` placements).
  - Duplicates & negative/zero values (`[0, -1, 3, -2]`, `[2, 1, 2, 1]`, `[5, 5, 5]`): Confirms signed comparisons and `0` writes on all-equal arrays.
  - Tied grades (`Student`): `[("Ana", 92), ("Ben", 88), ("Cara", 92), ("Dan", 88)]` -> `[Ben(88), Dan(88), Ana(92), Cara(92)]`.

### Complexity Predictions

| Algorithm | Best Case Time | Avg Case Time | Worst Case Time | Auxiliary Space | 
| --- | --- | --- | --- | --- |
| Bubble Sort (Early-exit) | O(n) | O(n^2) | O(n^2) | O(1) |
| Selection Sort | O(n^2) | O(n^2) | O(n^2)| O(1) |
| Insertion Sort | O(n) | O(n^2) | O(n^2) | O(1) |
| insertionSortByGrade / ByName | O(n) | O(n^2) | O(n^2) | O(1) |

## 2. Test-First Checkpoint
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

## 3. Build Checkpoint
### Build Diff Review (`src/BasicSorts.java`)
- Scope check: Only `starter-kit/labs/04-basic-sorting/src/BasicSorts.java` was modified; no library sort methods (`Arrays.sort` / `Collections.sort`) were used, and all algorithms run in-place with `O(1)` auxiliary space.
- Signature alignment: Starter stub `sortByName` was renamed to `insertionSortByName` to match the recorded Plan and test runner contract.
- Counter & invariant verification:
  - `bubbleSort`: Early-exit flag stops when a pass performs `0` swaps; counts `1` comparison per adjacent pair and `2` writes per swap (`4` comparisons, `0` writes on `[1, 2, 3, 4, 5]`; `3` comparisons, `6` writes on `[3, 2, 1]`).
  - `selectionSort`: Skips self-swap when `minIndex == i` (`10` comparisons, `0` writes on `[1, 2, 3, 4, 5]`; `3` comparisons, `2` writes on `[3, 2, 1]`).
  - `insertionSort` & `Student` insertion sorts: Strict `>` comparisons preserve relative order on ties (`[Ben(88), Dan(88), Ana(92), Cara(92)]`); shifts increment `writes` by `1`, and final placement increments `writes` by `1` only when `j + 1 != i` (`4` comparisons, `0` writes on `[1, 2, 3, 4, 5]`; `3` comparisons, `5` writes on `[3, 2, 1]`).
  - Validation: `null` arrays and `null` `Student` entries/names throw `IllegalArgumentException` before mutating state or incrementing counters.

### Verification:
- Batch file run: 
```
@echo off
cd /d "%~dp0"
if not exist "out" mkdir "out"
javac -d out src\*.java test\*.java
if errorlevel 1 exit /b 1
java -ea -cp out LabTestRunner
```
=== Results ===
Passed: 5
Failed: 0

## 4. Audit Checkpoint

### Recommendations & Decisions
| Source | Finding / Recommendation | Decision | Student Reason |
| :--- | :--- | :--- | :--- |

| `@test-reviewer` | Add exact counter assertions for sorted, reverse-sorted, tie fixtures, and non-zero-to-no-op counter resets | Accepted | Proves `comparisons` and `writes` counters and per-call resets work rather than only checking final sorted order. |
| `@test-reviewer` | Verify `0/0` counters and non-mutation on null/invalid inputs (including `{validStudent, null}`) | Accepted | Directly verifies that validation happens before mutation and leaves counters untouched on invalid input. |
| `@test-reviewer` | Split bundled test checks and catch runtime exceptions in `runCase` | Accepted | Prevents an early failure or unexpected exception from hiding later test results. |
| `@complexity-auditor` | Account for `String.compareTo` cost ($O(L)$ per comparison) in `insertionSortByName` and document formulas/assumptions | Accepted | Makes complexity claims precise and distinguishes comparison counts from character-length cost. |
| `@test-reviewer` | Remove minor/redundant assertions or add extra multi-tie permutations beyond core matrix | Rejected (selective) | Focused tests covering the required acceptance matrix and exact counter rules are sufficient without bloating test code. |

### Evaluated Agent Limitation / Error
- **Limitation:** Both `@test-reviewer` and `@complexity-auditor` skipped running the test suite because `run-tests.bat` rewrites tracked `out/*.class` files, so their reviews relied on static inspection rather than live test execution—and neither pointed out that keeping `out/` tracked in git needs to be cleaned up before final submission.