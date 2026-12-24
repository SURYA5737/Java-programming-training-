class VEHICLE{
    void horn(){
        System.out.println("Vehicle sound system");
    }
}
class car extends VEHICLE{
    @Override
    void horn(){
        System.out.println("car horn system");
    }
}
class bike extends VEHICLE{
    @Override
    void horn(){
        System.out.println("bike horn system");
    }
}
class bus extends VEHICLE{
    @Override
    void horn(){
        System.out.println("bus horn system");
    }
}
public class runtime3{
    public static void main(String[] args){
        car c = new car();
        bike b = new bike();
        bus d = new bus();
        c.horn();
        b.horn();
        d.horn(); 
    }
} 