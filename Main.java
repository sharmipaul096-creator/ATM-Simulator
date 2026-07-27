public class Main {
    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount("123456789", "1234", 5000.0);
        ATM atm = new ATM(myAccount);
        atm.start();
    }
}