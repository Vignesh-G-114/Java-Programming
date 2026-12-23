class Employee {
   private int salary = 30000;
   int age = 20;
   protected String dept = "IT";
   public String name = "Sarukash";
   public void displaydetails(){
     System.out.println(salary);
     System.out.println(age);
     System.out.println(dept);
     System.out.println(name);
   } 
}
public class modifier{
    public static void main(String[] args) {
        Employee e = new Employee();
        e.displaydetails();
        System.out.println("Name:" + e.name);
        System.out.println("Age:" + e.age);
        System.out.println("Department:" + e.dept);
    }
}
