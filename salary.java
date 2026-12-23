import java.util.Scanner;
public class salary {
   static int[] salary = new int[100];
   static int count = 0;
   static void empname(String name){
    System.out.println("Employee name:" + name);
   } 
   static void salary(int s){
    salary[count]=s;
    count++;
    System.out.println("Salary" + s);
   }
   static void highestsalary(){
    if(count==0){
        System.out.println("no salary entered");
    }
    int max = salary[0];
    for(int i = 0;i<count;i++){
        if(max>salary[i]){
            max=salary[i];
        }
    }
    System.out.println("Highest salary:" + max);
   }
   public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter number of employees:");
       int n=sc.nextInt();
       for(int i=0;i<n;i++){
        System.out.println("enter name:");
        String name = sc.nextLine();
        
       }
   }
}
