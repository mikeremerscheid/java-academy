package strings;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class AnagramsChecks {
    public static void basic_01() throws Exception { eq(true,Anagrams.areAnagrams("listen","silent")); }
    public static void basic_02() throws Exception { eq(false,Anagrams.areAnagrams("abc","abd")); }
    public static void basic_03() throws Exception { eq(true,Anagrams.areAnagrams("AaB","baa")); }
    public static void edge_04() throws Exception { eq(false,Anagrams.areAnagrams(null,"a")); }
    public static void edge_05() throws Exception { eq(true,Anagrams.areAnagrams("","")); }
    public static void edge_06() throws Exception { eq(false,Anagrams.areAnagrams("aab","abb")); }
    public static void main(String[] args) {
        run("basic_01", AnagramsChecks::basic_01);
        run("basic_02", AnagramsChecks::basic_02);
        run("basic_03", AnagramsChecks::basic_03);
        run("edge_04", AnagramsChecks::edge_04);
        run("edge_05", AnagramsChecks::edge_05);
        run("edge_06", AnagramsChecks::edge_06);
    }
}
