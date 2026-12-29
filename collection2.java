import java.util.*;
public class collection2 {
    public static void main(String[] args){
        List<String> shopping = new ArrayList<>();
        shopping.add("Cake");
        shopping.add("Sweets");
        shopping.add("Chocolate");
        shopping.add("Icecream");
        shopping.add("Juice");
        shopping.add("Pups");
        System.out.println("Shopping List : " + shopping);
        shopping.set(2,"Sugar");
        
        System.out.println(shopping.contains("Juice"));
        shopping.remove(4);
        System.out.println(shopping);
        System.out.println(shopping.contains("Juice"));
    }
}
