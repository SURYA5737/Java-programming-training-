import java.util.Scanner;
public class scanner1 {
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter your name:");
         String name = sc.nextLine();


         System.out.print("Enter your faviourte colour:");
         String colour = sc.nextLine();

        System.out.print("Enter your number:");
         int number = sc.nextInt();

         System.out.println(name);
          System.out.println(colour);
           System.out.println(number);
    }    
}
