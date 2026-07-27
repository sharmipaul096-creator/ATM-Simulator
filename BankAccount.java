public class BankAccount {
    private String accountNumber;
    private String pin;
    private double balance;

    public BankAccount(String accountNumber, String pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = initialBalance;
    }

    public boolean validatePin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ " + amount + " টাকা সফলভাবে জমা হয়েছে।");
        } else {
            System.out.println("❌ সঠিক পরিমাণ টাকা লিখুন।");
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ " + amount + " টাকা উত্তোলন সফল হয়েছে।");
            return true;
        } else {
            System.out.println("❌ পর্যাপ্ত ব্যালেন্স নেই বা ভুল ইনপুট দিয়েছেন!");
            return false;
        }
    }
}

