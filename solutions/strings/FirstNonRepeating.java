package strings;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 05: FIRST NON-REPEATING CHARACTER. See lessons/05.md. */
public class FirstNonRepeating {
    public static char firstNonRepeating(String s) { int[] counts=new int[65536]; for(char c:s.toCharArray()) counts[c]++; for(char c:s.toCharArray()) if(counts[c]==1)return c; return '\0'; }
}
