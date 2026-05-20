import java.util.Scanner;

public class TeacherPanel {

    Scanner sc = new Scanner(System.in);

    TeacherService teacher = new TeacherService();

    public void showMenu() {

        while(true) {


        	System.out.println("          TEACHER DASHBOARD");
            System.out.println("========================================");

            System.out.println("1. Take Attendance");
            System.out.println("2. View Today's Attendance");
            System.out.println("3. Search Student");
            System.out.println("4. View Subject Attendance");
            System.out.println("5. Attendance Percentage");
            System.out.println("6. Logout");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    teacher.takeAttendance();
                    break;

                case 2:
                    teacher.todayAttendance();
                    break;

                case 3:
                    teacher.searchStudent();
                    break;

                case 4:
                    teacher.subjectAttendance();
                    break;

                case 5:
                    teacher.attendancePercentage();
                    break;

                case 6:
                    return;

            }

        }

    }

}