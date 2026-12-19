package arrays;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class RotateArrayChecks {
    public static void basic_01() throws Exception { int[] a={1,2,3,4,5,6,7};RotateArray.rotate(a,3);eq(new int[]{5,6,7,1,2,3,4},a); }
    public static void basic_02() throws Exception { int[] a={1,2,3};RotateArray.rotate(a,4);eq(new int[]{3,1,2},a); }
    public static void basic_03() throws Exception { int[] a={1,2};RotateArray.rotate(a,0);eq(new int[]{1,2},a); }
    public static void edge_04() throws Exception { int[] a={};RotateArray.rotate(a,3);eq(new int[]{},a); }
    public static void edge_05() throws Exception { int[] a={1,2,3};RotateArray.rotate(a,-1);eq(new int[]{2,3,1},a); }
    public static void main(String[] args) {
        run("basic_01", RotateArrayChecks::basic_01);
        run("basic_02", RotateArrayChecks::basic_02);
        run("basic_03", RotateArrayChecks::basic_03);
        run("edge_04", RotateArrayChecks::edge_04);
        run("edge_05", RotateArrayChecks::edge_05);
    }
}
