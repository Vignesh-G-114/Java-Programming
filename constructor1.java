public class constructor1 {
    String name;
    int age;
    constructor1(String n, int a){
        name = n;
        age = a;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args){
        constructor1 s1 = new constructor1("Abc",10);
        constructor1 s2 = new constructor1("dfg",24);
        s1.display();
        s2.display();
    }
}
