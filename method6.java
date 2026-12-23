class calculate{
    int add(int a, int b){
        return a + b;
    }
    double add(int a, int b, double c){
        return a + b + c;
    }
    double add(double a, int b){
        return a + b;
    }
    double add(int a, double b){
        return a + b;
    }
}
public class method6 {
    public static void main(String[] args){
        calculate c = new calculate();
        System.out.println(c.add(10,20));
        System.out.println(c.add(1,2,2.5));
        System.out.println(c.add(10.5,7));
        System.out.println(c.add(15,20.5));

        
    }
}
