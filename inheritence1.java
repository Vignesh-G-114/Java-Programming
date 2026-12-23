class fruit{
    void display(){
        System.out.println("I like fruits");
    }
}
class juice extends fruit{
    void drink(){
        System.out.println("Juice made upto fruits");
    }
}
class icecream extends juice{
    void eat(){
        System.out.println("It is nice");
    }
}
public class inheritence1{
    public static void main(String[] args) {
        icecream i = new icecream();
        i.display();
        i.drink();
        i.eat();
    }
}
