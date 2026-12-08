class Wallet {
    private double balance;

    public Wallet(double balance) {
        this.balance = Math.max(0.0, balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > this.balance) {
            System.out.println("Insufficient balance.");
            return;
        }
        this.balance -= amount;
    }

    public double getBalance() {
        return this.balance;
    }
}

public class WalletApp02 {

    public static void main(String[] args) {
        Wallet wallet1 = new Wallet(100.0);
        Wallet wallet2 = new Wallet(50.0);

        wallet1.deposit(40.0);
        wallet1.withdraw(25.0);

        wallet2.deposit(75.0);
        wallet2.withdraw(20.0);

        System.out.println("Wallet 1 balance: " + wallet1.getBalance());
        System.out.println("Wallet 2 balance: " + wallet2.getBalance());
    }
}