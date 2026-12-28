import java.util.Scanner;
public class Exception7 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your password:");
    String password = sc.nextLine();
    if(password.length() <= 8){
        throw new IllegalArgumentException("error: the password must contain atleast 8 characters");
    }
    System.out.println("The password is accepted");
    sc.close();
    
}
}