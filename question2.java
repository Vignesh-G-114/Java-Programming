class vechile{
    void start(){
        System.out.println("vechiles are useful");
    }
}
class bike extends vechile{
    @Override
    void start(){
        System.out.println("bike needs a petrol");
    }
}
class car extends vechile{
    @Override
    void start(){
        System.out.println("car needs a diesel and gas");
    }
}
class bus extends vechile{
    @Override
    void start(){
        System.out.println("bus needs a diesel");
    }
}
public class question2{
    public static void main(String[] args) {
        bike b = new bike();
        car c = new car();
        bus b1 = new bus();
        b.start();
        c.start();
        b1.start();
    }
}
