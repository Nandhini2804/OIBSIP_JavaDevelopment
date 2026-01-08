import java.util.Scanner;

public class ATMMenu {
    Scanner sc = new Scanner(System.in);

    public void showMenu(ATMOperations ops, TransactionHistory history, UserAccount account) {
        int choice;

        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    history.showHistory();
                    break;
                case 2:
                    System.out.print("Enter amount: ");
                    ops.withdraw(sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter amount: ");
                    ops.deposit(sc.nextDouble());
                    break;
                case 4:
                    System.out.print("Enter amount: ");
                    ops.transfer(sc.nextDouble());
                    break;
                case 5:
                    System.out.println("Thank you for using ATM.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

            System.out.println("Current Balance: " + account.getBalance());

        } while (choice != 5);
    }
}
