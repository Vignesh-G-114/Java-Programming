import java.util.*;
public class collection3 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        ArrayList<Double> salary = new ArrayList<>();
        System.out.println("Number of  salary : ");
        int n = sc.nextInt();
        double sal;
        for(int i=0;i<n;i++){
            sal = sc.nextDouble();
            salary.add(sal);
        }
        System.out.println("Employee salary : " + salary);
        System.out.println("Number of salary : " + salary.size());
        System.out.println(salary.contains(25000.0));
        sc.close();
    }
}
