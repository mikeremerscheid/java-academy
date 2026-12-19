package strings;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 09: ALL UNIQUE CHARACTERS. See lessons/09.md. */
public class UniqueCharacters {
    public static boolean hasAllUniqueChars(String s) { Set<Character> seen=new HashSet<>(); for(char c:s.toCharArray()) if(!seen.add(c))return false; return true; }
}
