public class ATMOperations {
    UserAccount account;
    TransactionHistory history;

    public ATMOperations(UserAccount account, TransactionHistory history) {
        this.account = account;
        this.history = history;
    }

    public void deposit(double amount) {
        account.setBalance(account.getBalance() + amount);
        history.addTransaction("Deposited: " + amount);
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount) {
        if (amount <= account.getBalance()) {
            account.setBalance(account.getBalance() - amount);
            history.addTransaction("Withdrawn: " + amount);
            System.out.println("Withdraw successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void transfer(double amount) {
        if (amount <= account.getBalance()) {
            account.setBalance(account.getBalance() - amount);
            history.addTransaction("Transferred: " + amount);
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}
