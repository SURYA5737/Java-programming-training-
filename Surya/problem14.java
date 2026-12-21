 class problem14 {
    String employeename;
    int salary;
    String company;
    void displayEmployeename(){
        System.out.println("employee name:" + employeename);
    }
    void displaySalary(){
        System.out.println("Salary:" +salary);
    }
    void displayCompany(){
        System.out.println("Company:" +company);
    }

    public static void main(String[] args){
        problem14 e1 = new problem14();
        e1.employeename = "doom";
        e1.displayEmployeename();
        e1.salary = 500000;
        e1.displaySalary();
        e1.company = "Marvel";
        e1.displayCompany();
    }
    
}
