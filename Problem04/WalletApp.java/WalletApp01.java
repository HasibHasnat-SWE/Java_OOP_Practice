public class WalletApp01 {

    public static double deposit(double balance, double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return balance;
        }
        return balance + amount;
    }

    public static double withdraw(double balance, double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return balance;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance for withdrawal.");
            return balance;
        }
        return balance - amount;
    }

    public static void main(String[] args) {
        double balance_1 = 100.0;
        double balance_2 = 50.0;

        balance_1 = deposit(balance_1, 40.0);
        balance_1 = withdraw(balance_1, 25.0);

        balance_2 = deposit(balance_2, 75.0);
        balance_2 = withdraw(balance_2, 20.0);

        System.out.println("Wallet 1 final balance: " + balance_1);
        System.out.println("Wallet 2 final balance: " + balance_2);
    }
}