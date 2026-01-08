import java.util.Scanner;

public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Default user
        UserAccount account = new UserAccount("nandhini", "1234", 5000);
        TransactionHistory history = new TransactionHistory();
        ATMOperations ops = new ATMOperations(account, history);
        ATMMenu menu = new ATMMenu();

        System.out.print("Enter User ID: ");
        String uid = sc.next();

        System.out.print("Enter PIN: ");
        String pin = sc.next();

        if (uid.equals(account.getUserId()) && pin.equals(account.getPin())) {
            System.out.println("Login Successful!");
            menu.showMenu(ops, history, account);
        } else {
            System.out.println("Invalid credentials.");
        }
    }
}
