import java.util.Scanner;
public class exception6{
    static void checkage(int age) throws Exception{
        if(age<18){
            throw new Exception("not eligible");
        }
        System.out.println("Eligible for registation");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ente age:");
        int age = sc.nextInt();
        try{
            checkage(age);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}