package model;

public class User {
    private final int id;
    private final String email;
    private final int age;
    //final because validation is done outside the class so cannot be changed later

    public User(int id, String email, int age) {
        this.id = id;
        this.email = email;
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", email='" + email + "', age=" + age + "}";
    }
}