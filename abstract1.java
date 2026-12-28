abstract class vechile{
    void start(){
        System.out.println("vechiles are starting");
    }
}
class car extends vechile{
    void drive(){
        System.out.println("Car are moving");
    }
}
public class abstract1 {
    public static void main(String[] args){
        car c = new car();
        c.start();
        c.drive();
    } 
}
