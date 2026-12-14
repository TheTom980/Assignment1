package org.example;

public class Course {
    private int id;
    private String name;
    private String code;

    // Default constructor
    public Course() {
        this.id = 0;
        this.name = "";
        this.code = "";
    }

    // Overloaded constructor
    public Course(int id, String name, String code) {
        this.id = id;
        this.name = name;
        this.code = code;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return "Course {id=" + id + ", name='" + name + "', code='" + code + "'}";
    }
}