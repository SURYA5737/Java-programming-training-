interface STUdent{
    void studying();
}
interface EMPloyee{
    void working();
}
class PERson implements STUdent,EMPloyee{
    public void studying(){
        System.out.println("student is studying");
    }
    public void working(){
        System.out.println("employee is working");
    }
}
public class Interface2{
    public static void main(String[] args){
        PERson z = new PERson();
        z.studying();
        z.working();
    }
}