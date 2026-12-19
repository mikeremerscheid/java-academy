package datastructures;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 31: REVERSE A LINKED LIST. See lessons/31.md. */
public class ReverseLinkedList {
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;             // becomes the new tail's next (null)
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;    // 1. remember the rest of the list
            curr.next = prev;             // 2. flip the pointer backwards
            prev = curr;                  // 3. advance prev
            curr = next;                  // 4. advance curr
        }
        return prev;                      // prev ends on the old last node
    }
}
