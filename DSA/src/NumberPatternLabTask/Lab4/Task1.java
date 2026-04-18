package NumberPatternLabTask.Lab4;
class Payment{
    void PaymentProcessor(){
        System.out.println("Processing default payment.");
    }

    void PaymentProcessor(int amount){
        System.out.println("Processing payment of amount: " + amount);
    }

    void PaymentProcessor(int amount , String name){
        System.out.println("Processing pament of amount " + amount + " for " + name);
    }
}
public class Task1 {

    public static void main(String[] args) {
        Payment p1 = new Payment();
        p1.PaymentProcessor();
        p1.PaymentProcessor(100);
        p1.PaymentProcessor(100 , "hasnain");

    }
}
