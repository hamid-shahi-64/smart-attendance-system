import java.sql.*;
import java.util.Scanner;

public class AdminService {

    Scanner sc = new Scanner(System.in);

    
    
    public void adminSignUp() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            String sql ="INSERT INTO admin(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            ps.executeUpdate();

            System.out.println("Signup Successful");

        } catch(Exception e) {

            System.out.println(e);

        }
    }


    
    public boolean adminLogin() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            String sql ="SELECT * FROM admin WHERE email=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("Login Successful");
                return true;

            } else {

                System.out.println("Invalid Email or Password");
                return false;

            }

        } catch(Exception e) {

            System.out.println(e);

        }

        return false;
    }


    
    public void addTeacher() {

        try {

            Connection con =DBConnection.getConnection();

            System.out.print("Teacher ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Teacher Name: ");
            String name = sc.nextLine();

            System.out.print("Teacher Email: ");
            String email = sc.nextLine();

            System.out.print("Department: ");
            String department = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            String sql ="INSERT INTO teacher VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, department);
            ps.setString(5, password);

            int row =ps.executeUpdate();

            if(row > 0) {

                System.out.println("Teacher Added Successfully");

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    public void removeTeacher() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Teacher ID: ");

            int id = sc.nextInt();

            String sql = "DELETE FROM teacher WHERE teacher_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int row = ps.executeUpdate();

            if(row > 0) {

                System.out.println("Teacher Removed Successfully");

            } else {

                System.out.println("Teacher Not Found");

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    public void addStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Student Name: ");
            String name = sc.nextLine();

            System.out.print("Batch: ");
            String batch = sc.nextLine();

            System.out.print("Section: ");
            String section = sc.nextLine();

            System.out.print("Course ID: ");
            String courseId = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            String sql = "INSERT INTO student VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, batch);
            ps.setString(4, section);
            ps.setString(5, courseId);
            ps.setString(6, password);

            int row = ps.executeUpdate();

            if(row > 0) {

                System.out.println("Student Added Successfully");

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    public void updateStudent() {

        try {

            Connection con =DBConnection.getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("New Name: ");
            String name = sc.nextLine();

            String sql = "UPDATE student SET name=? WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, id);

            int row = ps.executeUpdate();

            if(row > 0) {

                System.out.println("Student Updated");

            } else {

                System.out.println("Student Not Found");

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    public void deleteStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");

            int id = sc.nextInt();

            String sql = "DELETE FROM student WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int row = ps.executeUpdate();

            if(row > 0) {

                System.out.println("Student Deleted");

            } else {

                System.out.println("Student Not Found");

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    public void viewAllStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM student";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("===================================");

            while(rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("student_id")
                                + " | Name: " + rs.getString("name")
                                + " | Batch: " + rs.getString("batch")
                                + " | Section: " + rs.getString("section")
                                + " | Course: " + rs.getString("course_id")
                );

            }

            System.out.println("===================================");

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    
    public void viewAllTeachers() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM teacher";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("===================================");

            while(rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("teacher_id")
                                + " | Name: " + rs.getString("name")
                                + " | Email: " + rs.getString("email")
                                + " | Department: " + rs.getString("department")
                );

            }

            System.out.println("===================================");

        } catch(Exception e) {

            System.out.println(e);

        }

    }


    
    public void defaulterStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT DISTINCT student_id FROM attendance";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while(rs.next()) {

                int id = rs.getInt("student_id");

                String totalQuery = "SELECT COUNT(*) FROM attendance WHERE student_id=?";

                PreparedStatement totalPs = con.prepareStatement(totalQuery);

                totalPs.setInt(1, id);

                ResultSet totalRs = totalPs.executeQuery();

                totalRs.next();

                int total = totalRs.getInt(1);

                if(total == 0) {

                    continue;

                }

                String presentQuery = "SELECT COUNT(*) FROM attendance WHERE student_id=? AND status='Present'";

                PreparedStatement presentPs = con.prepareStatement(presentQuery);

                presentPs.setInt(1, id);

                ResultSet presentRs = presentPs.executeQuery();

                presentRs.next();

                int present = presentRs.getInt(1);

                double percentage = ((double)present / total) * 100;

                if(percentage < 75) {

                    System.out.println(
                            "Defaulter Student ID: "
                                    + id
                                    + " | Percentage: "
                                    + percentage
                    );

                }

            }

        } catch(Exception e) {

            System.out.println(e);

        }

    }

}