package numbers;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class PalindromeNumberChecks {
    public static void basic_01() throws Exception { eq(true,PalindromeNumber.isPalindromeNumber(121)); }
    public static void basic_02() throws Exception { eq(false,PalindromeNumber.isPalindromeNumber(123)); }
    public static void basic_03() throws Exception { eq(true,PalindromeNumber.isPalindromeNumber(1221)); }
    public static void edge_04() throws Exception { eq(false,PalindromeNumber.isPalindromeNumber(-121)); }
    public static void edge_05() throws Exception { eq(false,PalindromeNumber.isPalindromeNumber(10)); }
    public static void edge_06() throws Exception { eq(true,PalindromeNumber.isPalindromeNumber(0)); }
    public static void main(String[] args) {
        run("basic_01", PalindromeNumberChecks::basic_01);
        run("basic_02", PalindromeNumberChecks::basic_02);
        run("basic_03", PalindromeNumberChecks::basic_03);
        run("edge_04", PalindromeNumberChecks::edge_04);
        run("edge_05", PalindromeNumberChecks::edge_05);
        run("edge_06", PalindromeNumberChecks::edge_06);
    }
}
