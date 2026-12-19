package arrays;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class ReverseArrayChecks {
    public static void basic_01() throws Exception { int[] a={1,2,3}; ReverseArray.reverseArray(a);eq(new int[]{3,2,1},a); }
    public static void basic_02() throws Exception { int[] a={1,2,3,4};ReverseArray.reverseArray(a);eq(new int[]{4,3,2,1},a); }
    public static void basic_03() throws Exception { int[] a={1,1,2};ReverseArray.reverseArray(a);eq(new int[]{2,1,1},a); }
    public static void edge_04() throws Exception { int[] a={};ReverseArray.reverseArray(a);eq(new int[]{},a); }
    public static void edge_05() throws Exception { int[] a={7};ReverseArray.reverseArray(a);eq(new int[]{7},a); }
    public static void main(String[] args) {
        run("basic_01", ReverseArrayChecks::basic_01);
        run("basic_02", ReverseArrayChecks::basic_02);
        run("basic_03", ReverseArrayChecks::basic_03);
        run("edge_04", ReverseArrayChecks::edge_04);
        run("edge_05", ReverseArrayChecks::edge_05);
    }
}
