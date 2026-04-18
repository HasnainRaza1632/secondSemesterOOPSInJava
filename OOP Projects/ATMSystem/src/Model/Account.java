package Model;
public class Account {

    //Fields
    protected int accountNumber;
    protected String accountName;
    protected int Pin;
    protected double balance;

    //Construtors
    Account(int accountNumber , String accountName , int pin , double balance){
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.Pin = pin;
    }

    //Setter
    public void setAccountNumber(int accountNumber){this.accountNumber = accountNumber;}
    public void setAccountName(String accountName){this.accountName = accountName;}
    public void setPin(int pin){this.Pin = pin;}
    public void setBalance(double balance){this.balance = balance;};

    //Getter
    public int getAccountNumber(){return accountNumber;}
    public String getAccountName(){return accountName;}
    public int getPin(){return this.Pin;}
    public double getBalance(){return this.balance;}

    //Methods
    public boolean validatePin(int pin){
        if(pin == this.Pin){
            return true;
        }
        return false;
    }

    public void deposit(double depositeAmount){
        balance += depositeAmount;
    }

    public boolean withdraw(double withdrawlAmount){
        if ((withdrawlAmount%500) == 0) {
            if(withdrawlAmount <= 25000){
                balance -= withdrawlAmount;
                return true;
            }
        }
        return false;
    }

}
