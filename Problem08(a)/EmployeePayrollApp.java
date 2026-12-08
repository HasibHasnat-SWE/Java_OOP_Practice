class Employee {
    public String name;
    public int id;
    public String department;

    public Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    public double calculatePay() {
        return 0.0;
    }

    public void displaySummary() {
        System.out.println("ID: " + id
                + " | Name: " + name
                + " | Department: " + department
                + " | Pay: " + calculatePay());
    }
}

class FullTimeEmployee extends Employee {
    public double fixedSalary;

    public FullTimeEmployee(String name, int id, String department, double fixedSalary) {
        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }

    @Override
    public double calculatePay() {
        return fixedSalary;
    }
}

class PartTimeEmployee extends Employee {
    public double hourlyRate;
    public int hoursWorked;

    public PartTimeEmployee(String name, int id, String department, double hourlyRate, int hoursWorked) {
        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends Employee {
    public String projectName;
    public double contractAmount;

    public ContractEmployee(String name, int id, String department, String projectName, double contractAmount) {
        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculatePay() {
        return contractAmount;
    }

    @Override
    public void displaySummary() {
        System.out.println("ID: " + id
                + " | Name: " + name
                + " | Department: " + department
                + " | Project: " + projectName
                + " | Pay: " + calculatePay());
    }
}

public class EmployeePayrollApp {

    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee("Sadia", 101, "Engineering", 85000.0);
        Employee emp2 = new PartTimeEmployee("Rafi", 102, "Support", 25.0, 60);
        Employee emp3 = new ContractEmployee("Nabil", 103, "IT", "Portal Redesign", 4200.0);

        emp1.displaySummary();
        emp2.displaySummary();
        emp3.displaySummary();
    }
}