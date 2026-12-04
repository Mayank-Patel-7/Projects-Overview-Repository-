package com.example.mayank;

public class Student {
    int roll;
    String name;
    String department;
    double percentage;

    public Student(){}

    public Student(int roll, String name, String department, double percentage) {
        this.roll = roll;
        this.name = name;
        this.department = department;
        this.percentage = percentage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll){
        this.roll=roll;
    }
}
