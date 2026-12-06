public class BasicSorts {

    public static class Student {
        public final String name;
        public final int grade;

        public Student(String name, int grade) {
            this.name = name;
            this.grade = grade;
        }
    }

    private static long comparisons = 0;
    private static long writes = 0;

    public static long getComparisons() {
        return comparisons;
    }

    public static long getWrites() {
        return writes;
    }

    public static void bubbleSort(int[] arr) {
        resetCounters();
        if (arr == null) {
            throw new IllegalArgumentException("arr must not be null");
        }

        int n = arr.length;
        for (int p = 0; p < n - 1; p++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - p; j++) {
                comparisons++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    writes++;
                    arr[j + 1] = temp;
                    writes++;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static void selectionSort(int[] arr) {
        resetCounters();
        if (arr == null) {
            throw new IllegalArgumentException("arr must not be null");
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                writes++;
                arr[minIndex] = temp;
                writes++;
            }
        }
    }

    public static void insertionSort(int[] arr) {
        resetCounters();
        if (arr == null) {
            throw new IllegalArgumentException("arr must not be null");
        }

        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0) {
                comparisons++;
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    writes++;
                    j--;
                } else {
                    break;
                }
            }
            if (j + 1 != i) {
                arr[j + 1] = key;
                writes++;
            }
        }
    }

    public static void insertionSortByGrade(Student[] students) {
        resetCounters();
        if (students == null) {
            throw new IllegalArgumentException("students must not be null");
        }
        for (int k = 0; k < students.length; k++) {
            if (students[k] == null) {
                throw new IllegalArgumentException("students must not contain null elements");
            }
        }

        int n = students.length;
        for (int i = 1; i < n; i++) {
            Student key = students[i];
            int j = i - 1;
            while (j >= 0) {
                comparisons++;
                if (students[j].grade > key.grade) {
                    students[j + 1] = students[j];
                    writes++;
                    j--;
                } else {
                    break;
                }
            }
            if (j + 1 != i) {
                students[j + 1] = key;
                writes++;
            }
        }
    }

    public static void insertionSortByName(Student[] students) {
        resetCounters();
        if (students == null) {
            throw new IllegalArgumentException("students must not be null");
        }
        for (int k = 0; k < students.length; k++) {
            if (students[k] == null || students[k].name == null) {
                throw new IllegalArgumentException("students must not contain null elements or null names");
            }
        }

        int n = students.length;
        for (int i = 1; i < n; i++) {
            Student key = students[i];
            int j = i - 1;
            while (j >= 0) {
                comparisons++;
                if (students[j].name.compareTo(key.name) > 0) {
                    students[j + 1] = students[j];
                    writes++;
                    j--;
                } else {
                    break;
                }
            }
            if (j + 1 != i) {
                students[j + 1] = key;
                writes++;
            }
        }
    }

    private static void resetCounters() {
        comparisons = 0;
        writes = 0;
    }
}
