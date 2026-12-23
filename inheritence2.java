class college{
    void display(){
        System.out.println("NGP IT");
    }
}
class Student extends college{
    void details(){
        System.out.println("xyzzz");
    }
}
class faculty extends college{
    void disstudent() {
        System.out.println("ABCCC");
    }
}
public class inheritence2 {
    public static void main(String[] args) {
        Student s = new Student();
        faculty f = new faculty();
        s.details();
        f.disstudent();
    }
}
