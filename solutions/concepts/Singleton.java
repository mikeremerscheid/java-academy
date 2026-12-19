package concepts;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 40: THREAD-SAFE SINGLETON. See lessons/40.md. */
public class Singleton {
    private Singleton(){}
    private static class Holder {static final Singleton INSTANCE=new Singleton();}
    public static Singleton getInstance(){return Holder.INSTANCE;}
}
