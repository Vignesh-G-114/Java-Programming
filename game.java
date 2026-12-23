import java.util.*;
public class game {
    public static void main(String[] args) {
        Random r = new Random();
        int num=r.nextInt(10) + 1;
        System.out.println("Computer Selection:" + num);
    }
}
