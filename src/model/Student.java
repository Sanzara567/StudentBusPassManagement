package model;

public class Student extends Person {

    private String studentId;
    private String department;
    private String university;

    public Student(String studentId, String name, String email,
                    String department, String university) {

        super(name, email);
        this.studentId = studentId;
        this.department = department;
        this.university = university;
    }

    public Student(String studentId, String name, String email) {

        super(name, email);
        this.studentId = studentId;
        this.department = "Not Assigned";
        this.university = "Not Assigned";
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDepartment() {
        return department;
    }

    public String getUniversity() {
        return university;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    @Override
    public void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Department: " + department);
        System.out.println("University: " + university);
    }
}