import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\nStudent Management System");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Update Student");
            System.out.println("4. View All Students");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();

            if (choice == 1) {

                System.out.print("Enter ID: ");
                int id = input.nextInt();

                input.nextLine();

                System.out.print("Enter Name: ");
                String name = input.nextLine();

                System.out.print("Enter Age: ");
                int age = input.nextInt();

                input.nextLine();

                System.out.print("Enter Grade: ");
                String grade = input.nextLine();

                StudentManagement.addStudent(name, id, age, grade);
            }

            else if (choice == 2) {

                System.out.print("Enter ID: ");
                int id = input.nextInt();

                StudentManagement.viewStudent(id);
            }

            else if (choice == 3) {

                System.out.print("Enter ID: ");
                int id = input.nextInt();

                input.nextLine();

                System.out.print("Enter New Name: ");
                String name = input.nextLine();

                System.out.print("Enter New Age: ");
                int age = input.nextInt();

                input.nextLine();

                System.out.print("Enter New Grade: ");
                String grade = input.nextLine();

                StudentManagement.updateStudent(id, name, age, grade);
            }

            else if (choice == 4) {

                StudentManagement.viewAllStudents();
            }

        } while (choice != 5);

        System.out.println("Program ended.");

        input.close();
    }
}
