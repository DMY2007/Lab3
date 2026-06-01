package lab3;

public class ArrayObjectTask {
    public static void run() {
        System.out.println("\n--- Part D: Array of objects ---");

        int studentsCount = 6;
        int gradeBase = 76;

        StudentRecord[] students = new StudentRecord[studentsCount];

        for (int i = 0; i < students.length; i++) {
            String name = "Student_7_" + (i + 1);
            int grade = gradeBase + (i % 5);

            students[i] = new StudentRecord(name, grade);
        }

        System.out.println("Students:");

        for (int i = 0; i < students.length; i++) {
            students[i].show();
        }

        StudentRecord best = students[0];

        for (int i = 1; i < students.length; i++) {
            if (students[i].grade > best.grade) {
                best = students[i];
            }
        }

        System.out.println("Best student:");
        best.show();
    }
}
