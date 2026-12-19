package numbers;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class PrimeNumbersChecks {
    public static void basic_01() throws Exception { eq(true,PrimeNumbers.isPrime(17)); }
    public static void basic_02() throws Exception { eq(false,PrimeNumbers.isPrime(49)); }
    public static void basic_03() throws Exception { eq(List.of(2,3,5,7),PrimeNumbers.primesUpTo(10)); }
    public static void edge_04() throws Exception { eq(false,PrimeNumbers.isPrime(-7)); }
    public static void edge_05() throws Exception { eq(true,PrimeNumbers.isPrime(2)); }
    public static void edge_06() throws Exception { eq(List.of(),PrimeNumbers.primesUpTo(1)); }
    public static void main(String[] args) {
        run("basic_01", PrimeNumbersChecks::basic_01);
        run("basic_02", PrimeNumbersChecks::basic_02);
        run("basic_03", PrimeNumbersChecks::basic_03);
        run("edge_04", PrimeNumbersChecks::edge_04);
        run("edge_05", PrimeNumbersChecks::edge_05);
        run("edge_06", PrimeNumbersChecks::edge_06);
    }
}
