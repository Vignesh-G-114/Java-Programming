public class method5 {
    static void change(int x){
        x=20;
        System.out.println("inside method:" + x);
    }
    public static void main(String[] args) {
        int a=10;
        System.out.println("before method:" + a);
        change(a);
        System.out.println("after method:" + a);
    }
}

