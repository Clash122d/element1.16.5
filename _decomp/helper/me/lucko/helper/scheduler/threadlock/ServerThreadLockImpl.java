// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler.threadlock;

import org.bukkit.plugin.Plugin;
import me.lucko.helper.internal.LoaderUtils;
import org.bukkit.Bukkit;
import me.lucko.helper.promise.ThreadContext;
import java.util.concurrent.CountDownLatch;

final class ServerThreadLockImpl implements ServerThreadLock
{
    private final CountDownLatch obtainedSignal;
    private final CountDownLatch doneSignal;
    
    ServerThreadLockImpl() {
        this.obtainedSignal = new CountDownLatch(1);
        this.doneSignal = new CountDownLatch(1);
        if (ThreadContext.forCurrentThread() == ThreadContext.SYNC) {
            this.obtainedSignal.countDown();
            return;
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)LoaderUtils.getPlugin(), this::signal);
        this.await();
    }
    
    @Override
    public void close() {
        this.doneSignal.countDown();
    }
    
    private void await() {
        try {
            this.obtainedSignal.await();
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    private void signal() {
        this.obtainedSignal.countDown();
        try {
            this.doneSignal.await();
        }
        catch (final InterruptedException e) {
            e.printStackTrace();
        }
    }
}
