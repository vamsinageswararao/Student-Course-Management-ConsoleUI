package com.airtibe.learntrack.entity;

public class Trainer extends Person{
    private String specialization;
    private int yearsOfExperience;

    public Trainer(String firstName, String lastName, String email,String specialization,int yearsOfExperience) {
        super(firstName, lastName, email);
        this.specialization = specialization;
        this.yearsOfExperience = yearsOfExperience;
    }
}
