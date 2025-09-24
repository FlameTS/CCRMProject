import java.util.*;

public class AppConfig {
    private static AppConfig instance;

    private Map<String, Student> students = new HashMap<>();
    private Map<String, Course> courses = new HashMap<>();
    private List<Enrollment> enrollments = new ArrayList<>();

    private AppConfig() {} // private constructor

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public Map<String, Student> getStudents() { return students; }
    public Map<String, Course> getCourses() { return courses; }
    public List<Enrollment> getEnrollments() { return enrollments; }
}
