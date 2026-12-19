package strings;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 02: PALINDROME STRING. See lessons/02.md. */
public class Palindrome {
    public static boolean isPalindrome(String s) {
        if (s == null) return false;

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Skip anything that is not a letter or digit on the left side.
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // Skip anything that is not a letter or digit on the right side.
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // Compare in lower case so 'A' equals 'a'.
            if (Character.toLowerCase(s.charAt(left))
                    != Character.toLowerCase(s.charAt(right))) {
                return false;   // mismatch found, early exit
            }
            left++;
            right--;
        }
        return true;            // every pair matched
    }
}
