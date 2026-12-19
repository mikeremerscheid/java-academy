package strings;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 01: REVERSE A STRING. See lessons/01.md. */
public class ReverseString {
    public static String reverse(String s) {
        // Guard clause: null or 0/1 length strings are already "reversed".
        if (s == null || s.length() <= 1) return s;

        // Strings are immutable in Java, so we work on a mutable char copy.
        char[] chars = s.toCharArray();

        int left = 0;                    // pointer starting at the front
        int right = chars.length - 1;    // pointer starting at the back

        // Stop when the pointers meet or cross; the middle char needs no swap.
        while (left < right) {
            char temp = chars[left];     // save the left char
            chars[left] = chars[right];  // put the right char on the left
            chars[right] = temp;         // put the saved char on the right
            left++;                      // move inward from the left
            right--;                     // move inward from the right
        }

        // Build a new String from the reversed char array.
        return new String(chars);
    }

    // One-liner alternative:
    // return new StringBuilder(s).reverse().toString();
}
