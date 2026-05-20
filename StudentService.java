import java.sql.*;
import java.util.Scanner;

public class StudentService {

    Scanner sc = new Scanner(System.in);


    
    public void viewAttendance() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");

            int id = sc.nextInt();

            String sql = "SELECT * FROM attendance WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            System.out.println("========== ATTENDANCE RECORD ==========");

            boolean found = false;

            while(rs.next()) {

                found = true;

                System.out.println(
                        "Course: "
                                + rs.getString("course_id")
                                + " | Status: "
                                + rs.getString("status")
                                + " | Date: "
                                + rs.getDate("date")
                );

            }

            if(!found) {

                System.out.println("No Attendance Found");

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    public void attendancePercentage() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");

            int id = sc.nextInt();

            String totalQuery = "SELECT COUNT(*) FROM attendance WHERE student_id=?";

            PreparedStatement totalPs = con.prepareStatement(totalQuery);

            totalPs.setInt(1, id);

            ResultSet totalRs = totalPs.executeQuery();

            totalRs.next();

            int total = totalRs.getInt(1);

            if(total == 0) {

                System.out.println("No Attendance Found");

                return;

            }

            String presentQuery = "SELECT COUNT(*) FROM attendance WHERE student_id=? AND status='Present'";

            PreparedStatement presentPs = con.prepareStatement(presentQuery);

            presentPs.setInt(1, id);

            ResultSet presentRs = presentPs.executeQuery();

            presentRs.next();

            int present = presentRs.getInt(1);

            double percentage = ((double)present / total) * 100;

            System.out.println("========== ATTENDANCE PERCENTAGE ==========");

            System.out.println( "Present Classes: "+ present );

            System.out.println( "Total Classes: " + total );

            System.out.println( "Attendance Percentage: " + percentage + "%" );

            if(percentage < 75) {

                System.out.println("Status: Defaulter");

            } else {

                System.out.println("Status: Regular");

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    public void subjectAttendance() {

        try {

            Connection con = DBConnection.getConnection();

            sc.nextLine();

            System.out.print("Enter Course ID: ");

            String course = sc.nextLine();

            String sql =  "SELECT * FROM attendance WHERE course_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, course);

            ResultSet rs =  ps.executeQuery();

            System.out.println("========== SUBJECT ATTENDANCE ==========");

            boolean found = false;

            while(rs.next()) {

                found = true;

                System.out.println(
                        "Student ID: "
                                + rs.getInt("student_id")
                                + " | Status: "
                                + rs.getString("status")
                                + " | Date: "
                                + rs.getDate("date")
                );

            }

            if(!found) {

                System.out.println("No Record Found");

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }

}