abstract class Employee {
    private int empId;
    private String empName;
    private String designation;
    private double basicSalary;
    Employee(int empId, String empName, String designation, double basicSalary) {
        this.empId = empId;
        this.empName = empName;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }
    public int getEmpId() {
        return empId;
    }
    public String getEmpName() {
        return empName;
    }
    public String getDesignation() {
        return designation;
    }
    public double getBasicSalary() {
        return basicSalary;
    }
    abstract double hra();
    abstract double da();
    abstract double ta();
    double grossSalary() {
        return basicSalary + hra() + da() + ta();
    }
}
class Payslip extends Employee {
    Payslip(int empId, String empName, String designation, double basicSalary) {
        super(empId, empName, designation, basicSalary);
    }
    @Override
    double hra() {
        return getBasicSalary() * 0.20;
    }
    @Override
    double da() {
        return getBasicSalary() * 0.10;
    }
    @Override
    double ta() {
        return getBasicSalary() * 0.05;
    }
    void displayPayslip() {
        System.out.println("Employee ID   : " + getEmpId());
        System.out.println("Employee Name : " + getEmpName());
        System.out.println("Designation   : " + getDesignation());
        System.out.println("Basic Salary  : " + getBasicSalary());
        System.out.println("HRA           : " + hra());
        System.out.println("DA            : " + da());
        System.out.println("TA            : " + ta());
        System.out.println("Gross Salary  : " + grossSalary());
    }
}
public class payslip {
    public static void main(String[] args) {
        Payslip emp = new Payslip(
            1001,
            "Jothis",
            "Software Engineer",
            30000
        );
        emp.displayPayslip();
    }
}