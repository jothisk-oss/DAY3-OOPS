class Payslip {
    int empId;
    String empName;
    String designation;
    double basicSalary;

    Payslip(int empId, String empName, String designation, double basicSalary) {
        this.empId = empId;
        this.empName = empName;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }
    double hra() {
        return basicSalary * 0.20;
    }
    double da() {
        return basicSalary * 0.10;
    }
    double ta() {
        return basicSalary * 0.05;
    }
    double grossSalary() {
        return basicSalary + hra() + da() + ta();
    }
    void displayPayslip() {
        System.out.println("Employee ID   : " + empId);
        System.out.println("Employee Name : " + empName);
        System.out.println("Designation   : " + designation);
        System.out.println("Basic Salary  : " + basicSalary);
        System.out.println("HRA           : " + hra());
        System.out.println("DA            : " + da());
        System.out.println("TA            : " + ta());
        System.out.println("Gross Salary  : " + grossSalary());
    }
}
public class BankPayslip {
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