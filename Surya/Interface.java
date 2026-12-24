interface GPS{
    void navigate();
}
interface MusicPlayer{
    void playMusic();
}
class Truck implements GPS,MusicPlayer{
    //implementing GPS method
    public void navigate(){
        System.out.println("GPS Navigation Started");
    }
    //implementing music player method
    public void playMusic(){
        System.out.println("Music started");
    }
}
public class Interface{
    public static void main(String[] args){
        Truck t = new Truck();
        t.navigate();
        t.playMusic();
    }
}