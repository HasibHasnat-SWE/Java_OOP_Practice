class MemberWallet {
    private static int idCounter = 0;

    private final int id;
    private double balance;
    private String lastWithdrawMode;

    public MemberWallet() {
        this(0.0);
    }

    public MemberWallet(double balance) {
        this.id = ++idCounter;
        this.balance = Math.max(0.0, balance);
        this.lastWithdrawMode = "NONE";
    }

    public int getId() {
        return this.id;
    }

    public double getBalance() {
        return this.balance;
    }

    public String getLastWithdrawMode() {
        return this.lastWithdrawMode;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Wallet #" + this.id + ": Deposit amount must be positive.");
            return;
        }
        this.balance += amount;
    }

    // Task #04a: Normal withdrawal (defaults mode to "NORMAL")
    public void withdraw(double amount) {
        withdraw(amount, "NORMAL");
    }

    // Task #04b: Withdrawal with mode ("ATM", "ONLINE", etc.) & stores last mode
    public void withdraw(double amount, String mode) {
        if (amount <= 0) {
            System.out.println("Wallet #" + this.id + ": Withdrawal amount must be positive.");
            return;
        }
        if (amount > this.balance) {
            System.out.println("Wallet #" + this.id + ": Insufficient balance.");
            return;
        }
        this.balance -= amount;
        this.lastWithdrawMode = (mode != null && !mode.isBlank()) ? mode.toUpperCase() : "NORMAL";
    }
}

public class WalletAppContd {

    // Task #05a: Utility method modifying the referenced Wallet object
    public static void addBonus(MemberWallet wallet, double bonusAmount) {
        if (wallet == null) {
            System.out.println("Cannot add bonus: wallet reference is null.");
            return;
        }
        if (bonusAmount <= 0) {
            System.out.println("Bonus amount must be positive.");
            return;
        }
        wallet.deposit(bonusAmount);
    }

    // Task #05b: Attempt to swap two wallet references passed from main()
    public static void trySwapWallets(MemberWallet w1, MemberWallet w2) {
        MemberWallet temp = w1;
        w1 = w2;
        w2 = temp;
        System.out.println("Inside trySwapWallets -> w1 ID: " + w1.getId() + ", w2 ID: " + w2.getId());
    }

    public static void main(String[] args) {
        MemberWallet walletA = new MemberWallet(500.0); // ID 1
        MemberWallet walletB = new MemberWallet(300.0); // ID 2

        // Task #04 tests
        walletA.withdraw(50.0);
        System.out.println("Wallet #" + walletA.getId() + " balance: " + walletA.getBalance()
                + ", last withdraw mode: " + walletA.getLastWithdrawMode());

        walletA.withdraw(100.0, "ATM");
        System.out.println("Wallet #" + walletA.getId() + " balance: " + walletA.getBalance()
                + ", last withdraw mode: " + walletA.getLastWithdrawMode());

        walletB.withdraw(75.0, "ONLINE");
        System.out.println("Wallet #" + walletB.getId() + " balance: " + walletB.getBalance()
                + ", last withdraw mode: " + walletB.getLastWithdrawMode());

        // Task #05a test: mutating object state through a passed reference works
        addBonus(walletA, 40.0);
        System.out.println("\nAfter addBonus on walletA -> Balance: " + walletA.getBalance());

        // Task #05b test: swapping references inside a method does NOT swap caller variables
        System.out.println("\nBefore trySwapWallets -> walletA ID: " + walletA.getId()
                + ", walletB ID: " + walletB.getId());
        trySwapWallets(walletA, walletB);
        System.out.println("After trySwapWallets  -> walletA ID: " + walletA.getId()
                + ", walletB ID: " + walletB.getId());
    }
}