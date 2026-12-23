public class constructor2 {
    String name;
    int age;
    String dept;
    constructor2(){
        name = "unknow";
        age = 0;
        dept = "not assign";
    }
    constructor2(String n){
        name = n;
        age = 10;
        dept = "CS";
    }
    constructor2(String n,int a){
        name = n;
        age = a;
        dept = "IT";
    }
    constructor2(String n,int a, String dep){
        name = n;
        age = a;
        dept = dep;

    }
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(dept);
    }
    public static void main(String[] args) {
        constructor2 s1 = new constructor2();
        constructor2 s2 = new constructor2("vicky");
        constructor2 s3 = new constructor2("saru", 18);
        constructor2 s4 = new constructor2("sriram", 18,"EEE");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
