public class methodoverload {
    static int subtract(int a,int b){
        return a-b;

    }

    static int multiply(int a,int b,int c){
        return a*b*c;
    }

    static int divide(int d,int e){
        return d/e;
    }

    public static void main(String[] args){
        System.out.println(subtract(10,5));
         System.out.println(multiply(10,5,15));
          System.out.println(divide(10,5));
    } 
    
}
