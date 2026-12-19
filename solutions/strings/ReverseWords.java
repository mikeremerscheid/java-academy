package strings;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 08: REVERSE WORDS IN A SENTENCE. See lessons/08.md. */
public class ReverseWords {
    public static String reverseWords(String s) {
        // trim() removes leading/trailing spaces.
        // split("\\s+") splits on runs of whitespace, so no empty words appear.
        String[] words = s.trim().split("\\s+");

        StringBuilder sb = new StringBuilder();

        // Walk from the last word to the first.
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0) sb.append(' ');   // no trailing space after the last word
        }
        return sb.toString();
    }
}
