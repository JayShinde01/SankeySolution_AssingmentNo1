// ========= Assignment No-1: Student Attendance Management System (Using Core Java) ========
// ========= Name : Jay Anil Shinde ========

import java.util.*;

public class StudentAttendanceManagementSystem {

    Queue<Integer> entryQueue = new LinkedList<>();
    HashSet<Integer> presentSet = new HashSet<>();
    Stack<Integer> undoAttendance = new Stack<>();
    List<Integer> attendanceList = new ArrayList<>();



//mark student as present
    void markAsPresent(int studentId) {
        if (presentSet.contains(studentId)) {
            System.out.println("Student (" + studentId + ") is already present.");
            return;
        }

        entryQueue.add(studentId);
        presentSet.add(studentId);
        undoAttendance.push(studentId);
        attendanceList.add(studentId);

        System.out.println("Attendance marked for student ID: " + studentId);
    }



//Check weather student is present or not in class 
    void isStudentPresent(int studentId) {
        if (presentSet.contains(studentId)) {
            System.out.println("Student (" + studentId + ") is Present.");
        } else {
            System.out.println("Student (" + studentId + ") is NOT Present.");
        }
    }


//Remove last student in list
    void undoLastPresentStudent() {
        if (undoAttendance.isEmpty()) {
            System.out.println("No attendance to undo.");
            return;
        }

        int lastId = undoAttendance.pop();
        presentSet.remove(lastId);
        entryQueue.remove(lastId);
        attendanceList.remove(Integer.valueOf(lastId));

        System.out.println("Last attendance undone for student ID: " + lastId);
    }




//Display all present student in class
    void displayAttendance() {
        if (attendanceList.isEmpty()) {
            System.out.println("No students are present.");
            return;
        }

        System.out.println("Present Students:");
        for (int id : attendanceList) {
            System.out.println("Student ID: " + id);
        }
    }



//main
    public static void main(String[] args) {

        StudentAttendanceManagementSystem system = new StudentAttendanceManagementSystem();
        Scanner sc = new Scanner(System.in);

         String ch;

        do {
            System.out.println("==========> Student Attendance Management System <==========");
            System.out.println("1. Mark Attendance");
            System.out.println("2. Check if Student is Present");
            System.out.println("3. Undo Last Attendance");
            System.out.println("4. Display All Present Students");
            System.out.println("5. Exit");
            System.out.print("Enter your option: ");

            int option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    system.markAsPresent(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    system.isStudentPresent(sc.nextInt());
                    break;

                case 3:
                    system.undoLastPresentStudent();
                    break;

                case 4:
                    system.displayAttendance();
                    break;

                case 5:
                    System.out.println("Exiting Attendance System. Thank you!");
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }

            System.out.print("\nDo you want to continue? (yes/no): ");
            ch = sc.next();

        } while (!ch.equalsIgnoreCase("no"));

        
    }
}
