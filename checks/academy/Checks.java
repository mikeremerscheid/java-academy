package academy;
import java.util.*;
import java.io.*;
public class Checks {
    @FunctionalInterface public interface Action { void run() throws Exception; }
    public static void eq(Object expected,Object actual) { if(!Objects.deepEquals(expected,actual)) throw new AssertionError("Expected: "+show(expected)+"; actual: "+show(actual)); }
    private static String show(Object x){return x instanceof int[] a?Arrays.toString(a):String.valueOf(x);}
    public static void pair(int[] expected,int[] actual){if(actual==null||actual.length!=2)throw new AssertionError("Expected two indices");int[] copy=actual.clone();Arrays.sort(copy);eq(expected,copy);}
    public static void raises(Class<? extends Throwable> type,Action a) throws Exception {try{a.run();}catch(Throwable t){if(type.isInstance(t))return;throw new AssertionError("Expected "+type.getSimpleName()+"; actual: "+t,t);}throw new AssertionError("Expected exception: "+type.getSimpleName());}
    public static String capture(Action a) throws Exception {PrintStream old=System.out;ByteArrayOutputStream b=new ByteArrayOutputStream();try{System.setOut(new PrintStream(b));a.run();}finally{System.setOut(old);}return b.toString().replace("\r\n","\n");}
    public static void run(String name,Action a){try{a.run();System.out.println("ACADEMY|PASS|"+name);}catch(Throwable t){System.out.println("ACADEMY|FAIL|"+name+"|"+t.toString().replace('\n',' '));}}
}
