import java.util.*;
public class collection5 {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> salary = new ArrayList<>();
        System.out.println("Enter 5 salaries:");
        salary.add(sc.nextInt());
        salary.add(sc.nextInt());
        salary.add(sc.nextInt());
        salary.add(sc.nextInt());
        salary.add(sc.nextInt());
        System.out.println("The Employee salaries are:" + salary);
        System.out.println(salary.size());
        System.out.println(salary.contains(25000));
        salary.set(1,55000);
        System.out.println(salary);
     }
    
}
