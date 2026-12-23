class Student{
    String name;
}
public class passvalue{
    static void changename(Student s){
        s.name = "MSD";
    }
    public static void main(String[] args){
        Student s1 = new Student();
        s1.name = "VK";
        System.out.println("before:" +s1.name);
        changename(s1);
        System.out.println("After:" + s1.name);
    }
}
