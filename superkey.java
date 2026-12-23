class fruits{
    String name="Apple";
    int size =6;
}
class juice extends fruits{
    String name = "Mango ";
    int size =7;
    void display(){
        System.out.println(name);
        System.out.println(super.name);
        System.out.println(size);
        System.out.println(super.size);
    }
} 
public class superkey {
    public static void main(String[] args) {
        juice c = new juice();
        c.display();
    }
}
