import java.util.Scanner;

public class ATM {
    private BankAccount userAccount;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.userAccount = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== ATM মেশিনে স্বাগতম ===");
        System.out.print("আপনার ৪ ডিজিটের PIN নম্বর দিন: ");
        String enteredPin = scanner.next();

        if (!userAccount.validatePin(enteredPin)) {
            System.out.println("❌ ভুল PIN! আবার চেষ্টা করুন।");
            return;
        }

        System.out.println("\nপিন সফলভাবে যাচাই করা হয়েছে!");

        boolean exit = false;
        while (!exit) {
            System.out.println("\n-----------------------------");
            System.out.println("১. ব্যালেন্স চেক (Check Balance)");
            System.out.println("২. টাকা জমা (Deposit)");
            System.out.println("৩. টাকা উত্তোলন (Withdraw)");
            System.out.println("৪. বের হয়ে যান (Exit)");
            System.out.print("আপনার পছন্দ নির্বাচন করুন (১-৪): ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("আপনার বর্তমান ব্যালেন্স: " + userAccount.getBalance() + " টাকা");
                    break;
                case 2:
                    System.out.print("জমা দেওয়ার পরিমাণ লিখুন: ");
                    double depositAmount = scanner.nextDouble();
                    userAccount.deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("উত্তোলনের পরিমাণ লিখুন: ");
                    double withdrawAmount = scanner.nextDouble();
                    userAccount.withdraw(withdrawAmount);
                    break;
                case 4:
                    System.out.println("আমাদের ATM সেবা ব্যবহার করার জন্য ধন্যবাদ!");
                    exit = true;
                    break;
                default:
                    System.out.println("❌ ভুল অপশন! অনুগ্রহ করে ১ থেকে ৪ এর মধ্যে বেছে নিন।");
            }
        }
    }
}