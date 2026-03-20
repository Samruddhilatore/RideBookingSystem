package model;

public class Driver extends User {
    private boolean isAvailable = true;

    public Driver(String id, String name, String location) {
        super(id, name, location);
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailability(boolean status) {
        this.isAvailable = status;
    }
}