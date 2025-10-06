package org.example;

import java.util.*;

public class EmployeeSortDemo {


    static class Employee {
        private int id;
        private String name;
        private double salary;

        public Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public double getSalary() { return salary; }

        @Override
        public String toString() {
            return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Nutan", 50000));
        employees.add(new Employee(102, "Amit", 75000));
        employees.add(new Employee(103, "Sneha", 60000));
        employees.add(new Employee(104, "Rohit", 45000));

        System.out.println("Before sorting:");
        employees.forEach(System.out::println);


        employees.sort(Comparator.comparingDouble(Employee::getSalary));

        System.out.println("\nAfter sorting by salary:");
        employees.forEach(System.out::println);
    }
}