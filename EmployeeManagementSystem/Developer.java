package EmployeeManagementSystem;

public class Developer extends Employee{

    private final int completedProjects;

    public Developer(String name, int ID, double salary, int completedProjects) {
        super(name, ID, salary);
        this.completedProjects = completedProjects;
    }

    //Calculating a 5% bonus based on the Number of Completed Projects
    @Override
    public double calculateBonus(){
        return getSalary() * completedProjects * 0.05;
    }
}
