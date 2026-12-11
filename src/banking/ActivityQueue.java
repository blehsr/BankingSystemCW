/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banking;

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
