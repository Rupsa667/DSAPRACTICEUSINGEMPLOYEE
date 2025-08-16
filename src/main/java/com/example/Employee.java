package com.example;

public class Employee {
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public void displayEmployee() {
        System.out.println("display item is:"+"ID: "+ id+" Name: " + name+" Salary: " + salary);
    }
}

