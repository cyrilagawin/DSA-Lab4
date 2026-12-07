# Lab 4 Reflection & Submission Checklist — Basic Sorting (`DSA-WB-04`)

## Technical Reflection

### 1. Which invariant or edge case caused the most difficult failure? Cite the failing test.
- Failing test / scenario:`testInvalidNullInputsThrow()`
- The trickiest correctness traps were preserving relative order on tied keys in `insertionSortByGrade` / `insertionSortByName` and ensuring null/invalid inputs throw `IllegalArgumentException` before mutating elements or altering counters. Using `>=` instead of strict `>` during shifts would shift equal elements past each other and break stability, while validating after partial shifts or failing to reset/guard counters on invalid inputs would leave stale or mutated state.

### 2. How did measured operations compare with your complexity prediction?
- Across sorted, reverse-sorted, and duplicate/tie test cases, measured `comparisons` and array-slot `writes` matched the predicted quadratic and linear regimes (`O(1)` auxiliary space). Optimized `bubbleSort` and `insertionSort` dropped to linear comparisons (`n - 1`) and `0` writes on already-sorted arrays, whereas `selectionSort` still performed quadratic comparisons (`n(n - 1)/2`) even when writes stayed low (`0` on sorted `[1..5]`, `2` on reverse `[3, 2, 1]`).

- While `comparisons` and `writes` accurately track algorithmic steps, `insertionSortByName` invokes `String.compareTo`, whose character-level cost scales with string length rather than being a flat single-step operation, and small-`n` exact counts depend on rules such as skipping self-swaps (`minIndex == i`) and skipping no-shift key rewrites (`j + 1 == i`).

### 3. Which agent recommendation did you verify independently, and what evidence determined your decision?
-  `Adding exact counter assertions, counter-reset checks, and {validStudent, null} non-mutation checks / accounting for String.compareTo cost in insertionSortByName]`

- I checked the code in `src/BasicSorts.java` against our `AGENT_LOG.md` definitions and `test/LabTestRunner.java` behavior. I accepted recommendations that directly tested counter resets, pre-mutation validation, and `String.compareTo` cost assumptions, and rejected or scoped down suggestions that added redundant assertions or skipped live execution due to tracked `out/*.class` artifacts—logging that agent limitation in `AGENT_LOG.md`.

### 4. What implementation choice would you change for a much larger dataset?
- For much larger datasets, I would replace O(n^2) basic sorts (`bubbleSort`, `selectionSort`, `insertionSort`) with an O(n \ log n) algorithm such as Merge Sort (when stability is required) or Quick Sort approaches, and avoid static mutable counters in favor of instance/result objects if concurrent or multi-run profiling is needed.

### 5. Identify one limitation that remains in your submitted solution.
- The comparison and write counters use `private static` fields on `BasicSorts`, so they are not thread-safe for concurrent execution and only measure array-level ordering comparisons and slot writes rather than wall-clock runtime or character-by-character `String.compareTo` work.

---

## Submission Checklist
- [✓] `src/` contains the completed implementation (`BasicSorts.java`) with no `TODO` exceptions remaining.
- [✓] `test/` contains meaningful normal, boundary, and invalid-operation tests (`LabTestRunner.java`)
- [✓] All tests compile and pass with assertions enabled (`-ea`)
- [✓] `AGENT_LOG.md` records the student plan before Build edits, session steps, and audit results
- [✓] Accepted and rejected agent suggestions include student reasons, plus at least one evaluated agent limitation or error[cite: 20, 21].
- [✓] Complexity predictions are compared with measured evidence across required cases/sizes
- [✓] No generated files, `out/` directory, credentials, personal data, or public session links are included in the submission[cite: 20, 21].
- [✓] I can explain and modify every submitted line during the live check[cite: 18, 21].