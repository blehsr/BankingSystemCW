package banking;

import java.util.List;
import java.util.Scanner;

public class BankingSystemUI {
    private final BankingSystem bankingSystem;
    private final Scanner scanner;

    public BankingSystemUI() {
        this(new BankingSystem(), new Scanner(System.in));
    }

    BankingSystemUI(BankingSystem bankingSystem, Scanner scanner) {
        this.bankingSystem = bankingSystem;
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        new BankingSystemUI().run();
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            switch (readInt("Choose an option: ")) {
                case 1 -> createAccount();
                case 2 -> displayAccounts();
                case 3 -> deleteAccount();
                case 4 -> updateBalance();
                case 5 -> displayRecentActivities();
                case 0 -> running = false;
                default -> System.out.println("Invalid option. Choose 0 to 5.");
            }
        }
        System.out.println("Goodbye.");
    }

    private void printMenu() {
        System.out.println("\n=== Banking System ===");
        System.out.println("1. Create account");
        System.out.println("2. Display accounts");
        System.out.println("3. Delete account");
        System.out.println("4. Update balance (deposit/withdraw)");
        System.out.println("5. Display sorted recent activities");
        System.out.println("0. Exit");
    }

    private void createAccount() {
        String accountNumber = readText("Account number: ");
        String holderName = readText("Account holder name: ");
        double balance = readDouble("Opening balance: £");
        bankingSystem.createAccount(accountNumber, holderName, balance);
    }

    private void displayAccounts() {
        bankingSystem.displayAllAccounts();
    }

    private void deleteAccount() {
        String accountNumber = readText("Account number to delete: ");
        if (bankingSystem.deleteAccount(accountNumber)) {
            System.out.println("Account deleted.");
        } else {
            System.out.println("Account not found.");
        }
    }

    private void updateBalance() {
        Account account = findAccount("Account number: ");
        if (account == null) {
            return;
        }

        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        int transactionType = readInt("Choose transaction: ");
        if (transactionType != 1 && transactionType != 2) {
            System.out.println("Invalid transaction type.");
            return;
        }

        double amount = readDouble("Amount: £");
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Amount must be a positive number.");
            return;
        }

        boolean updated = transactionType == 1
                ? account.deposit(amount)
                : account.withdraw(amount);
        if (updated) {
            System.out.println("Balance updated. New balance: £" + account.getBalance());
        }
    }

    private void displayRecentActivities() {
        Account account = findAccount("Account number: ");
        if (account == null) {
            return;
        }

        List<Activity> activities = SearchSort.sortActivitiesNewestFirst(
                account.getActivities().toList());
        if (activities.isEmpty()) {
            System.out.println("No recent activities for this account.");
            return;
        }
        for (Activity activity : activities) {
            System.out.println(activity);
        }
    }

    private Account findAccount(String prompt) {
        String accountNumber = readText(prompt);
        Account account = bankingSystem.findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found.");
        }
        return account;
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value)) {
                    return value;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Enter a valid number.");
                continue;
            }
            System.out.println("Enter a finite number.");
        }
    }
}
