abstract class Employee {
    private int empId;
    private String empName;

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }
  
    public void setEmpName(String empName) {
        this.empName = empName;
    }

    abstract void CalculateSalary();

}
class FullTimeEmployee extends Employee {
   @Override
    void CalculateSalary() {
        double monthlySalary = 30*2000;
        System.out.println("Full time employee salary: "+ monthlySalary);

    }
}
class PartTimeEmployee extends Employee {
   @Override
    void CalculateSalary() {
        double hourlyRate = 20;
        double hoursWorked = 80; 
        double salary = hourlyRate * hoursWorked;
        System.out.println("Part time employee salary: "+salary);
        
    }
}
public class EmployeeTest {
    public static void main(String[] args) {
        Employee emp1 =new FullTimeEmployee();
        Employee emp2 =new PartTimeEmployee();
        emp1.CalculateSalary();
        emp2.CalculateSalary();
    }
}

