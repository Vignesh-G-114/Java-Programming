public class pratice2 {
  
    static int add( int a,int b){
        return a+b;
    }
    static int sub(int a, int b) {
        return a-b;
    }
    static int mul(int a, int b, int c){
        return a*b*c;
    }
    static double div(double a,double b){
        return a/b; 
        
    }
    public static void main(String[] args) {
        System.out.println(add(225,4));
        System.out.println(sub(123,3));
        System.out.println(mul(10,10,100));
        System.out.println(div(50,6));
    }
}
