
import java.io.Serializable;

public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    String name;
    String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }
}

