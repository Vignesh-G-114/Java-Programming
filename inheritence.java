class employee{
    int emp_id = 101;
    String name = "Sakthi";
    int salary = 10000;
    void displayemployee(){
        System.out.println("Name:" + name);
        System.out.println("ID:" + emp_id);
        System.out.println("Salary:" + salary);
    }
}
class developer extends employee{

}
class manager extends employee{

}
public class inheritence {
    public static void main(String[] args) {
        developer d = new developer();
        manager m = new manager();
        d.displayemployee();
        m.displayemployee();
    }
}
