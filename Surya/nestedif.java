import java.util.Scanner;
public class nestedif{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark:");
        int mark = sc.nextInt();

        if(mark >= 40){
            System.out.println("Pass");
        
        if(mark >= 70){
            System.out.println("Distincton");
        }else{
            System.out.println("not a Distincton");
        }
    }else{
        System.out.println("Fail"); 
    }

        sc.close();    
        
    }
    
}
