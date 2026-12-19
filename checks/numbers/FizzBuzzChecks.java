package numbers;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class FizzBuzzChecks {
    public static void basic_01() throws Exception { eq("1\n2\nFizz\n4\nBuzz\n",capture(()->FizzBuzz.fizzBuzz(5))); }
    public static void basic_02() throws Exception { eq("FizzBuzz",capture(()->FizzBuzz.fizzBuzz(15)).strip().split("\n")[14]); }
    public static void basic_03() throws Exception { eq("1\n",capture(()->FizzBuzz.fizzBuzz(1))); }
    public static void edge_04() throws Exception { eq("",capture(()->FizzBuzz.fizzBuzz(0))); }
    public static void edge_05() throws Exception { eq("",capture(()->FizzBuzz.fizzBuzz(-1))); }
    public static void main(String[] args) {
        run("basic_01", FizzBuzzChecks::basic_01);
        run("basic_02", FizzBuzzChecks::basic_02);
        run("basic_03", FizzBuzzChecks::basic_03);
        run("edge_04", FizzBuzzChecks::edge_04);
        run("edge_05", FizzBuzzChecks::edge_05);
    }
}
