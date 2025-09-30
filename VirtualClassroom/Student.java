package VirtualClassroom;

import java.util.ArrayList;
import java.util.List;
import Shared.Logger.Logger;

public class Student {
    private String id;
    private List<Assignment> submittedAssignments;
    private static Logger logger = Logger.getInstance();

    public Student(String id) {
        this.id = id;
        this.submittedAssignments = new ArrayList<>();
        logger.info("Student created: " + id);
    }

    public String getId() {
        return id;
    }

    public void submitAssignment(Assignment assignment) {
        submittedAssignments.add(assignment);
        assignment.markSubmitted();
        logger.info("Assignment submitted by Student " + id + " for classroom " + assignment.getClassroomName());
    }
}
