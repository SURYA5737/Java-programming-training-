abstract class ANIMAL{
    abstract void sound();
}
class WILDDOG extends ANIMAL{
    @Override
    void sound(){
        System.out.println("WILDDOG BARKS");
    }
}
class CHEETAH extends ANIMAL{
    @Override
    void sound(){
        System.out.println("CHEETAH MEWOS");
    }
}
public class ABSTRACT{
    public static void main(String[] args){
        WILDDOG D = new WILDDOG();
        CHEETAH C = new CHEETAH();
        D.sound();
        C.sound();
    }
}
