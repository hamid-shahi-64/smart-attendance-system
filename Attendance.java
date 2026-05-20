import java.util.Date;

public class Attendance {

    int studentId;
    int teacherId;
    String courseId;
    String status;
    Date date;

    public Attendance(int studentId,int teacherId,String courseId,String status,Date date) {

        this.studentId = studentId;
        this.teacherId = teacherId;
        this.courseId = courseId;
        this.status = status;
        this.date = date;

    }

}