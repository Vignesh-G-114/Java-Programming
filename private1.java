class Student {
    private int marks = 95;
    public void displaymarks(){
        System.out.println("Student mark:" + marks);
    }
}
public class private1{  
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.displaymarks();
    }
}
