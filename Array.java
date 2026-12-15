import java.util.Arrays;
public class Array {
    public static void main(String[] args){
        int[] a=new int[3];
        a[0]=19;
        a[1]=16;
        a[2]=14;
        System.out.println("method1:");
        for(int i=0;i<a.length;i++){
            System.out.println(Arrays.toString(a));
        }
        int[] b = new int[3];
        b[0]=1;
        b[1]=2;
        b[2]=3;
        System.out.println("method2:");
        for(int i=0;i<b.length;i++){
            System.out.println(Arrays.toString(b));
        }
    }
}
