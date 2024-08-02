package EmployeeManagementSystem;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[] {
                new Manager("Alice", 101, 80000, 4.5, 5),
                new Developer("Bob", 102, 70000, 10),
                new Manager("Carol", 103, 85000, 4.8, 3.8),
                new Developer("Dave", 104, 72000, 8)
        };

        for (Employee employee : employees) {
            double bonus = employee.calculateBonus();
            System.out.println("Employee: " + employee.getName() + ", Bonus: $" + bonus);
        }
    }
}
