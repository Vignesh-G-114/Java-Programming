import java.util.Scanner;
public class test6 {
  public static void main(String[] agrs){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number:");
    int num = sc.nextInt();
    if(num%2==0){
        System.out.println("it is even");
    }else{
        System.out.println("it is odd");
    }
    sc.close();
  }  
}
