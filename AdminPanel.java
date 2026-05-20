import java.util.Scanner;

public class AdminPanel {

    Scanner sc = new Scanner(System.in);

    AdminService admin = new AdminService();

    public void showMenu() {

        while(true) {


        	System.out.println("            ADMIN DASHBOARD");
            System.out.println("========================================");

            System.out.println("1. Add Teacher");
            System.out.println("2. Remove Teacher");
            System.out.println("3. Add Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. View All Students");
            System.out.println("7. View All Teachers");
            System.out.println("8. Attendance Reports");
            System.out.println("9. Defaulter Students");
            System.out.println("10. Logout");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    admin.addTeacher();
                    break;

                case 2:
                    admin.removeTeacher();
                    break;

                case 3:
                    admin.addStudent();
                    break;

                case 4:
                    admin.updateStudent();
                    break;

                case 5:
                    admin.deleteStudent();
                    break;

                case 6:
                    admin.viewAllStudents();
                    break;

                case 7:
                    admin.viewAllTeachers();
                    break;

                case 8:

                    ReportThread t =
                            new ReportThread();

                    t.start();

                    break;

                case 9:
                    admin.defaulterStudents();
                    break;

                case 10:
                    return;

            }

        }

    }

}