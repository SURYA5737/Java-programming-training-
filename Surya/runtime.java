class AnimaL{
    void sound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends AnimaL{
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
class cat extends AnimaL{
    @Override
    void sound(){
        System.out.println("cat meows");
    }
}
public class runtime{
    public static void main(String[] args){
        Dog d = new Dog();
        cat c = new cat();
        d.sound();
        c.sound();
    }
}
