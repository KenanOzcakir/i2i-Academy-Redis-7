package com.example;

// This is my simple "dummy" data class.
// Each Person just holds an id, a name and an age.
public class Person {

    private int id;
    private String name;
    private int age;

    // Empty constructor - Gson needs this when it rebuilds a Person from JSON
    public Person() {
    }

    // Constructor I use when creating new people in the loop
    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Getters and setters (standard stuff so Gson can read/write the fields)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // I override toString so printing a Person shows something readable
    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "', age=" + age + "}";
    }
}
