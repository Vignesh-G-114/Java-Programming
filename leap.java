import java.util.Scanner;
public class leap {
  public static void main(String[] agrs){
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter a year:");
    int year = sc.nextInt();
    if(year%4==0){
        System.out.println("Leap year");
    }else{
        System.out.println("Not a leap year");
    }
    sc.close();
  }
}
