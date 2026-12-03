
public class Student extends User {

    private static final long serialVersionUID = 1L;

    String password;

    public Student(String name, String email, String password) {
        super(name, email);
        this.password = password;
    }

    @Override
    public void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Gmail: " + email);
    }
}
