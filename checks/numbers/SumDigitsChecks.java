package numbers;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class SumDigitsChecks {
    public static void basic_01() throws Exception { eq(10,SumDigits.sumOfDigits(1234)); }
    public static void basic_02() throws Exception { eq(9,SumDigits.sumOfDigits(-45)); }
    public static void basic_03() throws Exception { eq(1,SumDigits.sumOfDigits(1000)); }
    public static void edge_04() throws Exception { eq(0,SumDigits.sumOfDigits(0)); }
    public static void edge_05() throws Exception { eq(47,SumDigits.sumOfDigits(Integer.MIN_VALUE)); }
    public static void main(String[] args) {
        run("basic_01", SumDigitsChecks::basic_01);
        run("basic_02", SumDigitsChecks::basic_02);
        run("basic_03", SumDigitsChecks::basic_03);
        run("edge_04", SumDigitsChecks::edge_04);
        run("edge_05", SumDigitsChecks::edge_05);
    }
}
