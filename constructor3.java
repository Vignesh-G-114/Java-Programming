public class constructor3 {
    String name;
    int age;
    constructor3(String name, int age){
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args) {
        constructor3 s1 = new constructor3("pooja", 15);
        s1.display();
    }
}
