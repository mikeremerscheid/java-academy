package numbers;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 10: PRIME NUMBERS. See lessons/10.md. */
public class PrimeNumbers {
    // ---- (a) Single number check ----
    public static boolean isPrime(int n) {
        if (n < 2) return false;          // 0, 1 and negatives are not prime
        if (n == 2) return true;          // 2 is the only even prime
        if (n % 2 == 0) return false;     // every other even number is not

        // Only test odd divisors up to sqrt(n). Written as i * i <= n to
        // avoid floating point math. Use long if n can be near Integer.MAX.
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false; // found a factor -> composite
        }
        return true;
    }

    // ---- (b) All primes up to n (Sieve of Eratosthenes) ----
    public static List<Integer> primesUpTo(int n) {
        List<Integer> primes = new ArrayList<>();
        if (n < 2) return primes;

        // composite[i] == true means i is NOT prime. Defaults to false.
        boolean[] composite = new boolean[n + 1];

        for (int i = 2; i <= n; i++) {
            if (!composite[i]) {
                primes.add(i);            // i was never crossed out -> prime

                // Cross out multiples of i. Smaller multiples were already
                // crossed out by smaller primes, so start at i * i.
                for (long j = (long) i * i; j <= n; j += i) {
                    composite[(int) j] = true;
                }
            }
        }
        return primes;
    }
}
