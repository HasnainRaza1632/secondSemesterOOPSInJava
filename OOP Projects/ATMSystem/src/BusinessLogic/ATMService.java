package BusinessLogic;

public class ATMService implements Interface.ATMOperations {

    // Fields
    private DataLayer.AccountRepository repository;
    private Model.Account currentAccount; // logged-in user

    // Constructor
    public ATMService() {}

    // Methods
    @Override
    public boolean login(int accountNumber, int pin) {}

    @Override
    public void checkBalance() {}

    @Override
    public void deposit(double amount) {}

    @Override
    public void withdraw(double amount) {}

    @Override
    public void changePin(int newPin) {}

    @Override
    public void logout() {}
}