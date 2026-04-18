package DataLayer;
import java.util.List;

public class AccountRepository {

    // Field
    private List<Model.Account> accounts;

    // Constructor
    public AccountRepository() {}

    // Methods
    public void addAccount(Model.Account account) {}

    public Model.Account findAccount(int accountNumber) {}

    public Model.Account validateLogin(int accountNumber, int pin) {}

    public void updateAccount(Model.Account account) {}
}