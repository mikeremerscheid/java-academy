package datastructures;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 32: DETECT A CYCLE IN A LINKED LIST. See lessons/32.md. */
public class LinkedListCycle {
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Check fast and fast.next so fast.next.next never throws an NPE.
        while (fast != null && fast.next != null) {
            slow = slow.next;             // 1 step
            fast = fast.next.next;        // 2 steps

            if (slow == fast) return true;   // they met -> cycle (reference ==)
        }
        return false;                     // fast fell off the end -> no cycle
    }
}
