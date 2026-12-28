public class exception1 {
    public static void main(String[] args) {
        int[] numbers = {10,20,30};
        try {
            int result = 10/5;
            System.out.println(result);
            System.out.println(numbers[2]);
        } catch (ArithmeticException e) {
            System.out.println("cannot divided");
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("invaild array index");
        }
        System.out.println("program completed");
    }
}
