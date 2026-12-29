import java.util.*;
public class collection4 {
    public static void main(String[] args){
        ArrayList<Integer> salaries = new ArrayList<>();
        salaries.add(30000);
        salaries.add(40000);
        salaries.add(50000);
        salaries.add(60000);
        salaries.add(70000);

        System.out.println("The Employee salaries are:"  + salaries);
        System.out.println("The number of salaries are:" + salaries.size());
        System.out.println(salaries.contains(2500));
        salaries.set(1,45000);
        System.out.println(salaries);
    }
    
}
