class student{
    void display( int m1, int m2, int m3){
        int t = m1 + m2 + m3;
        System.out.println("Total mark:" + t);
        display(t);
    }
    void display(int t){
        System.out.println("Average:" + t/3);
    }
}
public class question1 {
    public static void main(String[] args) {
        student s = new student();
        s.display(90,92,93);
    }
}
