public class method4 {
    String name;
    static void displaycollage(){
        System.out.println("NGP IT");
    }
    void displayName(){
        System.out.println("Student name:" + name );
    }
     public static void main(String[] args) {
        method4.displaycollage();
        method4 s1 = new method4();
        s1.name = "pooja";
        s1.displayName();
         method4 s2 = new method4();
        s2.name = "vishal";
        s2.displayName();
    }
}

