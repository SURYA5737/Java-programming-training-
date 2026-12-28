import java.util.Scanner;
public class Exception8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the quantity : " );
        int QUANTITY= sc.nextInt();
        if(QUANTITY <= 0){
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        int PRICE = 100;
        double finalprice = QUANTITY * PRICE;
        System.out.println("Final Price: " + finalprice);
        sc.close();
    }
}