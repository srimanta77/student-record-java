import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String course; 
    double marks;

    Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }
}

public class StudentManager {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while(true) {
            System.out.println("\n==========STUDENT RECORD SYSTEM===========");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose and option: ");

            int choice = scanner.nextInt();

            if(choice == 1) {
                System.out.print("Enter ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter Name: ");
                String name = scanner.nextLine();

                System.out.print("Enter Course: ");
                String course = scanner.nextLine();

                System.out.print("Enter Marks: ");
                double marks = scanner.nextDouble();

                students.add(new Student(id, name, course, marks));

                System.out.println("Student added.");
            }
            else if(choice == 2) {
                if(students.isEmpty()) {
                    System.out.println("No record found.");
                } else {
                    System.out.println("\nStudent List:");
                    for(Student s : students) {
                        System.out.println(
                            "ID: " + s.id +
                            ", Name: " + s.name +
                            ", Course: " + s.course +
                            ", Marks: " + s.marks
                        );
                    }
                }
            }
            else if(choice == 3) {
                System.out.print("Enter Student ID to update records: ");
                int id = scanner.nextInt();
                scanner.nextLine();

                boolean found = false;

                for(Student s : students) {
                    if(s.id == id) {

                        System.out.print("Enter new Name: ");
                        s.name = scanner.nextLine();

                        System.out.print("Enter new Course: ");
                        s.course = scanner.nextLine();

                        System.out.print("Enter new Marks: ");
                        s.marks = scanner.nextDouble();

                        System.out.println("Student record updated.");
                        found = true;
                        break;
                    }
                }
                if(!found) {
                    System.out.println("Student not found.");
                }
            }
            else if (choice == 4) {
                System.out.print("Enter Student ID to delete: ");
                int id = scanner.nextInt();
                scanner.nextLine();

                boolean removed = students.removeIf(s -> s.id == id);

                if(removed) {
                    System.out.println("Student record deleted.");
                } else {
                    System.out.println("Student not found.");
                }
            }
            else if(choice == 5) {
                System.out.println("Program ended.");
                break;
            } else {
                System.out.println("Invalid option!");
            }
        }
        scanner.close();
    }
}