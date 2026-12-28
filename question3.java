class employee{
    void display(double salary){
        System.out.println("Employee bonus");
    }
}
class manager extends employee{
    @Override
    void display(double salary){
        double bonus = salary*15/100;
        System.out.println("Salary:" + bonus);
        System.out.println("Manager bonus:" + bonus);
    }
}
public class question3 {
    public static void main(String[] args) {
        employee e = new employee();
        e.display(5000.25);

    }
}
