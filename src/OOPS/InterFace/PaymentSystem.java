package OOPS.InterFace;

interface Payment{
    public void pay(double amount);
    public void refund(double amount);
    public void showPaymentDetails();
    
}

class CreditCardPayment implements Payment{
    
    public String cardHolderName;
    public long cardNumber;
    public String bankName;

    //Methods
    public void pay(double amount){
        System.out.print("You pay " + amount + " using Credit card method");
    }

    public void refund(double amount){
        System.out.print("Refund request amount: " + amount + " Using Credit Card method");
    }

    public void showPaymentDetails(){
        System.out.println("Card Holder Name: " + this.cardHolderName + "\nCard Number: " + this.cardNumber + "\nBank Name: " + this.bankName);
    }
}

class PayPalPayment implements Payment{

    public String email;
    public String userName;
    public double balance;

    //Methods
    public void pay(double amount){
        System.out.print("You pay " + amount + " using PayPal Payment method");
    }

    public void refund(double amount){
        System.out.print("Refund request amount: " + amount + " Using PayPal Payment method");
    }

    public void showPaymentDetails(){
        System.out.println("Username: " + this.userName + "\nEmail: " + this.email + "\nBalance: " + this.balance);
    }
}

class CashPayment implements Payment{

    public String receiverName;
    public String paymentLocation;

    //Methods
    public void pay(double amount){
        System.out.println("You pay " + amount + " using Cash Payment method");
    }

    public void refund(double amount){
        System.out.println("Refund request amount: " + amount + " Using Cash Payment method");
    }

    public void showPaymentDetails(){
        System.out.println("Name: " + this.receiverName + "\nPayment Location: " + paymentLocation);
    }
}
public class PaymentSystem {
    public static void main(String[] args) {
        
        CashPayment cash = new CashPayment();
        Payment p1 = cash;

        cash.receiverName = "Hasnain";
        cash.paymentLocation = "Karachi";

        p1.showPaymentDetails();
        p1.pay(500);
        p1.refund(200);

    }
}
