import java.util.Scanner;
public class test9 {
  public static void main(String[] agrs){
    Scanner sc=new Scanner(System.in);
    System.out.print("enter a age:");
    int age = sc.nextInt();
    System.out.print("citizenship:");
    String citizenship=sc.next();
    if(age>=18){
        System.out.println("you are major");
        if(citizenship=="Indian"){
            System.out.println("eligible to vote");
        }else{
            System.out.println("not eligibe to vote");
        }
    }
    sc.close();
  }  
}
