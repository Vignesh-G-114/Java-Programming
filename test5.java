import java.util.Scanner;
public class test5 {
    public static void main(String[] agrs){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num = sc.nextInt();
        if(num>=0){
            System.out.println("it is positive");
        }else{
            System.out.println("it is negative");
        }
        sc.close();
    }
}
