
class EmployeE {
    void calculateBonus(double Salary) {
        System.out.println("Employee bonus");
    }
}

class ManageR extends EmployeE {
    @Override
    void calculateBonus(double Salary) {
        double bonus = Salary * 15 / 100;
        System.out.println("Salary: " + Salary);
        System.out.println("Manager Bonus: " + bonus);
    }
}

public class runtime4 {
    public static void main(String[] args) {
        ManageR a = new ManageR();
        a.calculateBonus(70000);
    }
}
