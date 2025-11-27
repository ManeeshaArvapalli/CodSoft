import java.util.*;
import java.io.*;

public class StudentManagementSystem {
    private List<Student> students = new ArrayList<>();

    @SuppressWarnings("unchecked")
    public void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("students.dat"))) {
            students = (List<Student>) ois.readObject();
        } catch (Exception e) {
            students = new ArrayList<>();
        }
    }
    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("students.dat"))) {
            oos.writeObject(students);
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }
    public void addStudent(Student s) { students.add(s); System.out.println("Student added successfully!"); }
    public void removeStudent(int roll) { students.removeIf(s -> s.getRoll() == roll); System.out.println("Student removed successfully!"); }
    public Student searchStudent(int roll) { for (Student s : students) if (s.getRoll() == roll) return s; return null; }
    public void displayAll() { if (students.isEmpty()) { System.out.println("No students found."); return; } System.out.println("------ Student List ------"); for (Student s : students) System.out.println(s); }
}
