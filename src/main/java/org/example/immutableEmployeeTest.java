package org.example;

public class immutableEmployeeTest {

    // Static nested class Employee
    public static final class Employee {
        private final int id;
        private final String name;
        private final double salary;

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

        // "with" method to create new instance with updated salary
        public Employee withUpdatedSalary(double newSalary) {
            return new Employee(this.id, this.name, newSalary);
        }
    }

    // Main method
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Nutan", 50000);

        System.out.println("Original Employee: " + e1);

        Employee e2 = e1.withUpdatedSalary(60000);

        System.out.println("After Salary Update (new object): " + e2);
        System.out.println("Original Employee still unchanged: " + e1);
    }
}