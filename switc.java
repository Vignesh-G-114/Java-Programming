import java.util.Scanner;
public class switc {
   public static void main(String[] agrs){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a day number:");
    int day= sc.nextInt();
    switch(day){
      case 1 :
         System.out.println("Monday");
         break;
      case 2 :
         System.out.println("Tuesday");
         break;
      case 3 :
         System.out.println("Wednesday");
         break;
      case 4 :
         System.out.println("Thrusday");
         break;
      case 5 :
         System.out.println("Friday");
         break;
      default:
         System.out.println("Invalid day");
    }
   } 
}
