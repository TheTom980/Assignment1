package org.example;

public class DriverClass {
    public static void main(String[] args) {

        org.example.Course c1 = new org.example.Course();
        System.out.println("Blank course: " + c1);

        c1.setId(101);
        c1.setName("Data Structures");
        c1.setCode("CS201");
        System.out.println("Course 1:  " + c1);

        org.example.Course c2 = new org.example.Course(202, "Intro to Java", "CS101");
        System.out.println("Course 2:     " + c2);

        c2.setId(303);
        c2.setName("Algorithms");
        c2.setCode("CS301");
        System.out.println("Updated c2 -> ID: " + c2.getId()
                + ", Name: " + c2.getName()
                + ", Code: " + c2.getCode());
    }
}