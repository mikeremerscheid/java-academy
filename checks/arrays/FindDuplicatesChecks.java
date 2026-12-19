package arrays;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class FindDuplicatesChecks {
    public static void basic_01() throws Exception { eq(Set.of(2,3),FindDuplicates.findDuplicates(new int[]{4,3,2,7,8,2,3,1})); }
    public static void basic_02() throws Exception { eq(Set.of(1),FindDuplicates.findDuplicates(new int[]{1,1,1})); }
    public static void basic_03() throws Exception { eq(Set.of(),FindDuplicates.findDuplicates(new int[]{1,2})); }
    public static void edge_04() throws Exception { eq(Set.of(),FindDuplicates.findDuplicates(new int[]{})); }
    public static void edge_05() throws Exception { eq(Set.of(-1),FindDuplicates.findDuplicates(new int[]{-1,-1,0})); }
    public static void main(String[] args) {
        run("basic_01", FindDuplicatesChecks::basic_01);
        run("basic_02", FindDuplicatesChecks::basic_02);
        run("basic_03", FindDuplicatesChecks::basic_03);
        run("edge_04", FindDuplicatesChecks::edge_04);
        run("edge_05", FindDuplicatesChecks::edge_05);
    }
}
