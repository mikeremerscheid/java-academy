package arrays;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class MaxSubarrayChecks {
    public static void basic_01() throws Exception { eq(6,MaxSubarray.maxSubarraySum(new int[]{-2,1,-3,4,-1,2,1,-5,4})); }
    public static void basic_02() throws Exception { eq(6,MaxSubarray.maxSubarraySum(new int[]{1,2,3})); }
    public static void basic_03() throws Exception { eq(-2,MaxSubarray.maxSubarraySum(new int[]{-5,-2,-7})); }
    public static void edge_04() throws Exception { eq(0,MaxSubarray.maxSubarraySum(new int[]{0})); }
    public static void edge_05() throws Exception { raises(IllegalArgumentException.class,()->MaxSubarray.maxSubarraySum(new int[]{})); }
    public static void main(String[] args) {
        run("basic_01", MaxSubarrayChecks::basic_01);
        run("basic_02", MaxSubarrayChecks::basic_02);
        run("basic_03", MaxSubarrayChecks::basic_03);
        run("edge_04", MaxSubarrayChecks::edge_04);
        run("edge_05", MaxSubarrayChecks::edge_05);
    }
}
