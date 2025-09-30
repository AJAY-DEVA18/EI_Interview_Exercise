package VirtualClassroom;

import java.util.Scanner;
import Shared.Logger.Logger;

public class VirtualClassroomApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClassroomManager manager = new ClassroomManager();
        Logger logger = Logger.getInstance();

        System.out.println("Welcome to Virtual Classroom Manager!");
        System.out.println("Commands: add_classroom, add_student, schedule_assignment, submit_assignment, exit");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) continue; // ignore empty input

            String[] parts = input.split(" ", 2);
            String command = parts[0];

            try {
                switch (command) {
                    case "add_classroom":
                        if (parts.length < 2) {
                            System.out.println("Usage: add_classroom <ClassName>");
                            break;
                        }
                        manager.addClassroom(parts[1]);
                        break;

                    case "add_student":
                        if (parts.length < 2) {
                            System.out.println("Usage: add_student <StudentID> <ClassName>");
                            break;
                        }
                        String[] studentParts = parts[1].split(" ", 2);
                        if (studentParts.length < 2) {
                            System.out.println("Usage: add_student <StudentID> <ClassName>");
                            break;
                        }
                        manager.addStudent(studentParts[0], studentParts[1]);
                        break;

                    case "schedule_assignment":
                        if (parts.length < 2) {
                            System.out.println("Usage: schedule_assignment <ClassName> <AssignmentDetails>");
                            break;
                        }
                        String[] assignParts = parts[1].split(" ", 2);
                        if (assignParts.length < 2) {
                            System.out.println("Usage: schedule_assignment <ClassName> <AssignmentDetails>");
                            break;
                        }
                        manager.scheduleAssignment(assignParts[0], assignParts[1]);
                        break;

                    case "submit_assignment":
                        if (parts.length < 2) {
                            System.out.println("Usage: submit_assignment <StudentID> <ClassName> <AssignmentDetails>");
                            break;
                        }
                        String[] submitParts = parts[1].split(" ", 3);
                        if (submitParts.length < 3) {
                            System.out.println("Usage: submit_assignment <StudentID> <ClassName> <AssignmentDetails>");
                            break;
                        }
                        manager.submitAssignment(submitParts[0], submitParts[1], submitParts[2]);
                        break;

                    case "exit":
                        System.out.println("Exiting Virtual Classroom Manager.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid command. Available commands: add_classroom, add_student, schedule_assignment, submit_assignment, exit");
                        break;
                }
            } catch (Exception e) {
                logger.error("Error processing command: " + e.getMessage());
            }
        }
    }
}
