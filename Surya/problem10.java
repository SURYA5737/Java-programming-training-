public class problem10 {
    static int subtract(int a,int b){
        return a-b;

    }

    static int multiply(int c,int d){
        return c*d;
    }

    static int divide(int e,int f){
        return e/f;
    }
    static int addition(int g, int h){
        return g+h;
    }
    public static void main(String[] args){
        System.out.println("Subtract:" + subtract(10,5));
        System.out.println("multiplication:" + multiply(10,5));
        System.out.println("division:"+ divide(10,5));
        System.out.println("addition:"+ addition(5,15));
    }     
}
