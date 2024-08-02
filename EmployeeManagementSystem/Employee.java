package EmployeeManagementSystem;

public class Employee {

    private String name;
    private int ID;
    private double salary;


    public Employee(String name, int ID, double salary){
        this.name = name;
        this.ID = ID;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    //Calculate bonus to be overridden by manager and developer classes
    public double calculateBonus(){
        return 0.0;
    }
}
