package HW27;

import java.io.Serial;
import java.io.Serializable;

public class Guest implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    transient String password; //чтобы не сохранял пароль/это поле
    private int id;
    private String name;
    private String email;

    public Guest(int id, String email, String name, String password) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.password = password;
    }

    @Override
    public String toString() {
        return "Guest{" +
                "password='" + password + '\'' +
                ", id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public String getPassword() {
        return password;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
