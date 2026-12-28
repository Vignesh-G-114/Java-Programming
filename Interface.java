interface gps{
    void nevigate();
}
interface musicplayer{
    void playmusic();
}
class car implements gps,musicplayer{
    public void nevigate(){
        System.out.println("GPS nevigation started");
    }
    public void playmusic(){
        System.out.println("Musicplayer Started");
    }
}
public class Interface {
    public static void main(String[] args) {
        car c = new car();
        c.nevigate();
        c.playmusic();
    }
}
