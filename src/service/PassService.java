package service;

import java.util.ArrayList;
import model.Student;
import model.BusPass;

public class PassService {

    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<BusPass> passes = new ArrayList<>();

    public boolean addPass(Student student, BusPass pass) {

        if (searchPass(pass.getPassId()) != null) {
            return false;
        }

        students.add(student);
        passes.add(pass);
        return true;
    }

    public BusPass searchPass(String passId) {

        for (BusPass p : passes) {

            if (p.getPassId().equalsIgnoreCase(passId)) {
                return p;
            }
        }

        return null;
    }

    public Student searchStudent(String passId) {

        for (int i = 0; i < passes.size(); i++) {

            if (passes.get(i).getPassId().equalsIgnoreCase(passId)) {
                return students.get(i);
            }
        }

        return null;
    }

    public boolean updatePass(String passId, String name,
                              String email, String department,
                              String university, String expiryDate) {

        Student student = searchStudent(passId);
        BusPass pass = searchPass(passId);

        if (student != null && pass != null) {

            student.setName(name);
            student.setEmail(email);
            student.setDepartment(department);
            student.setUniversity(university);

            pass.setExpiryDate(expiryDate);

            return true;
        }

        return false;
    }

    public boolean deletePass(String passId) {

        for (int i = 0; i < passes.size(); i++) {

            if (passes.get(i).getPassId().equalsIgnoreCase(passId)) {

                passes.remove(i);
                students.remove(i);

                return true;
            }
        }

        return false;
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public ArrayList<BusPass> getAllPasses() {
        return passes;
    }
}