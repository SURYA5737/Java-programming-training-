public class genericmethod {
    public static <T> void display(T value){
        System.out.println("Value:" + value);
    }
    public static void main(String[] args){
        display(100);
        display("java");
        display(57.8);
        display('A');
    }
    
}
