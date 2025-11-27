import java.io.Serializable;

public class Student implements Serializable {
    private String name;
    private int roll;
    private String grade;
    public Student(String name, int roll, String grade) {
        this.name = name; this.roll = roll; this.grade = grade;
    }
    public String getName() { return name; }
    public int getRoll() { return roll; }
    public String getGrade() { return grade; }
    public void setName(String name) { this.name = name; }
    public void setGrade(String grade) { this.grade = grade; }
    @Override
    public String toString() {
        return "Roll: " + roll + ", Name: " + name + ", Grade: " + grade;
    }
}
