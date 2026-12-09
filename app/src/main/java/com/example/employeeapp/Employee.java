package com.example.employeeapp;

import java.io.Serializable;

public class Employee implements Serializable {
    private final String name;
    private final int age;
    private final int salary;

    public Employee(String name, int age, int salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public int getSalary() { return salary; }
}
