import java.util.*;
class Employee implements Comparable<Employee> {
    int id;
    String name;
    int salary;
    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int compareTo(Employee s) {
        return this.salary - s.salary;
    }
}
public class problem30 {
    public static void main(String[] args) {
        ArrayList<Employee> employee = new ArrayList<>();
        employee.add(new Employee(101, "Abc", 85000));
        employee.add(new Employee(102, "Efg", 95000));
        employee.add(new Employee(103, "Hij", 97000));
        employee.add(new Employee(104, "Klm", 88000));
        Collections.sort(employee);
        System.out.println("Employee sorted by salary");
        for (Employee s : employee) {
            System.out.println(s.id + " " + s.name + " " + s.salary);
        }
    }
}
