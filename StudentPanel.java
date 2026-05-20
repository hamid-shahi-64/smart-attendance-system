import java.util.Scanner;

public class StudentPanel {

    Scanner sc = new Scanner(System.in);

    StudentService student = new StudentService();

    public void showMenu() {

        while(true) {


        	System.out.println("          STUDENT DASHBOARD");
            System.out.println("========================================");

            System.out.println("1. View Attendance");
            System.out.println("2. View Percentage");
            System.out.println("3. View Subject Attendance");
            System.out.println("4. Logout");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    student.viewAttendance();
                    break;

                case 2:
                    student.attendancePercentage();
                    break;

                case 3:
                    student.subjectAttendance();
                    break;

                case 4:
                    return;

            }

        }

    }

}