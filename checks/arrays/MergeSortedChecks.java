package arrays;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class MergeSortedChecks {
    public static void basic_01() throws Exception { eq(new int[]{1,2,3,4,5,6},MergeSorted.mergeSorted(new int[]{1,3,5},new int[]{2,4,6})); }
    public static void basic_02() throws Exception { eq(new int[]{1,1,2},MergeSorted.mergeSorted(new int[]{1},new int[]{1,2})); }
    public static void basic_03() throws Exception { eq(new int[]{1,2,3},MergeSorted.mergeSorted(new int[]{1,2,3},new int[]{})); }
    public static void edge_04() throws Exception { eq(new int[]{},MergeSorted.mergeSorted(new int[]{},new int[]{})); }
    public static void edge_05() throws Exception { eq(new int[]{-2,-1},MergeSorted.mergeSorted(new int[]{-1},new int[]{-2})); }
    public static void main(String[] args) {
        run("basic_01", MergeSortedChecks::basic_01);
        run("basic_02", MergeSortedChecks::basic_02);
        run("basic_03", MergeSortedChecks::basic_03);
        run("edge_04", MergeSortedChecks::edge_04);
        run("edge_05", MergeSortedChecks::edge_05);
    }
}
