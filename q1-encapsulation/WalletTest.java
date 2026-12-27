// Name: Nortey Joseph Nii Yeboah | Student ID: 22468002 | Question 1 (Encapsulation)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 2000 (valid): " + ama.deposit(2000));
        System.out.println("Deposit -50 (invalid): " + ama.deposit(-50));
        System.out.println("Deposit 0 (invalid): " + ama.deposit(0));

        System.out.println("");
        System.out.println("--- Withdrawals ---");
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 300 with right PIN: " + ama.withdraw(300, "1234"));
        System.out.println("Balance now: " + ama.getBalance());

        System.out.println("");
        System.out.println("--- Transfer ---");
        System.out.println("Ama sends 500 to Kofi: " + ama.transfer(kofi, 500, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to herself: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer with wrong PIN: " + ama.transfer(kofi, 10, "9999"));

        System.out.println("");
        System.out.println("--- Withdrawal bigger than balance ---");
        System.out.println("Withdraw 10000: " + ama.withdraw(10000, "1234"));

        System.out.println("");
        System.out.println("--- Daily limit ---");
        ama.deposit(10000);
        System.out.println("Withdraw 4000 (total today 4800): " + ama.withdraw(4000, "1234"));
        System.out.println("Withdraw 500 (would be 5300 > 5000): " + ama.withdraw(500, "1234"));
        System.out.println("Withdraw 200 (exactly 5000 is allowed): " + ama.withdraw(200, "1234"));
        System.out.println("Withdraw 1 more (over limit): " + ama.withdraw(1, "1234"));

        System.out.println("");
        System.out.println("--- PIN change ---");
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "5555"));
        System.out.println("Change PIN to 'abc' (invalid): " + ama.changePin("1234", "abc"));
        System.out.println("Change PIN 1234 -> 5555: " + ama.changePin("1234", "5555"));
        System.out.println("Old PIN no longer works: " + ama.withdraw(1, "1234"));

        System.out.println("");
        System.out.println("--- Invalid wallets ---");
        try {
            MoMoWallet bad1 = new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            MoMoWallet bad2 = new MoMoWallet("Bad Phone", "1241234567", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            MoMoWallet bad3 = new MoMoWallet("Bad Pin", "0241112222", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("");
        System.out.println("--- Final state ---");
        System.out.println(ama.toString());
        System.out.println(kofi.toString());
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());
    }
}