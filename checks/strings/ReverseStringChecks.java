package strings;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class ReverseStringChecks {
    public static void basic_01() throws Exception { eq("olleh",ReverseString.reverse("hello")); }
    public static void basic_02() throws Exception { eq("avaJ",ReverseString.reverse("Java")); }
    public static void basic_03() throws Exception { eq("",ReverseString.reverse("")); }
    public static void edge_04() throws Exception { eq(null,ReverseString.reverse(null)); }
    public static void edge_05() throws Exception { eq("a",ReverseString.reverse("a")); }
    public static void edge_06() throws Exception { eq("b a",ReverseString.reverse("a b")); }
    public static void main(String[] args) {
        run("basic_01", ReverseStringChecks::basic_01);
        run("basic_02", ReverseStringChecks::basic_02);
        run("basic_03", ReverseStringChecks::basic_03);
        run("edge_04", ReverseStringChecks::edge_04);
        run("edge_05", ReverseStringChecks::edge_05);
        run("edge_06", ReverseStringChecks::edge_06);
    }
}
