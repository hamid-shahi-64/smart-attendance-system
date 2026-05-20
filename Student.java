public class Student extends User {

    private String batch;
    private String section;
    private String courseId;

    public Student(int id,  String name,String email,String batch,String section,String courseId) {

        super(id, name, email);

        this.batch = batch;
        this.section = section;
        this.courseId = courseId;

    }

    @Override
    void dashboard() {

        System.out.println("Student Dashboard");

    }

}