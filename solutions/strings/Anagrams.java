package strings;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 03: ANAGRAMS. See lessons/03.md. */
public class Anagrams {
    public static boolean areAnagrams(String a, String b) { if(a==null||b==null||a.length()!=b.length()) return false; int[] counts=new int[26]; for(int i=0;i<a.length();i++){counts[Character.toLowerCase(a.charAt(i))-'a']++; counts[Character.toLowerCase(b.charAt(i))-'a']--;} for(int c:counts) if(c!=0)return false; return true; }
}
