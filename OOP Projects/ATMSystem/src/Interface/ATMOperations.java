package Interface;

public interface ATMOperations {

    boolean login(int accountNumber, int pin);

    void checkBalance();

    void deposit(double amount);

    void withdraw(double amount);

    void changePin(int newPin);

    void logout();
}