import java.util.Scanner;
public class scanner {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the name:");
        String name=sc.nextLine();
        System.out.print("Enter your age:");
        int age=sc.nextInt();
        System.out.print("Enter the mark:");
        double mark=sc.nextDouble();
        System.out.println(name);
        System.out.println(age);
        System.out.println(mark);
        sc.close();
    }
}
