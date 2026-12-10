import java.util.Scanner;
public class age {
    public static void main(String[] agrs){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age:");
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("Eligible for vote");
        }else{
            System.out.println("Not Eligible for vote");
        }
        sc.close();
    }
}
