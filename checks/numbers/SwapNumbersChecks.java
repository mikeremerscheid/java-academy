package numbers;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class SwapNumbersChecks {
    public static void basic_01() throws Exception { eq(new int[]{9,5},SwapNumbers.swap(5,9)); }
    public static void basic_02() throws Exception { eq(new int[]{-2,4},SwapNumbers.swap(4,-2)); }
    public static void edge_03() throws Exception { eq(new int[]{0,0},SwapNumbers.swap(0,0)); }
    public static void edge_04() throws Exception { eq(new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE},SwapNumbers.swap(Integer.MIN_VALUE,Integer.MAX_VALUE)); }
    public static void main(String[] args) {
        run("basic_01", SwapNumbersChecks::basic_01);
        run("basic_02", SwapNumbersChecks::basic_02);
        run("edge_03", SwapNumbersChecks::edge_03);
        run("edge_04", SwapNumbersChecks::edge_04);
    }
}
