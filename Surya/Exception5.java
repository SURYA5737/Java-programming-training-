import java.util.Scanner;
public class Exception5 {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter  your age:");
        int age = sc.nextInt();

        if(age < 18){
            throw new IllegalArgumentException("Not eligible to vote");
        }
        System.out.println("eligible to vote");
        sc.close();
    }
    
}
