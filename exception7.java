import java.util.Scanner;
public class exception7{
    static void checkValid(int n1, int n2) throws ArithmeticException{
        if(n2==0){
            throw new ArithmeticException("Cannot be divide");
        }
        System.out.println("DIvide:" + n1/n2);
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number 1:");
        int n1 = input.nextInt();
        System.out.println("Enter a number 2:");
        int n2 = input.nextInt(); 
        try{
            checkValid(n1,n2);
        }catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        input.close();
    }
}

