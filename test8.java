import java.util.Scanner;
public class test8 {
    public static void main(String[] agrs){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a:");
        int a=sc.nextInt();
        System.out.print("enter b:");
        int b=sc.nextInt();
        System.out.print("enter c:");
        int c=sc.nextInt();
        if(a>b&&a>c){
            System.out.println("a is larger");
        }    
        else if(b>a&&b>c)
                System.out.println("b is larger");
        else{
                System.out.println("c is larger");
        }
    }
}
