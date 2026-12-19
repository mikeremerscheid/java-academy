package strings;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 07: REMOVE DUPLICATE CHARACTERS. See lessons/07.md. */
public class RemoveDuplicates {
    public static String removeDuplicates(String s) {
        Set<Character> seen = new HashSet<>();
        StringBuilder result = new StringBuilder();

        for (char c : s.toCharArray()) {
            // add() returns true only the FIRST time we see this char.
            if (seen.add(c)) {
                result.append(c);
            }
        }
        return result.toString();
    }
}
