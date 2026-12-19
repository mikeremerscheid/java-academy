package arrays;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class TwoSumChecks {
    public static void basic_01() throws Exception { pair(new int[]{0,1},TwoSum.twoSum(new int[]{2,7,11,15},9)); }
    public static void basic_02() throws Exception { pair(new int[]{1,2},TwoSum.twoSum(new int[]{3,2,4},6)); }
    public static void basic_03() throws Exception { pair(new int[]{0,1},TwoSum.twoSum(new int[]{3,3},6)); }
    public static void edge_04() throws Exception { pair(new int[]{0,2},TwoSum.twoSum(new int[]{-3,4,3},0)); }
    public static void edge_05() throws Exception { pair(new int[]{2,3},TwoSum.twoSum(new int[]{Integer.MAX_VALUE,1,-5,5},0)); }
    public static void main(String[] args) {
        run("basic_01", TwoSumChecks::basic_01);
        run("basic_02", TwoSumChecks::basic_02);
        run("basic_03", TwoSumChecks::basic_03);
        run("edge_04", TwoSumChecks::edge_04);
        run("edge_05", TwoSumChecks::edge_05);
    }
}
