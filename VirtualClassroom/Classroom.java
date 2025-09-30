package VirtualClassroom;

import java.util.ArrayList;
import java.util.List;
import Shared.Logger.Logger;

public class Classroom {
    private String name;
    private List<Student> students;
    private List<Assignment> assignments;
    private static Logger logger = Logger.getInstance();

    public Classroom(String name) {
        this.name = name;
        this.students = new ArrayList<>();
        this.assignments = new ArrayList<>();
        logger.info("Classroom created: " + name);
    }

    public String getName() {
        return name;
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Assignment> getAssignments() {
        return assignments;
    }

    public void addStudent(Student student) throws Exception {
        if (students.contains(student)) {
            logger.warn("Student " + student.getId() + " already enrolled in " + name);
            return;
        }
        students.add(student);
        logger.info("Student " + student.getId() + " enrolled in " + name);
    }

    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
        logger.info("Assignment scheduled for classroom: " + name);
    }

    public Student findStudentById(String id) throws Exception {
        for (Student s : students) {
            if (s.getId().equals(id)) return s;
        }
        throw new Exception("Student " + id + " not found in " + name);
    }
}
