import java.util.Scanner;
public class Exception10 {
    static void checkValid(int A, int B) throws ArithmeticException {
        if (B == 0) {
            throw new ArithmeticException("Error: cannot divide by zero");
        }
        System.out.println("Divide: " + (A / B));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number1:");
        int A = sc.nextInt();
        System.out.println("Enter number2:");
        int B = sc.nextInt();
        try {
            checkValid(A, B);
        } catch (ArithmeticException a) {
            System.out.println(a.getMessage());
        }
        sc.close();
    }
}