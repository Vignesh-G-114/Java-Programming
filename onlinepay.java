abstract class payment{
    String mode;
    int amt;
    payment(String mode, int amt){
        this.mode = mode;
        this.amt = amt;
    }
    abstract void pay1();
}
class upipayment extends payment{
    upipayment(){
        super("UPI",10001);
    }
    @Override
    void pay1(){
        System.out.println("The payment mode is " + mode +", the amount is " + amt);
    }
}
class credictcard extends payment{
    credictcard(){
        super("card",20001);
    }
    @Override
    void pay1(){
        System.out.println("The payment mode is " + mode + ", the amount is " + amt);
    }
}
class netbanking extends payment{
    netbanking(){
        super("net",30001);
    }
    @Override
    void pay1(){
        System.out.println("The payment mode is " + mode + ", the amount is" + amt);
    }
}
public class onlinepay {
    public static void main(String[] args){
        payment p = new upipayment();
        payment c = new credictcard();
        payment n = new netbanking();
        p.pay1();
        c.pay1();
        n.pay1();
    }
}
