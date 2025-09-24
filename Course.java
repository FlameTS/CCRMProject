public class Course {
    private String code;
    private String title;
    private int credits;
    private String instructor;
    private String department;

    public Course(String code, String title, int credits, String instructor, String department) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.instructor = instructor;
        this.department = department;
    }

    public int getCredits() {
        return credits;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return code + " - " + title + " (" + credits + " credits)";
    }
}
