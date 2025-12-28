package com.airtibe.learntrack.entity;

import com.airtibe.learntrack.util.IdGenerator;

public class Person {
    protected int id;
    protected String firstName;
    protected String lastName;
    protected String email;

    public Person() {}

    public Person(String firstName, String lastName, String email) {
        this.id = IdGenerator.getNextPersonId();
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getDisplayName() {
        return firstName + " " + lastName;
    }
}
