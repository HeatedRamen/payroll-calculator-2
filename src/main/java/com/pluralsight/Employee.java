package com.pluralsight;

public class Employee {
    private int employeeID;
    private String name;
    private double hoursWorked;
    private double payRate;

    Employee(int id, String name, double hoursWorked, double payRate){
        this.employeeID = id;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }
    public int getEmployeeID() {
        return employeeID;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setPayRate(double payRate) {
        this.payRate = payRate;
    }
    public double getPayRate() {
        return payRate;
    }

    public double getGrossPay(){
        return (this.payRate * this.hoursWorked);
    }

    @Override
    public String toString() {
        return "Employee ID: " + employeeID +
                " Name: " + name  +
                " Pay Rate: " + payRate +
                " Hours Worked: " + hoursWorked +
                " Gross Pay: " + getGrossPay();
    }
}
