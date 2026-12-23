public class encapsulation {
    private double balance;
    public void deposit(double amount){
        if(amount >0){
            balance = balance + amount;
            System.out.println("Amount deposited:" + amount);
        }else{
            System.out.println("Invalid deposite amount");
        }
    }
    public void withdraw(double amount){
        if(amount>0 && amount <= balance){
            balance = balance - amount;
            System.out.println("Amount withdraw:" + amount);
        }else{
            System.out.println("Insufficient balance");
        }
    }
    void displaybalance(){
        System.out.println("Current balance:" + balance);
    }
    public static void main(String[] args){
        encapsulation s1 = new encapsulation();
        s1.displaybalance();
        s1.deposit(5000);
        s1.displaybalance();
        s1.withdraw(2000);
        s1.displaybalance();

    }
}
