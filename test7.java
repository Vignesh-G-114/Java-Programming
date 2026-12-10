import java.util.Scanner;
public class test7 {
   public static void main(String[] agrs){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number1:");
    int num1=sc.nextInt();
    System.out.print("Enter a number2:");
    int num2=sc.nextInt();
    if(num1>num2){
        System.out.println("number1 is larger");
    }else{
        System.out.println("number2 is larger");
    }
    sc.close();
   } 
}
