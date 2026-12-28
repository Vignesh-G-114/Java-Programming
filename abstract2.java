abstract class vehicle{
    String brand;
    void start(){
        System.out.println("Vehicle started");
    }
    abstract void fueltype();
}
class car extends vehicle{
    void fueltype(){
        System.out.println("Gas");
    }
}
class bike extends vehicle{
    void fueltype(){
        System.out.println("Petrol");
    }
}
public class abstract2 {
    public static void main(String[] args){
        car s = new car(); 
        bike b = new bike();   
        s.fueltype();
        b.fueltype();
    }
}
