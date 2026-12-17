package banking;

public class AccountIntegrationTest {

    public static void main(String[] args) {

        Account account = new Account("1001", "Zakiya", 500);

        System.out.println("=== ACCOUNT INTEGRATION TEST ===");
        System.out.println("Opening balance: £" + account.getBalance());

        account.deposit(100);
        account.withdraw(50);
        account.deposit(200);
        account.withdraw(30);
        account.deposit(75);
        account.withdraw(150);

        System.out.println("\nFinal balance: £" + account.getBalance());

        System.out.println("\n=== LAST FOUR ACTIVITIES ===");

        for (Activity activity : account.getActivities().toArray()) {
            System.out.println(activity);
        }

        System.out.println("\nActivities stored: "
                + account.getActivities().size());

        System.out.println("\n=== INVALID TRANSACTION TEST ===");

        account.deposit(-100);
        account.withdraw(-50);
        account.withdraw(1000);

        System.out.println("\nBalance after invalid transactions: £"
                + account.getBalance());

        System.out.println("Final queue size: "
                + account.getActivities().size());
        System.out.println("\n=== NEGATIVE OPENING BALANCE TEST ===");

        BankingSystem bank = new BankingSystem();

        bank.createAccount("1002", "Test Account", -100);

        if (bank.findAccount("1002") == null) {
        System.out.println("PASS: Invalid account was not created");
        } else {
        System.out.println("FAIL: Invalid account was created");
        }
        System.out.println("\n=== NON-FINITE AMOUNT TEST ===");

        Account testAccount = new Account("1003", "Test", 500);

        try {
        testAccount.deposit(Double.NaN);
        } catch (IllegalArgumentException e) {
        System.out.println("Error handled: " + e.getMessage());
        }

        System.out.println("Balance after invalid deposit: £"
        + testAccount.getBalance());
    System.out.println("\n=== SEARCH AND SORT TEST ===");

    bank.createAccount("2001", "Alice", 800);
    bank.createAccount("2002", "Sarah", 200);
    bank.createAccount("2003", "John", 500);

    System.out.println("\nSearch result:");
    System.out.println(bank.findAccount("2002"));

    System.out.println("\nAccounts before sorting:");
    bank.displayAllAccounts();

    bank.sortAccountsByBalance();

    System.out.println("\nAccounts after sorting:");
    bank.displayAllAccounts(); 
    }
}