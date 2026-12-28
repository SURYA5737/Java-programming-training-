import java.util.Scanner;
public class Exception9 {
    static void checkage(int age) throws java.lang.Exception{
        if(age < 18){
            throw new java.lang.Exception("Not eligible");
        }
        System.out.println("Eligible for regisitration");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age:");
        int age = sc.nextInt();
        try{
            checkage(age);
        }
        catch(java.lang.Exception e){
            System.out.println("Error");
        }
        sc.close();
    } 
    
}
