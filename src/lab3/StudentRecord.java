package lab3;

public class StudentRecord {
    String name;
    int grade;

    public StudentRecord(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public void show() {
        System.out.println(name + " - " + grade);
    }
}