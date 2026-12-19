package numbers;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class ArmstrongNumberChecks {
    public static void basic_01() throws Exception { eq(true,ArmstrongNumber.isArmstrong(153)); }
    public static void basic_02() throws Exception { eq(false,ArmstrongNumber.isArmstrong(154)); }
    public static void basic_03() throws Exception { eq(true,ArmstrongNumber.isArmstrong(9474)); }
    public static void edge_04() throws Exception { eq(true,ArmstrongNumber.isArmstrong(0)); }
    public static void edge_05() throws Exception { eq(false,ArmstrongNumber.isArmstrong(-153)); }
    public static void main(String[] args) {
        run("basic_01", ArmstrongNumberChecks::basic_01);
        run("basic_02", ArmstrongNumberChecks::basic_02);
        run("basic_03", ArmstrongNumberChecks::basic_03);
        run("edge_04", ArmstrongNumberChecks::edge_04);
        run("edge_05", ArmstrongNumberChecks::edge_05);
    }
}
