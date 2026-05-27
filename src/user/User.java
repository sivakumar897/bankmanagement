package user;

public class User {

    private int userid;
    private String name;

    // Constructor
    public User(int userid, String name) {
        this.userid = userid;
        this.name = name;
    }

    // Display user details
    public void displayuser() {
        System.out.println("User id: " + userid);
        System.out.println("User name: " + name);
    }

    // Getter method
    public String getName() {
        return name;
    }
}