import java.util.Scanner;
public class Exception6 {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter balance:");
        int Balance = sc.nextInt();
        System.out.println("Enter withdrawl amount");
        int withdrawl = sc.nextInt();
       if(withdrawl > Balance || withdrawl <= 0 ){
        throw new IllegalArgumentException("Invalid input");
       }
       int Remainingbalance = Balance-withdrawl;
       System.out.println("the remaining balance is:" + Remainingbalance);
       sc.close();
    }
    
}
