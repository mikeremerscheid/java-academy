package arrays;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class MoveZerosChecks {
    public static void basic_01() throws Exception { int[] a={0,1,0,3,12};MoveZeros.moveZeros(a);eq(new int[]{1,3,12,0,0},a); }
    public static void basic_02() throws Exception { int[] a={1,0,2,0};MoveZeros.moveZeros(a);eq(new int[]{1,2,0,0},a); }
    public static void basic_03() throws Exception { int[] a={1,2};MoveZeros.moveZeros(a);eq(new int[]{1,2},a); }
    public static void edge_04() throws Exception { int[] a={};MoveZeros.moveZeros(a);eq(new int[]{},a); }
    public static void edge_05() throws Exception { int[] a={0,0};MoveZeros.moveZeros(a);eq(new int[]{0,0},a); }
    public static void main(String[] args) {
        run("basic_01", MoveZerosChecks::basic_01);
        run("basic_02", MoveZerosChecks::basic_02);
        run("basic_03", MoveZerosChecks::basic_03);
        run("edge_04", MoveZerosChecks::edge_04);
        run("edge_05", MoveZerosChecks::edge_05);
    }
}
