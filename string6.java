public class string6 {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("hello");
        sb.append("world");
        System.out.println(sb);
        sb.insert(2, "xx");
        System.out.println(sb);
        sb.delete(1,4);
        System.out.println(sb);
        sb.deleteCharAt(1);
        System.out.println(sb);
        sb.replace(4,9,"java");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        System.out.println(sb.capacity());
        System.out.println(sb.length());
        StringBuilder sb1=new StringBuilder("Jbva");
        sb1.setCharAt(1, 'a');
        System.out.println(sb1);
    }
}
