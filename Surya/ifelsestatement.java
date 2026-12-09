import java.util.Scanner;
public class ifelsestatement{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark:");
        int mark = sc.nextInt();

        if(mark >= 40){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }
        sc.close();    
        
    }
    
}
