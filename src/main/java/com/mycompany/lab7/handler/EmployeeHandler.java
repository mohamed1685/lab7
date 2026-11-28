package com.mycompany.lab7.handler;

import com.mycompany.lab7.model.Department;
import com.mycompany.lab7.model.Employee;
import com.mycompany.lab7.model.FullTimeEmployee;
import com.mycompany.lab7.model.PartTimeEmployee;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import java.nio.file.Files;
import java.nio.file.Path;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeHandler {

    // Application data
    private ArrayList<Employee> employees;
    private HashMap<Integer, Department> departments;

    // Where application data will be stored
    private final Path dataFile;

    // Default constructor
    public EmployeeHandler() {
        this(Path.of("data", "ems-data.dat"));
    }

    // Allows a custom data file path (useful for testing)
    public EmployeeHandler(Path dataFile) {
        this.dataFile = dataFile;

        employees = new ArrayList<>();
        departments = new HashMap<>();

        loadData();
    }

    // =========================================================
    // EMPLOYEE OPERATIONS
    // =========================================================

    // Add a new employee
    public void addEmployee(Employee employee) {

        validateEmployee(employee);

        if (findEmployeeById(employee.getId()) != null) {
            throw new IllegalArgumentException(
                "An employee with this ID already exists."
            );
        }

        employees.add(employee);
        saveData();
    }

    // Update an existing employee
    public void updateEmployee(int oldId, Employee updatedEmployee) {

        int index = getEmployeeIndex(oldId);

        if (index == -1) {
            throw new IllegalArgumentException(
                "Employee not found."
            );
        }

        validateEmployee(updatedEmployee);

        // Allow keeping the same ID, but prevent duplicate IDs
        Employee existing = findEmployeeById(updatedEmployee.getId());

        if (existing != null && updatedEmployee.getId() != oldId) {
            throw new IllegalArgumentException(
                "Another employee already uses this ID."
            );
        }

        employees.set(index, updatedEmployee);
        saveData();
    }

    // Remove an employee by ID
    public boolean removeEmployee(int employeeId) {

        Employee employee = findEmployeeById(employeeId);

        if (employee == null) {
            return false;
        }

        employees.remove(employee);
        saveData();

        return true;
    }

    // Find an employee by ID
    public Employee findEmployeeById(int employeeId) {

        for (Employee employee : employees) {
            if (employee.getId() == employeeId) {
                return employee;
            }
        }

        return null;
    }

    // Return all employees
    public List<Employee> getAllEmployees() {
        return Collections.unmodifiableList(
            new ArrayList<>(employees)
        );
    }

    // Search employees by name (case-insensitive)
    public List<Employee> searchEmployeesByName(String name) {

        List<Employee> results = new ArrayList<>();

        if (name == null || name.isBlank()) {
            return results;
        }

        String query = name.trim().toLowerCase();

        for (Employee employee : employees) {
            if (employee.getFullName().toLowerCase().contains(query)) {
                results.add(employee);
            }
        }

        return results;
    }

    // Filter employees by department ID
    public List<Employee> getEmployeesByDepartment(int departmentId) {

        List<Employee> results = new ArrayList<>();

        Department department = departments.get(departmentId);

        if (department == null) {
            return results;
        }

        for (Employee employee : employees) {
            if (employee.getDepartment() == department) {
                results.add(employee);
            }
        }

        return results;
    }

    // =========================================================
    // DEPARTMENT OPERATIONS
    // =========================================================

    // Add a new department
    public void addDepartment(Department department) {

        validateDepartment(department);

        if (departments.containsKey(department.getId())) {
            throw new IllegalArgumentException(
                "A department with this ID already exists."
            );
        }

        if (departmentNameExists(department.getName())) {
            throw new IllegalArgumentException(
                "A department with this name already exists."
            );
        }

        departments.put(department.getId(), department);
        saveData();
    }

    // Rename an existing department
    public void updateDepartmentName(int departmentId, String newName) {

        Department department = findDepartmentById(departmentId);

        if (department == null) {
            throw new IllegalArgumentException(
                "Department not found."
            );
        }

        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException(
                "Department name cannot be empty."
            );
        }

        String normalizedName = newName.trim();

        for (Department other : departments.values()) {

            if (other != department &&
                other.getName().equalsIgnoreCase(normalizedName)) {

                throw new IllegalArgumentException(
                    "Another department already uses this name."
                );
            }
        }

        // Modify the existing object rather than replacing it.
        // Employees referencing this department remain connected to it.
        department.setName(normalizedName);

        saveData();
    }

    // Remove a department by ID
    public boolean removeDepartment(int departmentId) {

        Department department = findDepartmentById(departmentId);

        if (department == null) {
            return false;
        }

        // Prevent deletion if employees still reference this department
        for (Employee employee : employees) {

            if (employee.getDepartment() == department) {
                throw new IllegalStateException(
                    "Cannot delete this department because employees "
                    + "are still assigned to it."
                );
            }
        }

        departments.remove(departmentId);
        saveData();

        return true;
    }

    // Find a department by ID
    public Department findDepartmentById(int departmentId) {
        return departments.get(departmentId);
    }

    // Return all departments
    public List<Department> getAllDepartments() {

        List<Department> result =
            new ArrayList<>(departments.values());

        result.sort(Comparator.comparingInt(Department::getId));

        return Collections.unmodifiableList(result);
    }

    // Check whether a department name already exists
    private boolean departmentNameExists(String name) {

        for (Department department : departments.values()) {

            if (department.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }

        return false;
    }

    // =========================================================
    // VALIDATION
    // =========================================================

    private void validateEmployee(Employee employee) {

        if (employee == null) {
            throw new IllegalArgumentException(
                "Employee cannot be null."
            );
        }

        if (employee.getFullName() == null ||
            employee.getFullName().isBlank()) {

            throw new IllegalArgumentException(
                "Employee name cannot be empty."
            );
        }

        if (employee.getPosition() == null ||
            employee.getPosition().isBlank()) {

            throw new IllegalArgumentException(
                "Employee position cannot be empty."
            );
        }

        if (employee.getAge() <= 0) {
            throw new IllegalArgumentException(
                "Employee age must be positive."
            );
        }

        if (employee.getDepartment() == null) {
            throw new IllegalArgumentException(
                "Employee must belong to a department."
            );
        }

        // Ensure the employee references a department
        // actually managed by this handler.
        Department registeredDepartment =
            departments.get(employee.getDepartment().getId());

        if (registeredDepartment != employee.getDepartment()) {
            throw new IllegalArgumentException(
                "Employee must reference a registered department."
            );
        }

        if (employee instanceof FullTimeEmployee) {

            FullTimeEmployee fullTime =
                (FullTimeEmployee) employee;

            if (fullTime.getBasicSalary() < 0 ||
                fullTime.getMonthlyBonus() < 0) {

                throw new IllegalArgumentException(
                    "Salary and bonus cannot be negative."
                );
            }

        } else if (employee instanceof PartTimeEmployee) {

            PartTimeEmployee partTime =
                (PartTimeEmployee) employee;

            if (partTime.getHourlyRate() < 0 ||
                partTime.getHoursWorkedPerMonth() < 0) {

                throw new IllegalArgumentException(
                    "Hourly rate and working hours cannot be negative."
                );
            }
        }
    }

    private void validateDepartment(Department department) {

        if (department == null) {
            throw new IllegalArgumentException(
                "Department cannot be null."
            );
        }

        if (department.getName() == null ||
            department.getName().isBlank()) {

            throw new IllegalArgumentException(
                "Department name cannot be empty."
            );
        }

        department.setName(department.getName().trim());
    }

    private int getEmployeeIndex(int employeeId) {

        for (int i = 0; i < employees.size(); i++) {

            if (employees.get(i).getId() == employeeId) {
                return i;
            }
        }

        return -1;
    }

    // =========================================================
    // FILE SERIALIZATION
    // =========================================================

    // Save both collections as one object graph
    private void saveData() {

        try {
            Path parent = dataFile.getParent();

            if (parent != null) {
                Files.createDirectories(parent);
            }

            DataStore data = new DataStore(employees, departments);

            try (ObjectOutputStream output =
                     new ObjectOutputStream(
                         new FileOutputStream(dataFile.toFile())
                     )) {

                output.writeObject(data);
            }

        } catch (IOException e) {

            throw new IllegalStateException(
                "Failed to save application data: " + e.getMessage(),
                e
            );
        }
    }

    // Load data when the handler is constructed
    private void loadData() {

        // First launch: no file exists yet
        if (!Files.exists(dataFile)) {
            return;
        }

        try (ObjectInputStream input =
                 new ObjectInputStream(
                     new FileInputStream(dataFile.toFile())
                 )) {

            Object object = input.readObject();

            if (!(object instanceof DataStore)) {
                throw new IOException("Invalid data file format.");
            }

            DataStore data = (DataStore) object;

            employees = data.employees;
            departments = data.departments;

            if (employees == null || departments == null) {
                throw new IOException("Application data is incomplete.");
            }

        } catch (IOException | ClassNotFoundException e) {

            // Do not silently replace corrupted data with empty collections.
            throw new IllegalStateException(
                "Failed to load application data: " + e.getMessage(),
                e
            );
        }
    }

    // =========================================================
    // SERIALIZATION CONTAINER
    // =========================================================

    private static class DataStore implements Serializable {

        private static final long serialVersionUID = 1L;

        private final ArrayList<Employee> employees;
        private final HashMap<Integer, Department> departments;

        public DataStore(
            ArrayList<Employee> employees,
            HashMap<Integer, Department> departments
        ) {
            this.employees = new ArrayList<>(employees);
            this.departments = new HashMap<>(departments);
        }
    }
}