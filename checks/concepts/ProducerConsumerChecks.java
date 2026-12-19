package concepts;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class ProducerConsumerChecks {
    public static void basic_01() throws Exception { eq(List.of(1,2,3),ProducerConsumer.transfer(3,2)); }
    public static void basic_02() throws Exception { eq(List.of(1,2,3,4,5),ProducerConsumer.transfer(5,1)); }
    public static void basic_03() throws Exception { eq(java.util.stream.IntStream.rangeClosed(1,100).boxed().toList(),ProducerConsumer.transfer(100,5)); }
    public static void edge_04() throws Exception { eq(List.of(),ProducerConsumer.transfer(0,1)); }
    public static void edge_05() throws Exception { raises(IllegalArgumentException.class,()->ProducerConsumer.transfer(2,0)); }
    public static void main(String[] args) {
        run("basic_01", ProducerConsumerChecks::basic_01);
        run("basic_02", ProducerConsumerChecks::basic_02);
        run("basic_03", ProducerConsumerChecks::basic_03);
        run("edge_04", ProducerConsumerChecks::edge_04);
        run("edge_05", ProducerConsumerChecks::edge_05);
    }
}
