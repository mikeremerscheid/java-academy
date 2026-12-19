package numbers;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class FactorialChecks {
    public static void basic_01() throws Exception { eq(120L,Factorial.factorial(5)); }
    public static void basic_02() throws Exception { eq(new java.math.BigInteger("51090942171709440000"),Factorial.factorialBig(21)); }
    public static void basic_03() throws Exception { eq(1L,Factorial.factorial(0)); }
    public static void edge_04() throws Exception { raises(IllegalArgumentException.class,()->Factorial.factorial(-1)); }
    public static void edge_05() throws Exception { raises(IllegalArgumentException.class,()->Factorial.factorial(21)); }
    public static void edge_06() throws Exception { raises(IllegalArgumentException.class,()->Factorial.factorialBig(-1)); }
    public static void main(String[] args) {
        run("basic_01", FactorialChecks::basic_01);
        run("basic_02", FactorialChecks::basic_02);
        run("basic_03", FactorialChecks::basic_03);
        run("edge_04", FactorialChecks::edge_04);
        run("edge_05", FactorialChecks::edge_05);
        run("edge_06", FactorialChecks::edge_06);
    }
}
