import java.sql.*;
import java.util.Scanner;

public class TeacherService {

    Scanner sc = new Scanner(System.in);


    
    public void takeAttendance() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Student ID: ");
            int sid = sc.nextInt();

            System.out.print("Teacher ID: ");
            int tid = sc.nextInt();
            sc.nextLine();

            System.out.print("Course ID: ");
            String course = sc.nextLine();

            System.out.print("Status (Present/Absent): ");
            String status = sc.nextLine();

            String sql =
                    "INSERT INTO attendance(student_id,teacher_id,course_id,status,date) VALUES(?,?,?,?,CURDATE())";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, sid);
            ps.setInt(2, tid);
            ps.setString(3, course);
            ps.setString(4, status);

            int row = ps.executeUpdate();

            if(row > 0) {

                System.out.println("Attendance Saved Successfully");

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    public void todayAttendance() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM attendance WHERE date=CURDATE()";

            Statement st =
                    con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("========== TODAY ATTENDANCE ==========");

            while(rs.next()) {

                System.out.println(
                        "Student ID: "
                                + rs.getInt("student_id")
                                + " | Course: "
                                + rs.getString("course_id")
                                + " | Status: "
                                + rs.getString("status")
                );

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    public void searchStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");

            int id = sc.nextInt();

            String sql = "SELECT * FROM student WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("========== STUDENT INFO ==========");

                System.out.println("ID: "+ rs.getInt("student_id"));

                System.out.println("Name: "+ rs.getString("name"));

                System.out.println("Batch: "+ rs.getString("batch"));

                System.out.println("Section: "+ rs.getString("section"));

                System.out.println("Course ID: "+ rs.getString("course_id"));

            } else {

                System.out.println("Student Not Found");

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

            String sql = "SELECT * FROM attendance WHERE course_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, course);

            ResultSet rs = ps.executeQuery();

            System.out.println("========== SUBJECT ATTENDANCE ==========");

            while(rs.next()) {

                System.out.println(
                        "Student ID: "
                                + rs.getInt("student_id")
                                + " | Status: "
                                + rs.getString("status")
                                + " | Date: "
                                + rs.getDate("date")
                );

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

            System.out.println("========== ATTENDANCE REPORT ==========");

            System.out.println( "Present: "+ present);

            System.out.println( "Total Classes: "+ total);

            System.out.println("Attendance Percentage: "+ percentage + "%" );

            if(percentage < 75) {

                System.out.println("Status: Defaulter");

            } else {

                System.out.println("Status: Regular");

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }

}