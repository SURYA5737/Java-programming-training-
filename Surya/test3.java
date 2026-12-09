import java.util.Scanner;
public class test3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
         System.out.print("Enter your number:");
         int number = sc.nextInt();
        if(number >= 0){
            System.out.println("it is positive");
        }else{
            System.out.println("it is negative");
        }
        sc.close();
    }
}