package EmployeeManagementSystem;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[] {
                new Manager("Alice Wonderkin", 101, 80000, 4.5, 5),
                new Developer("Bob Poppins", 102, 70000, 10),
                new Manager("Carol Songs", 103, 85000, 4.8, 3.8),
                new Developer("Dave Chapelle", 104, 72000, 8),
                new Manager("Aaron Aikins", 105, 80000, 4.5, 5),
                new Developer("Christiana Delawomphere", 106, 14500, 10),
                new Manager("Doug Mason", 107, 14450, 4.8, 3.8),
                new Developer("Audrey Razouk", 108, 25585, 21),
                new Manager("Aaron Aikins", 109, 25560, 4.5, 1.9),
                new Developer("Christiana Delawomphere", 110, 70000, 10),
                new Manager("Doug Mason", 111, 12000, 4.8, 3.8),
                new Developer("Audrey Razouk", 112, 72000, 8)
        };

        for (Employee employee : employees) {
            double bonus = employee.calculateBonus();
            System.out.println("Employee: " + employee.getName() + ", Bonus: $" + bonus);
        }
    }
}
