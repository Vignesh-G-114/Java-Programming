class Animal{
    void sound(){
        System.out.println("animal makes a sound");
    }
}
class dog extends Animal{
    @Override
    void sound(){
        System.out.println("dog barks");
    }
}
class cat extends Animal{
    @Override
    void sound(){
        System.out.println("cat meow");
    }
}
public class overriding {
  public static void main(String[] args){
    dog d = new dog();
    cat c = new cat();
    d.sound();
    c.sound();
  }  
}
