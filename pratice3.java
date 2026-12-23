public class pratice3 {
    String name;
    int accno;
    int balance;
    static void bankdetails(){

        System.out.println("Indian Bank");
    }
    void accountdetails(){
        System.out.println("Name:" + name);
        System.out.println("Account number:" + accno);
        System.out.println("Account Balance:" + balance);
    }
    public static void main(String[] args){
        pratice3.bankdetails();
        pratice3 a = new pratice3();
        a.name = "Sarukash";
        a.accno=12345678;
        a.balance=100001;
        a.accountdetails();
    }
}
