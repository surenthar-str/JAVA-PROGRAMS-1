public class StudentRecord {

    static class Student {
        int rollNo;
        String name;
        String course;
        double fees;
        String email;

        Student(int rollNo, String name) {
            this(rollNo, name, "General", 50000.0,
                    rollNo + "@college.com");
        }

        Student(int rollNo, String name, String course) {
            this(rollNo, name, course, 50000.0,
                    rollNo + "@college.com");
        }

        Student(int rollNo, String name, String course, double fees) {
            this(rollNo, name, course, fees,
                    rollNo + "@college.com");
        }

        Student(int rollNo, String name, String course,
                double fees, String email) {
            this.rollNo = rollNo;
            this.name = name;
            this.course = course;
            this.fees = fees;
            this.email = email;
        }

        Student(Student other) {
            this(other.rollNo, other.name, other.course,
                    other.fees, other.email);
        }

        void display() {
            System.out.println(rollNo + " | " + name + " | " + course
                    + " | Rs. " + fees + " | " + email);
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bala", "IT");
        Student s3 = new Student(103, "Charan", "CSE", 60000);
        Student s4 = new Student(104, "Divya", "IT", 55000,
                "divya@example.com");
        Student s5 = new Student(s2);

        System.out.println("Student records:");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        s2.name = "Bala Updated";
        System.out.println("\nAfter changing the original:");
        System.out.print("Original: ");
        s2.display();
        System.out.print("Copy:     ");
        s5.display();
    }
}
