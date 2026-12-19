package strings;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class PalindromeChecks {
    public static void basic_01() throws Exception { eq(true,Palindrome.isPalindrome("racecar")); }
    public static void basic_02() throws Exception { eq(false,Palindrome.isPalindrome("hello")); }
    public static void basic_03() throws Exception { eq(true,Palindrome.isPalindrome("A man, a plan, a canal: Panama")); }
    public static void edge_04() throws Exception { eq(false,Palindrome.isPalindrome(null)); }
    public static void edge_05() throws Exception { eq(true,Palindrome.isPalindrome("")); }
    public static void edge_06() throws Exception { eq(true,Palindrome.isPalindrome("!?")); }
    public static void main(String[] args) {
        run("basic_01", PalindromeChecks::basic_01);
        run("basic_02", PalindromeChecks::basic_02);
        run("basic_03", PalindromeChecks::basic_03);
        run("edge_04", PalindromeChecks::edge_04);
        run("edge_05", PalindromeChecks::edge_05);
        run("edge_06", PalindromeChecks::edge_06);
    }
}
