import java.util.Scanner;
public class exception4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 5000;
        System.out.println("Enter withdrawal amount: ");
       int amount  = sc.nextInt();
       if(amount <= 0){
        throw new IllegalArgumentException("Invalid withdrawal");
       }
       if(amount >balance){
        throw new IllegalArgumentException("Insuffient balance");
       }
       balance = balance - amount;
       System.out.println("Remaining balance:" + balance);
       sc.close();
    }
}