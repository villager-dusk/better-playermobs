package net.bili114514;


import net.minecraftforge.fml.common.Mod;


import java.util.AbstractMap;
import java.util.Collection;
import java.util.concurrent.ConcurrentLinkedQueue;

@Mod("better_playermobs")
public class BetterPlayermobsMain {
    public static final String MODID = "better_playermobs";
    private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();
    public BetterPlayermobsMain(){
    }
    public static void queueServerWork(int tick, Runnable action) {
        workQueue.add(new AbstractMap.SimpleEntry(action, tick));
    }
}
