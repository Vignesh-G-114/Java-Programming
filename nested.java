import java.util.Scanner;
public class nested {
   public static void main(String[] agrs){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your mark:");
    int mark = sc.nextInt();
    if(mark>=35){
        System.out.println("pass");
        if(mark>=75){
            System.out.println("Distinction");
        }else{
            System.out.println("not distinction");
        }
    }else{
        System.out.println("Fail");
    }
    sc.close();

   } 
}
