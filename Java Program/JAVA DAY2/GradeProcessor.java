public class GradeProcessor {

    static void processStudent(String name, int m1, int m2, int m3,
                               double w1, double w2, double w3) {
        double average = (m1 * w1 + m2 * w2 + m3 * w3) / (w1 + w2 + w3);

        String grade = average >= 90 ? "A"
                     : average >= 75 ? "B"
                     : average >= 60 ? "C" : "F";

        boolean pass = average >= 40 &&
                ((m1 >= 35 && m2 >= 35)
                || (m1 >= 35 && m3 >= 35)
                || (m2 >= 35 && m3 >= 35));

        System.out.println("\nStudent: " + name);
        System.out.printf("Weighted average: %.2f%n", average);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + (pass ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {
        processStudent("Arun", 90, 80, 70, 3, 2, 1);
        processStudent("Bala", 75, 65, 60, 3, 2, 1);
        processStudent("Charan", 40, 20, 50, 3, 2, 1);
        processStudent("Divya", 30, 30, 30, 3, 2, 1);
    }
}
