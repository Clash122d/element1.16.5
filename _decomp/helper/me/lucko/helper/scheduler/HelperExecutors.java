// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler;

import org.bukkit.plugin.Plugin;
import me.lucko.helper.internal.LoaderUtils;
import org.bukkit.Bukkit;
import me.lucko.helper.internal.exception.HelperExceptions;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Executor;

public final class HelperExecutors
{
    private static final Executor SYNC_BUKKIT;
    private static final Executor ASYNC_BUKKIT;
    private static final HelperAsyncExecutor ASYNC_HELPER;
    
    public static Executor sync() {
        return HelperExecutors.SYNC_BUKKIT;
    }
    
    public static ScheduledExecutorService asyncHelper() {
        return HelperExecutors.ASYNC_HELPER;
    }
    
    public static Executor asyncBukkit() {
        return HelperExecutors.ASYNC_BUKKIT;
    }
    
    public static void shutdown() {
        HelperExecutors.ASYNC_HELPER.cancelRepeatingTasks();
    }
    
    @Deprecated
    public static Runnable wrapRunnable(final Runnable runnable) {
        return HelperExceptions.wrapSchedulerTask(runnable);
    }
    
    private HelperExecutors() {
    }
    
    static {
        SYNC_BUKKIT = new BukkitSyncExecutor();
        ASYNC_BUKKIT = new BukkitAsyncExecutor();
        ASYNC_HELPER = new HelperAsyncExecutor();
    }
    
    private static final class BukkitSyncExecutor implements Executor
    {
        @Override
        public void execute(final Runnable runnable) {
            Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)LoaderUtils.getPlugin(), HelperExceptions.wrapSchedulerTask(runnable));
        }
    }
    
    private static final class BukkitAsyncExecutor implements Executor
    {
        @Override
        public void execute(final Runnable runnable) {
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)LoaderUtils.getPlugin(), HelperExceptions.wrapSchedulerTask(runnable));
        }
    }
}
