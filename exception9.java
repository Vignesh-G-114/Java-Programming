import java.util.Scanner;
class InvalidMarkException extends Exception{
    InvalidMarkException(String message){
        super(message);
    }
}
public class exception9 {
    static void checkmark(int mark) throws InvalidMarkException{
        if(mark<0||mark>100){
            throw new InvalidMarkException("Mark should be 0 to 100");
        }
        if(mark>35){
            System.out.println("Student pass");
        }else{
        System.out.println("Student fail");}
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the mark:");
        int mark = sc.nextInt();
        try{
            checkmark(mark);
        }catch(InvalidMarkException e){
             System.out.println(e.getMessage());
        }
        sc.close();
    }
}
