import java.util.Scanner;

public class MainMenu {
    Scanner sc = new Scanner(System.in);
    Services services = new Services(); //A file in the backend
    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = sc.nextLine();

            switch (choice) {// it switch the choices so it would run smoothly
                case "1":
                    addStudent();
                    break;
                case "2":
                    addCourse();
                    break;
                case "3":
                    enrollStudent();
                    break;
                case "4":
                    recordGrade();
                    break;
                case "5":
                    printTranscript();
                    break;
                case "6":
                    listStudents();
                    break;
                case "7":
                    listCourses();
                    break;
                case "8":
                    exportData();
                    break;
                case "0":
                    running = false;
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Campus Course & Records Manager ---");
        System.out.println("1. Add Student");
        System.out.println("2. Add Course");
        System.out.println("3. Enroll Student");
        System.out.println("4. Record Grade");
        System.out.println("5. Print Transcript");
        System.out.println("6. List Students");
        System.out.println("7. List Courses");
        System.out.println("8. Export Data");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    private void addStudent() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        System.out.print("Enter RegNo: ");
        String regNo = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        services.addStudent(id, regNo, name, email);
    }

    private void addCourse() {
        System.out.print("Enter Code: ");
        String code = sc.nextLine();
        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Credits: ");
        int credits = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Instructor: ");
        String instructor = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        services.addCourse(code, title, credits, instructor, dept);
    }

    private void enrollStudent() {
        System.out.print("Enter Student RegNo: ");
        String regNo = sc.nextLine();
        System.out.print("Enter Course Code: ");
        String code = sc.nextLine();
        services.enrollStudent(regNo, code);
    }

    private void recordGrade() {
        System.out.print("Enter Student RegNo: ");
        String regNo = sc.nextLine();
        System.out.print("Enter Course Code: ");
        String code = sc.nextLine();
        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();
        services.recordGrade(regNo, code, grade);
    }

    private void printTranscript() {
        System.out.print("Enter Student RegNo: ");
        String regNo = sc.nextLine();
        services.printTranscript(regNo);
    }

    private void listStudents() {
        services.listStudents();
    }

    private void listCourses() {
        services.listCourses();
    }

    private void exportData() {
        services.exportData();
    }
}
