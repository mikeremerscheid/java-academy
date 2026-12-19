package strings;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class ReverseWordsChecks {
    public static void basic_01() throws Exception { eq("blue is sky the",ReverseWords.reverseWords("the sky is blue")); }
    public static void basic_02() throws Exception { eq("world hello",ReverseWords.reverseWords(" hello   world ")); }
    public static void basic_03() throws Exception { eq("one",ReverseWords.reverseWords("one")); }
    public static void edge_04() throws Exception { eq("",ReverseWords.reverseWords("   ")); }
    public static void edge_05() throws Exception { eq("b a",ReverseWords.reverseWords("a\tb")); }
    public static void main(String[] args) {
        run("basic_01", ReverseWordsChecks::basic_01);
        run("basic_02", ReverseWordsChecks::basic_02);
        run("basic_03", ReverseWordsChecks::basic_03);
        run("edge_04", ReverseWordsChecks::edge_04);
        run("edge_05", ReverseWordsChecks::edge_05);
    }
}
