package numbers;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 15: ARMSTRONG NUMBER. See lessons/15.md. */
public class ArmstrongNumber {
    public static boolean isArmstrong(int n) {
        if (n < 0) return false;

        // Step 1: count digits.
        int digits = String.valueOf(n).length();   // simple, readable

        // Step 2: sum each digit ^ digits.
        int original = n;
        long sum = 0;
        while (n > 0) {
            int digit = n % 10;                    // last digit
            sum += power(digit, digits);
            n /= 10;                               // remove last digit
        }
        return sum == original;
    }

    private static long power(int base, int exp) {
        long result = 1;
        for (int i = 0; i < exp; i++) result *= base;
        return result;
    }
}
