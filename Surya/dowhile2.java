import java.util.Scanner;
public class dowhile2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("--Menu--");
            System.out.println("1.home");
            System.out.println("2.profile");
            System.out.println("3.setting");
            System.out.println("4.Exit");

            choice = sc.nextInt();
        }while(choice!=0);
        System.out.println("Program exited");
        sc.close();
        
    }
}