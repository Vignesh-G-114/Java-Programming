import java.util.*;
public class collection4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        LinkedList<String> movie = new LinkedList<>();
        System.out.println("Number of movies : ");
        int n = sc.nextInt();
        String movies;
        for(int i = 0;i<n;i++){
            movies = sc.next();
            movie.add(movies);
        }
       System.out.println("Movies : " + movie);
       movie.addFirst("love");
       movie.addLast("Leo");
       System.out.println(movie);
       System.out.println(movie.peek());
       System.out.println(movie.poll());
       System.out.println(movie);
       movie.remove(2);
       System.out.println(movie);
       System.out.println(movie.size()); 
    }
}
