// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.concurrent.Executors;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.function.Consumer;
import dev.lone.itemsadder.Main;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitScheduler;
import java.util.ListIterator;
import java.util.concurrent.ExecutorService;
import org.bukkit.scheduler.BukkitTask;
import java.util.List;
import java.util.HashMap;

public class rA
{
    private static final HashMap<String, List<BukkitTask>> Uc;
    private static final ExecutorService Ud;
    
    private static String pq() {
        return Thread.currentThread().getStackTrace()[3].getClassName();
    }
    
    public static void m(final Class clazz) {
        final List list = rA.Uc.get(clazz.getName());
        if (list != null) {
            final ListIterator listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                final BukkitTask bukkitTask = (BukkitTask)listIterator.next();
                if (bukkitTask != null) {
                    bukkitTask.cancel();
                }
                listIterator.remove();
            }
        }
    }
    
    public static BukkitScheduler pr() {
        return Bukkit.getServer().getScheduler();
    }
    
    public static void c(final Runnable runnable) {
        Bukkit.getScheduler().runTaskAsynchronously(Main.iV(), runnable);
    }
    
    public static void a(final Runnable runnable, final long n) {
        Bukkit.getScheduler().runTaskLaterAsynchronously(Main.iV(), runnable, n);
    }
    
    public static BukkitTask a(final Consumer<BukkitRunnable> consumer, final long n, final long n2) {
        final BukkitTask runTaskTimerAsynchronously = new rB(consumer).runTaskTimerAsynchronously((Plugin)Main.iU(), n, n2);
        rA.Uc.computeIfAbsent(pq(), p0 -> new ArrayList()).add(runTaskTimerAsynchronously);
        return runTaskTimerAsynchronously;
    }
    
    public static void d(final Runnable runnable) {
        Bukkit.getScheduler().runTask(Main.iV(), runnable);
    }
    
    public static void b(final Runnable runnable, final long n) {
        Bukkit.getScheduler().runTaskLater(Main.iV(), runnable, n);
    }
    
    public static void a(final Runnable runnable, final long n, final boolean b) {
        if (b) {
            Bukkit.getScheduler().runTaskLater(Main.iV(), runnable, n);
        }
        else {
            runnable.run();
        }
    }
    
    public static BukkitTask b(final Consumer<BukkitRunnable> consumer, final long n, final long n2) {
        final BukkitTask runTaskTimer = new rC(consumer).runTaskTimer((Plugin)Main.iU(), n, n2);
        rA.Uc.computeIfAbsent(pq(), p0 -> new ArrayList()).add(runTaskTimer);
        return runTaskTimer;
    }
    
    public static void c(final Runnable runnable, final long n) {
        rA.Uc.computeIfAbsent(pq(), p0 -> new ArrayList()).add(Bukkit.getScheduler().runTaskTimer(Main.iV(), runnable, n, n));
    }
    
    public static void d(final Runnable runnable, final boolean b) {
        if (b) {
            rA.Ud.submit(runnable);
        }
        else {
            runnable.run();
        }
    }
    
    public static void e(final Runnable runnable) {
        rA.Ud.submit(runnable);
    }
    
    public static void a(final Runnable runnable, final int n) {
        rA.Ud.submit(() -> {
            try {
                Thread.sleep(n2);
            }
            catch (final InterruptedException ex) {}
            runnable2.run();
        });
    }
    
    public static void e(final Runnable runnable, final boolean b) {
        a(runnable, b, 0L);
    }
    
    public static void a(final Runnable runnable, final boolean b, final long n) {
        if (b) {
            b(runnable, n);
        }
        else {
            runnable.run();
        }
    }
    
    static {
        Uc = new HashMap<String, List<BukkitTask>>();
        Ud = Executors.newCachedThreadPool();
    }
}
