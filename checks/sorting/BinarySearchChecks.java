package sorting;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class BinarySearchChecks {
    public static void basic_01() throws Exception { eq(3,BinarySearch.binarySearch(new int[]{1,3,5,7,9},7)); }
    public static void basic_02() throws Exception { eq(-1,BinarySearch.binarySearch(new int[]{1,3,5},2)); }
    public static void basic_03() throws Exception { eq(0,BinarySearch.binarySearch(new int[]{9},9)); }
    public static void edge_04() throws Exception { eq(-1,BinarySearch.binarySearch(new int[]{},1)); }
    public static void edge_05() throws Exception { int[] a={1,2,2,3};int i=BinarySearch.binarySearch(a,2);eq(true,i>=0&&i<a.length&&a[i]==2); }
    public static void main(String[] args) {
        run("basic_01", BinarySearchChecks::basic_01);
        run("basic_02", BinarySearchChecks::basic_02);
        run("basic_03", BinarySearchChecks::basic_03);
        run("edge_04", BinarySearchChecks::edge_04);
        run("edge_05", BinarySearchChecks::edge_05);
    }
}
