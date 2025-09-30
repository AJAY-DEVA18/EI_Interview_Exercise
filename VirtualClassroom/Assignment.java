package VirtualClassroom;

import Shared.Logger.Logger;

public class Assignment {
    private String details;
    private boolean submitted;
    private String classroomName;
    private static Logger logger = Logger.getInstance();

    public Assignment(String details, String classroomName) {
        this.details = details;
        this.classroomName = classroomName;
        this.submitted = false;
        logger.info("Assignment created for classroom: " + classroomName);
    }

    public String getDetails() {
        return details;
    }

    public String getClassroomName() {
        return classroomName;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public void markSubmitted() {
        submitted = true;
        logger.info("Assignment marked as submitted for classroom: " + classroomName);
    }
}
