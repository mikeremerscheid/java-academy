package concepts;
import java.util.*;
import java.util.concurrent.*;
import static academy.Checks.*;
public class SingletonChecks {
    public static void basic_01() throws Exception { eq(true,Singleton.getInstance()!=null); }
    public static void basic_02() throws Exception { eq(true,Singleton.getInstance()==Singleton.getInstance()); }
    public static void edge_03() throws Exception { eq(true,Arrays.stream(Singleton.class.getDeclaredConstructors()).allMatch(c->java.lang.reflect.Modifier.isPrivate(c.getModifiers()))); }
    public static void edge_04() throws Exception { ExecutorService pool=Executors.newFixedThreadPool(8);try{List<Future<Singleton>> fs=new ArrayList<>();for(int i=0;i<100;i++)fs.add(pool.submit(Singleton::getInstance));Singleton s=fs.get(0).get();for(var f:fs)eq(true,s==f.get());}finally{pool.shutdownNow();}; }
    public static void main(String[] args) {
        run("basic_01", SingletonChecks::basic_01);
        run("basic_02", SingletonChecks::basic_02);
        run("edge_03", SingletonChecks::edge_03);
        run("edge_04", SingletonChecks::edge_04);
    }
}
