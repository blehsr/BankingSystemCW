package banking;

import java.util.ArrayList;
import java.util.List;

public final class SearchSort {
    private SearchSort() {
    }

    public static int findAccountIndex(List<Account> accounts, String accountNumber) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber().equals(accountNumber)) {
                return i;
            }
        }
        return -1;
    }

    public static List<Activity> sortActivitiesNewestFirst(List<Activity> activities) {
        List<Activity> sorted = new ArrayList<>(activities);
        for (int i = 1; i < sorted.size(); i++) {
            Activity current = sorted.get(i);
            int position = i - 1;
            while (position >= 0
                    && sorted.get(position).getDate().isBefore(current.getDate())) {
                sorted.set(position + 1, sorted.get(position));
                position--;
            }
            sorted.set(position + 1, current);
        }
        return sorted;
        
    }
        
        public static List<Activity> sortActivitiesByAmount(List<Activity> activities) {
    List<Activity> sorted = new ArrayList<>(activities);
    for (int i = 1; i < sorted.size(); i++) {
        Activity current = sorted.get(i);
        int position = i - 1;
        while (position >= 0
                && sorted.get(position).getAmount() > current.getAmount()) {
            sorted.set(position + 1, sorted.get(position));
            position--;
        }
        sorted.set(position + 1, current);
    }
    return sorted;
}
    }

