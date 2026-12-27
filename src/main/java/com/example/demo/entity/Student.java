package com.example.demo.entity;

import jakarta.persistence.*;


@Entity
@Table(name="student")
public class Student {
    @Id
    private long id;
    private int roll;
    private String name;
    private String email;
    private int age;
    private String subject;
    private Boolean deleted;

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }
    public String getEmail() {
        return email;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }



    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}

