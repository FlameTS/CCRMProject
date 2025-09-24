public class Student {
    private String id;
    private String regNo;
    private String name;
    private String email;

    public Student(String id, String regNo, String name, String email) {
        this.id = id;
        this.regNo = regNo;
        this.name = name;
        this.email = email;
    }

    public String getRegNo() {
        return regNo;
    }

    @Override
    public String toString() {
        return regNo + " - " + name + " (" + email + ")";
    }
}
