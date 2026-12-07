public class LabTestRunner {

    // Test that insertion sort preserves the order of students with equal grades
    private static void testInsertionSortPreservesEqualGradeOrder() {
        BasicSorts.Student[] students = {
            new BasicSorts.Student("Ana", 92),
            new BasicSorts.Student("Ben", 88),
            new BasicSorts.Student("Cara", 92),
            new BasicSorts.Student("Dan", 88)
        };

        BasicSorts.insertionSortByGrade(students);

        assert students[0].name.equals("Ben") && students[0].grade == 88
            : "Expected Ben (88) first";
        assert students[1].name.equals("Dan") && students[1].grade == 88
            : "Expected Dan (88) second to preserve tie order after Ben";
        assert students[2].name.equals("Ana") && students[2].grade == 92
            : "Expected Ana (92) third";
        assert students[3].name.equals("Cara") && students[3].grade == 92
            : "Expected Cara (92) fourth to preserve tie order after Ana";
    }

    // Test that sorting empty and single-element arrays does not throw exceptions and behaves correctly
    private static void testEmptyAndSingleIntArrays() {
        int[] empty = {};
        BasicSorts.bubbleSort(empty);
        assert empty.length == 0 : "Empty array should stay empty";
        assert BasicSorts.getComparisons() == 0 && BasicSorts.getWrites() == 0
            : "Empty bubbleSort should do 0 comparisons and 0 writes";

        int[] single = {42};
        BasicSorts.selectionSort(single);
        assert single.length == 1 && single[0] == 42 : "Single element should remain unchanged";
        assert BasicSorts.getComparisons() == 0 && BasicSorts.getWrites() == 0
            : "Single-element selectionSort should do 0 comparisons and 0 writes";

        int[] singleIns = {-7};
        BasicSorts.insertionSort(singleIns);
        assert singleIns.length == 1 && singleIns[0] == -7 : "Single element should remain unchanged";
        assert BasicSorts.getComparisons() == 0 && BasicSorts.getWrites() == 0
            : "Single-element insertionSort should do 0 comparisons and 0 writes";
    }

    // Test that sorting arrays with duplicates and reverse order works correctly
    private static void testSortedReverseAndDuplicatesIntArrays() {
        int[] sortedBubble = {1, 2, 3, 4, 5};
        BasicSorts.bubbleSort(sortedBubble);
        assert java.util.Arrays.equals(sortedBubble, new int[]{1, 2, 3, 4, 5})
            : "Bubble sort should keep sorted array ascending";
        assert BasicSorts.getComparisons() == 4 && BasicSorts.getWrites() == 0
            : "Expected 4 comparisons and 0 writes on sorted bubbleSort";

        int[] reverseThree = {3, 2, 1};
        BasicSorts.insertionSort(reverseThree);
        assert java.util.Arrays.equals(reverseThree, new int[]{1, 2, 3})
            : "Insertion sort should sort [3, 2, 1] ascending";
        assert BasicSorts.getComparisons() == 3 && BasicSorts.getWrites() == 5
            : "Expected 3 comparisons and 5 writes on [3, 2, 1] insertionSort";

        int[] mixedDupes = {0, -1, 3, -2, 2, 1, 2, 1};
        BasicSorts.selectionSort(mixedDupes);
        assert java.util.Arrays.equals(mixedDupes, new int[]{-2, -1, 0, 1, 1, 2, 2, 3})
            : "Selection sort should handle negative, zero, and duplicate values";
    }

    // Test that sorting students by name works correctly, including handling duplicates
    private static void testStudentSortByName() {
        BasicSorts.Student[] byName = {
            new BasicSorts.Student("Zoe", 85),
            new BasicSorts.Student("Alice", 95),
            new BasicSorts.Student("Alice", 80),
            new BasicSorts.Student("Bob", 90)
        };

        BasicSorts.insertionSortByName(byName);

        assert byName[0].name.equals("Alice") && byName[0].grade == 95
            : "Expected first Alice (95) first";
        assert byName[1].name.equals("Alice") && byName[1].grade == 80
            : "Expected second Alice (80) second";
        assert byName[2].name.equals("Bob") && byName[2].grade == 90
            : "Expected Bob (90) third";
        assert byName[3].name.equals("Zoe") && byName[3].grade == 85
            : "Expected Zoe (85) fourth";
    }

    // Test that passing null inputs to sorting methods throws IllegalArgumentException
    private static void testInvalidNullInputsThrow() {
        boolean threwNullArray = false;
        try {
            BasicSorts.bubbleSort(null);
        } catch (IllegalArgumentException expected) {
            threwNullArray = true;
        }
        assert threwNullArray : "Expected IllegalArgumentException for null int[]";

        boolean threwNullStudent = false;
        try {
            BasicSorts.insertionSortByGrade(new BasicSorts.Student[]{null});
        } catch (IllegalArgumentException expected) {
            threwNullStudent = true;
        }
        assert threwNullStudent : "Expected IllegalArgumentException for null Student element";
    }

    // Helper method to run a test case and update counts of passed/failed tests
    private static void runCase(String name, Runnable testCase, int[] counts) {
        try {
            testCase.run();
            counts[0]++;
        } catch (AssertionError e) {
            counts[1]++;
            System.err.println("Test failed [" + name + "]: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // counts[0] = passed, counts[1] = failed
        int[] counts = {0, 0};

        runCase("testInsertionSortPreservesEqualGradeOrder",
            LabTestRunner::testInsertionSortPreservesEqualGradeOrder, counts);
        runCase("testEmptyAndSingleIntArrays",
            LabTestRunner::testEmptyAndSingleIntArrays, counts);
        runCase("testSortedReverseAndDuplicatesIntArrays",
            LabTestRunner::testSortedReverseAndDuplicatesIntArrays, counts);
        runCase("testStudentSortByName",
            LabTestRunner::testStudentSortByName, counts);
        runCase("testInvalidNullInputsThrow",
            LabTestRunner::testInvalidNullInputsThrow, counts);

        System.out.println("\n=== Results ===");
        System.out.println("Passed: " + counts[0]);
        System.out.println("Failed: " + counts[1]);

        if (counts[1] > 0) {
            System.exit(1);
        }
    }
}