
public class Admin extends User {

    public Admin(String name, String email) {
        super(name, email);
    }

    @Override
    public void display() {
        System.out.println("Admin Information");
        super.display();
    }
}
