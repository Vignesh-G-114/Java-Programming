import java.util.Scanner;
public class conditional {
   public static void main(String[] agrs){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your mark:");
    int mark = sc.nextInt();
    String result = (mark%4==0)? "even":"odd";
    System.out.println(result);
   } 
}
