package VirtualClassroom;

import java.util.HashMap;
import java.util.Map;
import Shared.Logger.Logger;

public class ClassroomManager {
    private Map<String, Classroom> classrooms;
    private static Logger logger = Logger.getInstance();

    public ClassroomManager() {
        classrooms = new HashMap<>();
    }

    public void addClassroom(String name) {
        if (classrooms.containsKey(name)) {
            logger.warn("Classroom " + name + " already exists.");
            return;
        }
        classrooms.put(name, new Classroom(name));
        System.out.println("Classroom " + name + " has been created.");
    }

    public void addStudent(String studentId, String classroomName) {
        try {
            Classroom classroom = classrooms.get(classroomName);
            if (classroom == null) throw new Exception("Classroom not found");
            Student student = new Student(studentId);
            classroom.addStudent(student);
            System.out.println("Student " + studentId + " has been enrolled in " + classroomName + ".");
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }

    public void scheduleAssignment(String classroomName, String assignmentDetails) {
        try {
            Classroom classroom = classrooms.get(classroomName);
            if (classroom == null) throw new Exception("Classroom not found");
            Assignment assignment = new Assignment(assignmentDetails, classroomName);
            classroom.addAssignment(assignment);
            System.out.println("Assignment for " + classroomName + " has been scheduled.");
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }

    public void submitAssignment(String studentId, String classroomName, String assignmentDetails) {
        try {
            Classroom classroom = classrooms.get(classroomName);
            if (classroom == null) throw new Exception("Classroom not found");
            Student student = classroom.findStudentById(studentId);
            Assignment assignment = new Assignment(assignmentDetails, classroomName); // Create assignment instance for submission
            student.submitAssignment(assignment);
            System.out.println("Assignment submitted by Student " + studentId + " in " + classroomName + ".");
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }
}
