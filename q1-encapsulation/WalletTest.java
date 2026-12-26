// Fafanyo Romeo Vuvla 22488186 q1-encapsulation


public class WalletTest {
    public static void main(String[] args) {
       MoMoWallet wallet1 = new MoMoWallet("Mike Johnson", "0500609838", "1234");
       MoMoWallet wallet2 = new MoMoWallet("Queen Nelson", "0244632524", "1979");
       
       System.out.println("This is a valid deposit: " + wallet1.deposit(20.0));
       System.out.println("This is an invalid deposit: " + wallet2.deposit(0.0));

       System.out.println("Withdrawal with wrong pin: " + wallet1.withdraw(20.0, "1235"));
       System.out.println("Successful withdrawal: " + wallet1.withdraw(5.0, "1234"));

       System.out.println("Demo transfer between wallets: " + wallet1.transfer(wallet2, 10.0, "1234"));
       System.out.println("Withdrawal larger than balance: " + wallet2.withdraw(15.0, "1979"));

       System.out.println("Depositing for daily limit test: " + wallet1.deposit(4999));
       System.out.println("Withdrawal greater than daily limtit attempt: " + wallet1.withdraw(4986.0, "1234"));

       System.out.println("Pin change: " + wallet2.changePin("1979", "2026"));
       System.out.println("Trying withdrawal with old pin: " + wallet2.withdraw(3.0, "1979"));
       System.out.println("Trying withdrawal with new pin: " + wallet2.withdraw(3.0, "2026"));

       try {
            MoMoWallet wallet3 = new MoMoWallet("Maya Nelson", "024463252", "1179");
       } catch(IllegalArgumentException e) {
        System.out.println("Invalid phone number: " + e.getMessage());
       }

       System.out.println(wallet1.toString());
       System.out.println(wallet2.toString());

    }
}
