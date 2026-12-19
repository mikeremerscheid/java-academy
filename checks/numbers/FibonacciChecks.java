package numbers;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class FibonacciChecks {
    public static void basic_01() throws Exception { eq(55L,Fibonacci.fibIterative(10)); }
    public static void basic_02() throws Exception { eq(55L,Fibonacci.fibMemo(10)); }
    public static void basic_03() throws Exception { eq(0L,Fibonacci.fibIterative(0)); }
    public static void basic_04() throws Exception { eq(1L,Fibonacci.fibMemo(1)); }
    public static void edge_05() throws Exception { eq(7540113804746346429L,Fibonacci.fibIterative(92)); }
    public static void edge_06() throws Exception { raises(IllegalArgumentException.class,()->Fibonacci.fibMemo(-1)); }
    public static void edge_07() throws Exception { raises(IllegalArgumentException.class,()->Fibonacci.fibIterative(93)); }
    public static void main(String[] args) {
        run("basic_01", FibonacciChecks::basic_01);
        run("basic_02", FibonacciChecks::basic_02);
        run("basic_03", FibonacciChecks::basic_03);
        run("basic_04", FibonacciChecks::basic_04);
        run("edge_05", FibonacciChecks::edge_05);
        run("edge_06", FibonacciChecks::edge_06);
        run("edge_07", FibonacciChecks::edge_07);
    }
}
