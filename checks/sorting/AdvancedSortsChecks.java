package sorting;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class AdvancedSortsChecks {
    public static void basic_01() throws Exception { int[] a={3,1,2};AdvancedSorts.mergeSort(a);eq(new int[]{1,2,3},a); }
    public static void basic_02() throws Exception { int[] a={2,2,-1};AdvancedSorts.mergeSort(a);eq(new int[]{-1,2,2},a); }
    public static void basic_03() throws Exception { int[] a={};AdvancedSorts.mergeSort(a);eq(new int[]{},a); }
    public static void basic_04() throws Exception { int[] a={1,2,3};AdvancedSorts.mergeSort(a);eq(new int[]{1,2,3},a); }
    public static void edge_05() throws Exception { int[] a={3,1,2};AdvancedSorts.quickSort(a);eq(new int[]{1,2,3},a); }
    public static void edge_06() throws Exception { int[] a={2,2,-1};AdvancedSorts.quickSort(a);eq(new int[]{-1,2,2},a); }
    public static void edge_07() throws Exception { int[] a={};AdvancedSorts.quickSort(a);eq(new int[]{},a); }
    public static void edge_08() throws Exception { int[] a={1,2,3};AdvancedSorts.quickSort(a);eq(new int[]{1,2,3},a); }
    public static void main(String[] args) {
        run("basic_01", AdvancedSortsChecks::basic_01);
        run("basic_02", AdvancedSortsChecks::basic_02);
        run("basic_03", AdvancedSortsChecks::basic_03);
        run("basic_04", AdvancedSortsChecks::basic_04);
        run("edge_05", AdvancedSortsChecks::edge_05);
        run("edge_06", AdvancedSortsChecks::edge_06);
        run("edge_07", AdvancedSortsChecks::edge_07);
        run("edge_08", AdvancedSortsChecks::edge_08);
    }
}
