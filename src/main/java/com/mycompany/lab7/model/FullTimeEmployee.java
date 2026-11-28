package com.mycompany.lab7.model;

public class FullTimeEmployee extends Employee {

    private static final long serialVersionUID = 1L;

    private double basicSalary;
    private double monthlyBonus;

    public FullTimeEmployee(int id, String fullName, int age,
                            Department department, String position,
                            double basicSalary, double monthlyBonus) {

        super(id, fullName, age, department, position);

        this.basicSalary = basicSalary;
        this.monthlyBonus = monthlyBonus;
    }

    @Override
    public double calculateMonthlySalary() {
        return basicSalary + monthlyBonus;
    }

    @Override
    public String getEmployeeType() {
        return "Full-Time";
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double getMonthlyBonus() {
        return monthlyBonus;
    }

    public void setMonthlyBonus(double monthlyBonus) {
        this.monthlyBonus = monthlyBonus;
    }
}