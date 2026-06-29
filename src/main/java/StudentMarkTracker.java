public final class StudentMarkTracker {

    private static final int PASS_THRESHOLD = 50;
    private static final int GOOD_THRESHOLD = 70;
    private static final int EXCELLENT_THRESHOLD = 85;

    private static final int[][] STUDENT_MARKS = {
            {83, 71, 66, 91},
            {30, 24, 85, 73},
            {90, 88, 59, 87},
            {51, 50, 68, 69}
    };

    public static void main(String[] args) {
        printReport(STUDENT_MARKS);
    }

    private static void printReport(int[][] studentMarks) {
        System.out.println("=== Student Mark Tracker ===");

        for (int studentIndex = 0; studentIndex < studentMarks.length; studentIndex++) {
            int[] marks = studentMarks[studentIndex];
            double average = computeAverage(marks);
            String classification = classify(average);

            System.out.printf(
                    "Student %d -> average: %.2f, result: %s%n",
                    studentIndex + 1, average, classification);
        }
    }

    private static double computeAverage(int[] marks) {
        if (marks.length == 0) {
            return 0.0;
        }
        return (double) sum(marks) / marks.length;
    }

    private static int sum(int[] marks) {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    private static String classify(double average) {
        int band = (int) average;

        return switch (band / 10) {
            case 10, 9, 8 -> average >= EXCELLENT_THRESHOLD ? "Excellent" : "Very good";
            case 7 -> "Good";
            case 6, 5 -> "Pass";
            default -> average < PASS_THRESHOLD ? "Fail" : "Pass";
        };
    }
}