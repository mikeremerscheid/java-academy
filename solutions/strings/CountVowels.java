package strings;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 04: COUNT VOWELS AND CONSONANTS. See lessons/04.md. */
public class CountVowels {
    public static int[] countVowelsAndConsonants(String s) {
        int vowels = 0;
        int consonants = 0;
        if (s == null) return new int[]{0, 0};

        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));

            // Only letters count; skip spaces, digits and punctuation.
            if (c >= 'a' && c <= 'z') {
                // indexOf returns -1 when the char is not in the string.
                if ("aeiou".indexOf(c) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        return new int[]{vowels, consonants};   // [vowels, consonants]
    }
}
