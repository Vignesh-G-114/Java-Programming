public class constructor4 {
    String name ="Shahil";
    void display(){
        System.out.println(name);
    }
    void show(constructor4 s){
        s.display();
    }
    void callDisplay(){
        show(this);
    }
    public void main(String[] args){
        constructor4 s1= new constructor4();
        s1.callDisplay();
    }
}
