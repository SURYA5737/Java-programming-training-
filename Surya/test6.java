import java.util.Scanner;
public class test6{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
         System.out.print("Enter your number:");
         int number = sc.nextInt();
        if(number%4==0){
            System.out.println("it is Leap year");
        }else{
            System.out.println("it is not Leap year");
        }
        sc.close();
    }
}