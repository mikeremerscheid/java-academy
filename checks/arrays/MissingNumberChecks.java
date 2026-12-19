package arrays;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class MissingNumberChecks {
    public static void basic_01() throws Exception { eq(3,MissingNumber.findMissing(new int[]{1,2,4,5},5)); }
    public static void basic_02() throws Exception { eq(1,MissingNumber.findMissing(new int[]{2,3},3)); }
    public static void basic_03() throws Exception { eq(3,MissingNumber.findMissing(new int[]{1,2},3)); }
    public static void edge_04() throws Exception { eq(1,MissingNumber.findMissing(new int[]{},1)); }
    public static void edge_05() throws Exception { eq(2,MissingNumber.findMissing(new int[]{4,3,1},4)); }
    public static void main(String[] args) {
        run("basic_01", MissingNumberChecks::basic_01);
        run("basic_02", MissingNumberChecks::basic_02);
        run("basic_03", MissingNumberChecks::basic_03);
        run("edge_04", MissingNumberChecks::edge_04);
        run("edge_05", MissingNumberChecks::edge_05);
    }
}
