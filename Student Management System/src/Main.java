import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.loadData();
        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student"); System.out.println("2. Remove Student"); System.out.println("3. Search Student"); System.out.println("4. Edit Student"); System.out.println("5. Display All Students"); System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt(); sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter roll number: ");
                    int roll = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter grade: ");
                    String grade = sc.nextLine();
                    if (name.isEmpty() || grade.isEmpty()) { System.out.println("Invalid input! Fields cannot be empty."); break; }
                    sms.addStudent(new Student(name, roll, grade));
                    break;
                case 2:
                    System.out.print("Enter roll number to remove: ");
                    sms.removeStudent(sc.nextInt());
                    sc.nextLine();
                    break;
                case 3:
                    System.out.print("Enter roll number to search: ");
                    Student result = sms.searchStudent(sc.nextInt()); sc.nextLine();
                    System.out.println(result != null ? "Found: " + result : "Student not found.");
                    break;
                case 4:
                    System.out.print("Enter roll number to edit: ");
                    int r = sc.nextInt(); sc.nextLine();
                    Student stu = sms.searchStudent(r);
                    if (stu == null) { System.out.println("Student not found."); break; }
                    System.out.print("Enter new name: ");
                    stu.setName(sc.nextLine());
                    System.out.print("Enter new grade: ");
                    stu.setGrade(sc.nextLine());
                    System.out.println("Student updated successfully!");
                    break;
                case 5:
                    sms.displayAll();
                    break;
                case 6:
                    sms.saveData();
                    System.out.println("Data saved. Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
