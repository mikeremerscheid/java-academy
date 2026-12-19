package sorting;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class ElementarySortsChecks {
    public static void basic_01() throws Exception { int[] a={3,1,2};ElementarySorts.bubbleSort(a);eq(new int[]{1,2,3},a); }
    public static void basic_02() throws Exception { int[] a={2,2,-1};ElementarySorts.bubbleSort(a);eq(new int[]{-1,2,2},a); }
    public static void basic_03() throws Exception { int[] a={};ElementarySorts.bubbleSort(a);eq(new int[]{},a); }
    public static void basic_04() throws Exception { int[] a={1,2,3};ElementarySorts.bubbleSort(a);eq(new int[]{1,2,3},a); }
    public static void basic_05() throws Exception { int[] a={3,1,2};ElementarySorts.selectionSort(a);eq(new int[]{1,2,3},a); }
    public static void basic_06() throws Exception { int[] a={2,2,-1};ElementarySorts.selectionSort(a);eq(new int[]{-1,2,2},a); }
    public static void edge_07() throws Exception { int[] a={};ElementarySorts.selectionSort(a);eq(new int[]{},a); }
    public static void edge_08() throws Exception { int[] a={1,2,3};ElementarySorts.selectionSort(a);eq(new int[]{1,2,3},a); }
    public static void edge_09() throws Exception { int[] a={3,1,2};ElementarySorts.insertionSort(a);eq(new int[]{1,2,3},a); }
    public static void edge_10() throws Exception { int[] a={2,2,-1};ElementarySorts.insertionSort(a);eq(new int[]{-1,2,2},a); }
    public static void edge_11() throws Exception { int[] a={};ElementarySorts.insertionSort(a);eq(new int[]{},a); }
    public static void edge_12() throws Exception { int[] a={1,2,3};ElementarySorts.insertionSort(a);eq(new int[]{1,2,3},a); }
    public static void main(String[] args) {
        run("basic_01", ElementarySortsChecks::basic_01);
        run("basic_02", ElementarySortsChecks::basic_02);
        run("basic_03", ElementarySortsChecks::basic_03);
        run("basic_04", ElementarySortsChecks::basic_04);
        run("basic_05", ElementarySortsChecks::basic_05);
        run("basic_06", ElementarySortsChecks::basic_06);
        run("edge_07", ElementarySortsChecks::edge_07);
        run("edge_08", ElementarySortsChecks::edge_08);
        run("edge_09", ElementarySortsChecks::edge_09);
        run("edge_10", ElementarySortsChecks::edge_10);
        run("edge_11", ElementarySortsChecks::edge_11);
        run("edge_12", ElementarySortsChecks::edge_12);
    }
}
