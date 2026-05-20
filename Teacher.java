public class Teacher extends User {

    private String department;

    public Teacher(int id, String name,String email, String department) {

        super(id, name, email);

        this.department = department;

    }

    @Override
    void dashboard() {

        System.out.println("Teacher Dashboard");

    }

}