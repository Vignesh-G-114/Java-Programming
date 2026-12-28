public class exception2 {
    public static void main(String[] args) {
        int totalamount = 5000;
        int quantity = 1;
        try {
            System.out.println("Order process Started");
            try {
                int priceperItem = totalamount/quantity;
                System.out.println("Price for item :" + priceperItem);
            } catch (ArithmeticException e) {
                System.out.println("Error: Quantity cannot zero");
            }
            System.out.println("Order details checked");
            int[] orderIds = {111,112,113};
            System.out.println(orderIds[4]);
        } catch (Exception e) {
            System.out.println("Error : unable to process");
        }
        System.out.println("Application completed");
    }
}
