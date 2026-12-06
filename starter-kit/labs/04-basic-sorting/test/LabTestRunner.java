
public class LabTestRunner {

    public static void main(String[] args) {
        int passed = 0;
        int failed = 0;

        try {
            testInsertionSortPreservesEqualGradeOrder();
            passed++;
        } catch (AssertionError e) {
            failed++;
            System.err.println("Test failed: " + e.getMessage());
        }
        
        System.out.println("\n=== Results ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0) {
            System.exit(1);
        }
    }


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
}
