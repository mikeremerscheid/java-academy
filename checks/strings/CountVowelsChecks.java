package strings;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class CountVowelsChecks {
    public static void basic_01() throws Exception { eq(new int[]{3,7},CountVowels.countVowelsAndConsonants("Hello World")); }
    public static void basic_02() throws Exception { eq(new int[]{5,0},CountVowels.countVowelsAndConsonants("AEIOU")); }
    public static void basic_03() throws Exception { eq(new int[]{0,3},CountVowels.countVowelsAndConsonants("xyz")); }
    public static void edge_04() throws Exception { eq(new int[]{0,0},CountVowels.countVowelsAndConsonants(null)); }
    public static void edge_05() throws Exception { eq(new int[]{0,0},CountVowels.countVowelsAndConsonants("12 !")); }
    public static void main(String[] args) {
        run("basic_01", CountVowelsChecks::basic_01);
        run("basic_02", CountVowelsChecks::basic_02);
        run("basic_03", CountVowelsChecks::basic_03);
        run("edge_04", CountVowelsChecks::edge_04);
        run("edge_05", CountVowelsChecks::edge_05);
    }
}
