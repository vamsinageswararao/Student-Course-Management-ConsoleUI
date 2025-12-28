package com.airtibe.learntrack.entity;

public class Student extends Person{
    private final String batch;
    private boolean active;

    //Constructor overloading
    public Student(String firstName, String lastName, String batch) {
        super(firstName, lastName, null);
        this.batch = batch;
        this.active = true;
    }

    public Student(String firstName, String lastName, String email, String batch) {
        super(firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    @Override
    public String getDisplayName() {
        return "Student: " + firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "batch='" + batch + '\'' +
                ", active=" + active +
                ", id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public int getId() { return id; }
    public String getBatch() { return batch; }
    public boolean isActive() { return active; }

    public void setActive(boolean active) {
        this.active = active;
    }
}
