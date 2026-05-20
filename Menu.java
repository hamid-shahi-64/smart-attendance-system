import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AdminService admin = new AdminService();

        while(true) {


        	System.out.println("      SMART ATTENDANCE SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Admin Login");
            System.out.println("2. Admin SignUp");
            System.out.println("3. Teacher Dashboard");
            System.out.println("4. Student Dashboard");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    if(admin.adminLogin()) {

                        AdminPanel panel = new AdminPanel();

                        panel.showMenu();

                    } else {

                        System.out.println("Login Failed");

                    }

                    break;

                case 2:

                    admin.adminSignUp();

                    break;

                case 3:

                    TeacherPanel tp = new TeacherPanel();

                    tp.showMenu();

                    break;

                case 4:

                    StudentPanel sp =new StudentPanel();

                    sp.showMenu();

                    break;

                case 5:

                    System.exit(0);

            }

        }

    }

}