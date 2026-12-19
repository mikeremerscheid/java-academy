package arrays;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class LargestTwoChecks {
    public static void basic_01() throws Exception { eq(new int[]{35,34},LargestTwo.largestTwo(new int[]{12,35,1,10,34,1})); }
    public static void basic_02() throws Exception { eq(new int[]{5,2},LargestTwo.largestTwo(new int[]{5,5,2})); }
    public static void basic_03() throws Exception { eq(new int[]{-1,-2},LargestTwo.largestTwo(new int[]{-2,-1,-3})); }
    public static void edge_04() throws Exception { raises(IllegalArgumentException.class,()->LargestTwo.largestTwo(new int[]{1,1})); }
    public static void edge_05() throws Exception { eq(new int[]{0,Integer.MIN_VALUE},LargestTwo.largestTwo(new int[]{0,Integer.MIN_VALUE})); }
    public static void main(String[] args) {
        run("basic_01", LargestTwoChecks::basic_01);
        run("basic_02", LargestTwoChecks::basic_02);
        run("basic_03", LargestTwoChecks::basic_03);
        run("edge_04", LargestTwoChecks::edge_04);
        run("edge_05", LargestTwoChecks::edge_05);
    }
}
