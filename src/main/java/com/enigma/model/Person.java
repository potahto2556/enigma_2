
package com.enigma.model;

import java.util.Objects;

public class Person {

    private String name;
    private int age;
    private String gender;

    public Person(String name, int age, String gender) {
        setName(name);
        setAge(age);
        setGender(gender);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public void setName(String name) {
        Objects.requireNonNull(name, "Name cannot be null");

        if (name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.name = name.trim();
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }

        this.age = age;
    }

    public void setGender(String gender) {
        Objects.requireNonNull(gender, "Gender cannot be null");

        if (gender.isBlank()) {
            throw new IllegalArgumentException("Gender cannot be empty");
        }

        this.gender = gender.trim();
    }
}
