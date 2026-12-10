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
    }
}