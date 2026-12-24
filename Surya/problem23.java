
class EmployeE {
    String employeeName;

    EmployeE(String name) {
        employeeName = name;
    }
    void calculateSalary() {
        System.out.println("Salary Calculation");
    }
}
class FullTimeEmployee extends EmployeE {
    double basicSalary, bonus;
    FullTimeEmployee(String name, double salary, double bonus) {
        super(name);
        basicSalary = salary;
        this.bonus = bonus;
    }
    @Override
    void calculateSalary() {
        double total = basicSalary + bonus;
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + total);
    }
}
class PartTimeEmployee extends EmployeE {
    double hoursWorked, hourlyRate;
    PartTimeEmployee(String name, double hours, double rate) {
        super(name);
        hoursWorked = hours;
        hourlyRate = rate;
    }
    @Override
    void calculateSalary() {
        double total = hoursWorked * hourlyRate;
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + total);
    }
}
class problem23 {
    public static void main(String[] args) {
        EmployeE e;
        e = new FullTimeEmployee("Arun", 30000, 5000);
        e.calculateSalary();
        e = new PartTimeEmployee("Priya", 80, 200);
        e.calculateSalary();
    }
}
