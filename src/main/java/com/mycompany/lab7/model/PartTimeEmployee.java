package com.mycompany.lab7.model;

public class PartTimeEmployee extends Employee {

    private static final long serialVersionUID = 1L;

    private double hourlyRate;
    private double hoursWorkedPerMonth;

    public PartTimeEmployee(int id, String fullName, int age,
                            Department department, String position,
                            double hourlyRate, double hoursWorkedPerMonth) {

        super(id, fullName, age, department, position);

        this.hourlyRate = hourlyRate;
        this.hoursWorkedPerMonth = hoursWorkedPerMonth;
    }

    @Override
    public double calculateMonthlySalary() {
        return hourlyRate * hoursWorkedPerMonth;
    }

    @Override
    public String getEmployeeType() {
        return "Part-Time";
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorkedPerMonth() {
        return hoursWorkedPerMonth;
    }

    public void setHoursWorkedPerMonth(double hoursWorkedPerMonth) {
        this.hoursWorkedPerMonth = hoursWorkedPerMonth;
    }
}