package strings;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 06: CHARACTER FREQUENCY. See lessons/06.md. */
public class CharacterFrequency {
    public static Map<Character, Integer> charFrequency(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();

        for (char c : s.toCharArray()) {
            // If c is absent, put(c, 1). If present, apply Integer::sum
            // to (oldValue, 1), which increments the count.
            freq.merge(c, 1, Integer::sum);
        }
        return freq;
    }
}
