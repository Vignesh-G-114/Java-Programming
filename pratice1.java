public class pratice1 {
    String name;
    int roll;
    int mark;
    static void studentclass(){
        System.out.println("EEE");
    }
    void studentdetails(){
        System.out.println("Student name:" + name);
        System.out.println("Roll number:" + roll);
        System.out.println("Marks:" + mark);
    }
    public static void main(String[] args) {
        pratice1.studentclass();
        pratice1 s1 = new pratice1();
        s1.name="Pooja";
        s1.roll=101;
        s1.mark=96;
        s1.studentdetails();
        pratice1 s2 = new pratice1();
        s2.name="Vishal";
        s2.roll=102;
        s2.mark=96;
        s2.studentdetails();

    }
}


