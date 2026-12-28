interface student{
    void Student();
}
interface employee{
    void Employee();
}
class person implements student,employee{
    public void Student(){
        System.out.println("The Student are studying");
    }
    public void Employee(){
        System.out.println("The employee are working");
    }
}
public class interface1 {
    public static void main(String[] args){
        person p = new person();
        p.Student();
        p.Employee();
    }
}
