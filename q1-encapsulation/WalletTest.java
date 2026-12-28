// Name: Umar Fakihatu Yaro | Student ID: 22461884 | Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Boateng", "0559876543", "4321");

        System.out.println("Initial wallets:");
        System.out.println("  " + ama);
        System.out.println("  " + kojo);

        // Valid deposit
        System.out.println("\nValid deposit GHS 6000 to Ama: " + ama.deposit(6000.0));
        // Invalid deposit
        System.out.println("Invalid deposit GHS -100 to Ama: " + ama.deposit(-100.0));
        // Withdrawal with wrong PIN
        System.out.println("Withdraw GHS 200 with wrong PIN: " + ama.withdraw(200.0, "9999"));
        // Successful withdrawal
        System.out.println("Withdraw GHS 1500 with correct PIN: " + ama.withdraw(1500.0, "1234"));
        // Transfer between wallets
        System.out.println("Transfer GHS 2000 from Ama to Kojo: " + ama.transfer(kojo, 2000.0, "1234"));
        // Transfer to self (rejected)
        System.out.println("Transfer GHS 100 from Ama to herself: " + ama.transfer(ama, 100.0, "1234"));
        // Transfer to null (rejected)
        System.out.println("Transfer GHS 100 to null: " + ama.transfer(null, 100.0, "1234"));
        // Withdrawal larger than balance (Kojo has 2000)
        System.out.println("Kojo withdraws GHS 2500 (exceeds balance): " + kojo.withdraw(2500.0, "4321"));
        // Withdrawal that breaks daily limit (Ama already withdrew/transferred 3500 of 5000)
        System.out.println("Ama withdraws GHS 1600 (breaks daily limit): " + ama.withdraw(1600.0, "1234"));
        // PIN change
        System.out.println("Ama changes PIN with wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Ama changes PIN to 5678: " + ama.changePin("1234", "5678"));
        System.out.println("Ama withdraws GHS 500 with new PIN: " + ama.withdraw(500.0, "5678"));

        // Invalid phone number caught
        try {
            new MoMoWallet("Invalid User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println("  " + ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println("  " + kojo + " | Transactions: " + kojo.getTransactionCount());
    }
}
