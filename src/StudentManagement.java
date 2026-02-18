public class StudentManagement {


    private static Student[] students = new Student[100];
    private static int totalStudents = 0;

    // add student
    public static void addStudent(String name, int id, int age, String grade) {

        // check if ID exists
        for (int i = 0; i < totalStudents; i++) {
            if (students[i].getId() == id) {
                System.out.println("Student ID already exists.");
                return;
            }
        }

        students[totalStudents] = new Student(name, id, age, grade);
        totalStudents++;

        System.out.println("Student added successfully.");
    }

    // view student
    public static void viewStudent(int id) {

        for (int i = 0; i < totalStudents; i++) {

            if (students[i].getId() == id) {
                students[i].displayStudent();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // update student
    public static void updateStudent(int id, String name, int age, String grade) {

        for (int i = 0; i < totalStudents; i++) {

            if (students[i].getId() == id) {
                students[i].updateStudent(name, age, grade);
                System.out.println("Student updated successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // view all students
    public static void viewAllStudents() {

        if (totalStudents == 0) {
            System.out.println("No students available.");
            return;
        }

        for (int i = 0; i < totalStudents; i++) {
            students[i].displayStudent();
        }
    }
}
