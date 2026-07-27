import java.util.Scanner;

public class ATM {
    private BankAccount userAccount;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.userAccount = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Welcome to the ATM ===");
        System.out.print("Enter your 4-digit PIN.: ");
        String enteredPin = scanner.next();

        if (!userAccount.validatePin(enteredPin)) {
            System.out.println("❌ Incorrect PIN! Please try again.");
            return;
        }

        System.out.println("\nPIN successfully verified!");

        boolean exit = false;
        while (!exit) {
            System.out.println("\n-----------------------------");
            System.out.println("1.Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Select your choice (1-4): ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your current balance: " + userAccount.getBalance() + " Money");
                    break;
                case 2:
                    System.out.print("Enter the deposit amount:");
                    double depositAmount = scanner.nextDouble();
                    userAccount.deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter the withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    userAccount.withdraw(withdrawAmount);
                    break;
                case 4:
                    System.out.println("Thank you for using our ATM service!");
                    exit = true;
                    break;
                default:
                    System.out.println("❌ Invalid option! Please choose between 1 and 4.");
            }
        }
    }
}
