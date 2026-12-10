package banking;

public class ActivityTest {

    public static void main(String[] args) {

        ActivityQueue queue = new ActivityQueue();

        double[] amounts = {100, 50, 200, 30, 75, 150};

        System.out.println("=== TEST 1: Activity Queue ===");

        for (double amount : amounts) {
            queue.add(new Activity("deposit", amount));
            System.out.println("Added transaction: £" + amount);
            System.out.println("Activities stored: " + queue.size());
        }

        System.out.println("\n=== Last Four Activities ===");

        for (Activity activity : queue.toArray()) {
            System.out.println(activity);
        }

        System.out.println("\n=== TEST 2: Negative Amount ===");

        try {
            queue.add(new Activity("deposit", -50));
        } catch (IllegalArgumentException e) {
            System.out.println("Error handled: " + e.getMessage());
        }

        System.out.println("\n=== TEST 3: Invalid Type ===");

        try {
            queue.add(new Activity("invalid", 100));
        } catch (IllegalArgumentException e) {
            System.out.println("Error handled: " + e.getMessage());
        }

        System.out.println("\nFinal queue size: " + queue.size());
    }
}