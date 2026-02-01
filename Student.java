public class Student {

    public int studentId;
    public String name;
    public double cgpa;
    public int arrears;
    public String skills;
    public String contact;

    // Constructor with ID (used when fetching)
    public Student(int studentId, String name, double cgpa,
                   int arrears, String skills, String contact) {

        this.studentId = studentId;
        this.name = name;
        this.cgpa = cgpa;
        this.arrears = arrears;
        this.skills = skills;
        this.contact = contact;
    }

    // Constructor without ID (used when inserting)
    public Student(String name, double cgpa,
                   int arrears, String skills, String contact) {

        this.name = name;
        this.cgpa = cgpa;
        this.arrears = arrears;
        this.skills = skills;
        this.contact = contact;
    }
}
