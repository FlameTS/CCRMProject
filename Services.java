import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Services {
    //java simpleton program here
    private AppConfig db = AppConfig.getInstance();

 //Student Methods here
    public void addStudent(String id, String regNo, String name, String email) {
        if (db.getStudents().containsKey(regNo)) {
            System.out.println("Student with regNo " + regNo + " already exists.");
            return;
        }
        Student s = new Student(id, regNo, name, email);
        db.getStudents().put(regNo, s);
        System.out.println("Added student: " + s);
    }

    public void listStudents() {
        if (db.getStudents().isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("---- Students ----");
        for (Student s : db.getStudents().values()) {
            System.out.println(s);
        }
    }

//Course
    public void addCourse(String code, String title, int credits, String instructor, String department) {
        if (db.getCourses().containsKey(code)) {
            System.out.println("Course with code " + code + " already exists.");
            return;
        }
        Course c = new Course(code, title, credits, instructor, department);
        db.getCourses().put(code, c);
        System.out.println("Added course: " + c);
    }

    public void listCourses() {
        if (db.getCourses().isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        System.out.println("---- Courses ----");
        for (Course c : db.getCourses().values()) {
            System.out.println(c);
        }
    }

    //Enrollemt here
    public void enrollStudent(String regNo, String code) {
        Student s = db.getStudents().get(regNo);
        Course c = db.getCourses().get(code);

        if (s == null) {
            System.out.println("No student found with regNo: " + regNo);
            return;
        }
        if (c == null) {
            System.out.println("No course found with code: " + code);
            return;
        }

        // check if already enrolled
        for (Enrollment e : db.getEnrollments()) {
            if (e.getStudent().equals(s) && e.getCourse().equals(c)) {
                System.out.println("Student already enrolled in this course.");
                return;
            }
        }

        Enrollment e = new Enrollment(s, c);
        db.getEnrollments().add(e);
        System.out.println("Enrolled " + s.getRegNo() + " in " + c.getCode());
    }

    //Grades
    public void recordGrade(String regNo, String code, String gradeStr) {
        Student s = db.getStudents().get(regNo);
        Course c = db.getCourses().get(code);

        if (s == null || c == null) {
            System.out.println("Invalid student or course.");
            return;
        }

        Grade grade = null;
        try {
            grade = Grade.valueOf(gradeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid grade. Use S/A/B/C/D/E/F.");
            return;
        }

        for (Enrollment e : db.getEnrollments()) {
            if (e.getStudent().equals(s) && e.getCourse().equals(c)) {
                e.setGrade(grade);
                System.out.println("Recorded grade " + grade + " for " + regNo + " in " + code);
                return;
            }
        }

        System.out.println("Student is not enrolled in this course.");
    }

    public void printTranscript(String regNo) {
        Student s = db.getStudents().get(regNo);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("=== Transcript for " + s.getRegNo() + " ===");
        System.out.println("Name: " + s.toString());

        int totalCredits = 0;
        int weightedPoints = 0;

        for (Enrollment e : db.getEnrollments()) {
            if (e.getStudent().equals(s)) {
                Course c = e.getCourse();
                Grade g = e.getGrade();
                System.out.printf("%s - %s (%d credits) : %s%n",
                        c.getCode(), c.getTitle(), c.getCredits(), (g == null ? "N/A" : g));

                if (g != null) {
                    totalCredits += c.getCredits();
                    weightedPoints += c.getCredits() * g.getPoints();
                }
            }
        }

        double gpa = totalCredits > 0 ? (double) weightedPoints / totalCredits : 0.0;
        System.out.printf("GPA: %.2f%n", gpa);
    }

    // to pdf
    public void exportData() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== Students ===\n");
        for (Student s : db.getStudents().values()) {
            sb.append(s.toString()).append("\n");
        }

        sb.append("\n=== Courses ===\n");
        for (Course c : db.getCourses().values()) {
            sb.append(c.toString()).append("\n");
        }

        sb.append("\n=== Enrollments ===\n");
        for (Enrollment e : db.getEnrollments()) {
            sb.append(e.toString()).append("\n");
        }

        try {
            Path exportsDir = Paths.get("exports");
            if (!Files.exists(exportsDir)) {
                Files.createDirectories(exportsDir);
            }
            Path exportFile = exportsDir.resolve("export.txt");
            Files.write(exportFile, sb.toString().getBytes(StandardCharsets.UTF_8));
            System.out.println("Data exported to " + exportFile.toString());

            // create a backup folder with timestamp and copy the file
            String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path backupDir = Paths.get("backups", ts);
            Files.createDirectories(backupDir);
            Path target = backupDir.resolve(exportFile.getFileName());
            Files.copy(exportFile, target, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Backup created at " + target.toString());

        } catch (IOException ex) {
            System.out.println("Error while exporting: " + ex.getMessage());
        }
    }
}