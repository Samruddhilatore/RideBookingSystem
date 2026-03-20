package model;

public class User {
    protected String id;
    protected String name;
    protected String location;

    public User(String id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }
}