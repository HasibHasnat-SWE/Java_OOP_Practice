class MemberWallet {
    private static int idCounter = 0;

    private final int id;
    private double balance;

    // Default constructor: initial balance 0
    public MemberWallet() {
        this(0.0);
    }

    // Overloaded constructor: given initial balance
    public MemberWallet(double balance) {
        this.id = ++idCounter;
        this.balance = Math.max(0.0, balance);
    }

    public int getId() {
        return this.id;
    }

    public double getBalance() {
        return this.balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Wallet #" + this.id + ": Deposit amount must be positive.");
            return;
        }
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Wallet #" + this.id + ": Withdrawal amount must be positive.");
            return;
        }
        if (amount > this.balance) {
            System.out.println("Wallet #" + this.id + ": Insufficient balance.");
            return;
        }
        this.balance -= amount;
    }
}

public class WalletApp03 {

    public static void main(String[] args) {
        MemberWallet w1 = new MemberWallet();       // ID 1, balance 0.0
        MemberWallet w2 = new MemberWallet(250.0);  // ID 2, balance 250.0
        MemberWallet w3 = new MemberWallet(120.0);  // ID 3, balance 120.0

        w1.deposit(150.0);
        w2.withdraw(50.0);
        w3.withdraw(200.0); // Rejected: insufficient balance

        System.out.println("Wallet #" + w1.getId() + " Balance: " + w1.getBalance());
        System.out.println("Wallet #" + w2.getId() + " Balance: " + w2.getBalance());
        System.out.println("Wallet #" + w3.getId() + " Balance: " + w3.getBalance());
    }
}