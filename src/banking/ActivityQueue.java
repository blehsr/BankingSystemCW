package banking;


public class ActivityQueue {

    private static final int CAPACITY = 4;
    private final Activity[] activities = new Activity[CAPACITY];

    private int front = 0;
    private int size = 0;

    // Adds a new activity to the circular queue
    public void add(Activity activity) {

        if (activity == null) {
            throw new IllegalArgumentException("Activity cannot be null");
        }

        // Replace the oldest activity when the queue is full
        if (size == CAPACITY) {
            activities[front] = activity;
            front = (front + 1) % CAPACITY;
        } else {
            activities[(front + size) % CAPACITY] = activity;
            size++;
        }
    }

    // Returns the number of stored activities
    public int size() {
        return size;
    }

    // Returns a copy of activities in chronological order
    public Activity[] toArray() {

        Activity[] result = new Activity[size];

        for (int i = 0; i < size; i++) {
            result[i] = activities[(front + i) % CAPACITY];
        }

        return result;
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author bless
 */
public class ActivityQueue {
    private static final int CAPACITY = 4;

    private Node oldest;
    private Node newest;
    private int size;

    public void add(Activity activity) {
        Node node = new Node(Objects.requireNonNull(activity, "activity"));
        if (newest == null) {
            oldest = node;
        } else {
            newest.next = node;
        }
        newest = node;
        size++;

        if (size > CAPACITY) {
            oldest = oldest.next;
            size--;
        }
    }

    public List<Activity> toList() {
        List<Activity> activities = new ArrayList<>(size);
        for (Node node = oldest; node != null; node = node.next) {
            activities.add(node.activity);
        }
        return activities;
    }

    private static final class Node {
        private final Activity activity;
        private Node next;

        private Node(Activity activity) {
            this.activity = activity;
        }
    }
}

