public class BasicSorts {

    public static class Student {
        public final String name;
        public final int grade;

        public Student(String name, int grade) {
            this.name = name;
            this.grade = grade;
        }
    }

    public static void bubbleSort(int[] arr) {
        // TODO: Validate input, sort arr ascending in-place without library sort methods,
        // and update comparison and array-write counters per plan.
        throw new UnsupportedOperationException("TODO: implement bubbleSort");
    }

    public static void selectionSort(int[] arr) {
        // TODO: Validate input, sort arr ascending in-place without library sort methods,
        // and update comparison and array-write counters per plan.
        throw new UnsupportedOperationException("TODO: implement selectionSort");
    }

    public static void insertionSort(int[] arr) {
        // TODO: Validate input, sort arr ascending in-place without library sort methods,
        // and update comparison and array-write counters per plan.
        throw new UnsupportedOperationException("TODO: implement insertionSort");
    }

    public static void insertionSortByGrade(Student[] students) {
        // TODO: Validate input and sort students ascending by grade using insertion sort,
        // preserving original relative order on equal grades.
        throw new UnsupportedOperationException("TODO: implement insertionSortByGrade");
    }

    public static void sortByName(Student[] students) {
        // TODO: Validate input and sort students by name according to your planned rule.
        throw new UnsupportedOperationException("TODO: implement sortByName");
    }
}