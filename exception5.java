import java.util.Scanner;
public class exception5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int price = 100 ;
        System.out.println("Product qunatity:" );
        int quantity = sc.nextInt();
        if(quantity <= 0){
           throw new IllegalArgumentException("Invaild ");
        }
        if(quantity > price){
            throw new IllegalArgumentException("insufficient price");
        }
        price = price * quantity;
        System.out.println("Price of quantity: " + price);
        sc.close();
    }
}
