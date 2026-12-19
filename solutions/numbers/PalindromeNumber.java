package numbers;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 14: PALINDROME NUMBER. See lessons/14.md. */
public class PalindromeNumber {
    public static boolean isPalindromeNumber(int x) {
        // Negative numbers have a '-' sign, so they can't be palindromes.
        // A number ending in 0 would need to start with 0, only true for 0.
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;

        int reversedHalf = 0;

        // Peel digits off the end of x and push them onto reversedHalf.
        // When x <= reversedHalf we have processed at least half the digits.
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;  // append last digit
            x /= 10;                                    // drop last digit
        }

        // Even digit count: x == reversedHalf.
        // Odd digit count: the middle digit ends up in reversedHalf, so drop
        // it with / 10 before comparing.
        return x == reversedHalf || x == reversedHalf / 10;
    }
}
