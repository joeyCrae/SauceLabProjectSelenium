package EmployeeManagementSystem;

public class Manager extends Employee{

    private final double projectPlanningSkillLevel;
    private final double conflictResolutionSkillLevel;

    public Manager(String name, int ID, double salary, double conflictResolutionSkillLevel, double projectPlanningSkillLevel) {
        super(name, ID, salary);
        this.projectPlanningSkillLevel = projectPlanningSkillLevel;
        this.conflictResolutionSkillLevel = conflictResolutionSkillLevel;
    }


    //Calculating a 15% bonus based on the sum of the Project Planning Skill Level and Conflict Resolution Skill Level
    @Override
    public double calculateBonus(){
        return getSalary()*(projectPlanningSkillLevel + conflictResolutionSkillLevel) * 0.15;
    }
}
