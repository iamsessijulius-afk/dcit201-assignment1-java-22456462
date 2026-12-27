// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 1: Encapsulation (Mobile Money Wallet) - test program

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 8000 (valid): " + ama.deposit(8000));
        System.out.println("Deposit -50 (invalid): " + ama.deposit(-50));
        System.out.println("Deposit 0 (invalid): " + ama.deposit(0));

        System.out.println("--- Withdrawals ---");
        System.out.println("Withdraw 100, wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 0: " + ama.withdraw(0, "1234"));
        System.out.println("Withdraw 1000, correct PIN: " + ama.withdraw(1000, "1234"));

        System.out.println("--- Transfers ---");
        System.out.println("Transfer 500 to Kofi: " + ama.transfer(kofi, 500, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100, "1234"));
        System.out.println("Ama's balance: " + ama.getBalance());
        System.out.println("Kofi's balance: " + kofi.getBalance());

        System.out.println("--- Balance and daily limit ---");
        // Kofi has only 500, so this fails because of the balance
        System.out.println("Kofi withdraws 600 (more than balance): " + kofi.withdraw(600, "4321"));
        // Ama has 6500 but has already used 1500 of her 5000 limit
        System.out.println("Ama withdraws 3500.01 (breaks limit): " + ama.withdraw(3500.01, "1234"));
        System.out.println("Ama transfers 4000 (breaks limit): " + ama.transfer(kofi, 4000, "1234"));
        System.out.println("Ama withdraws 3500 (exactly on limit): " + ama.withdraw(3500, "1234"));

        System.out.println("--- PIN change ---");
        System.out.println("Wrong old PIN: " + kofi.changePin("9999", "5678"));
        System.out.println("New PIN not 4 digits: " + kofi.changePin("4321", "56a"));
        System.out.println("Correct change: " + kofi.changePin("4321", "5678"));
        System.out.println("Withdraw 50 with old PIN: " + kofi.withdraw(50, "4321"));
        System.out.println("Withdraw 50 with new PIN: " + kofi.withdraw(50, "5678"));

        System.out.println("--- Invalid wallets ---");
        try {
            new MoMoWallet("Yaw", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Yaw", "0551112223", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("--- Final state ---");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | Transactions: " + kofi.getTransactionCount());
    }
}
