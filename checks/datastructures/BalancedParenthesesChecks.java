package datastructures;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class BalancedParenthesesChecks {
    public static void basic_01() throws Exception { eq(true,BalancedParentheses.isBalanced("{[()]}")); }
    public static void basic_02() throws Exception { eq(false,BalancedParentheses.isBalanced("([)]")); }
    public static void basic_03() throws Exception { eq(false,BalancedParentheses.isBalanced("((")); }
    public static void edge_04() throws Exception { eq(true,BalancedParentheses.isBalanced("")); }
    public static void edge_05() throws Exception { eq(false,BalancedParentheses.isBalanced(")")); }
    public static void edge_06() throws Exception { eq(true,BalancedParentheses.isBalanced("a(b)c")); }
    public static void main(String[] args) {
        run("basic_01", BalancedParenthesesChecks::basic_01);
        run("basic_02", BalancedParenthesesChecks::basic_02);
        run("basic_03", BalancedParenthesesChecks::basic_03);
        run("edge_04", BalancedParenthesesChecks::edge_04);
        run("edge_05", BalancedParenthesesChecks::edge_05);
        run("edge_06", BalancedParenthesesChecks::edge_06);
    }
}
