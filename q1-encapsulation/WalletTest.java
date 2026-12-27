//Seyab Desmond, 22475297, DCIT 201, Assignment 1, Q1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet = new MoMoWallet("Seyab Desmond", "0257578509", "2436");

        // Test deposit
        wallet.deposit(1000);
        System.out.println("Balance after deposit: " + wallet.getBalance());

        // Test withdrawal with correct PIN
        boolean success = wallet.withdraw(500, "2436");
        System.out.println("Withdrawal successful: " + success);
        System.out.println("Balance after withdrawal: " + wallet.getBalance());

        // Test withdrawal with incorrect PIN
        success = wallet.withdraw(200, "0000");
        System.out.println("Withdrawal successful: " + success);
        System.out.println("Balance after failed withdrawal: " + wallet.getBalance());

        // Test exceeding daily limit
        success = wallet.withdraw(6000, "2436");
        System.out.println("Withdrawal successful: " + success);
        System.out.println("Balance after exceeding daily limit: " + wallet.getBalance());

        MoMoWallet recipient = new MoMoWallet("Charlotte Mensah", "0241234567", "3974");
        System.out.println("Transfer successful: " + wallet.transfer(recipient, 200, "2436"));
        System.out.println("Balance after transfer: " + wallet.getBalance());
        System.out.println("PIN changed: " + wallet.changePin("2436", "3756"));
        System.out.println("Wallet summary: " + wallet);
    }
}
