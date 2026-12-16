// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.eviction;

import java.util.concurrent.CompletionStage;
import java.util.concurrent.TimeUnit;
import java.util.LinkedList;
import org.slf4j.LoggerFactory;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import java.util.Deque;
import org.slf4j.Logger;
import io.netty.util.TimerTask;

abstract class EvictionTask implements TimerTask
{
    private final Logger log;
    final Deque<Integer> sizeHistory;
    final int minDelay;
    final int maxDelay;
    final int keysLimit;
    int delay;
    final CommandAsyncExecutor executor;
    volatile Timeout timeout;
    
    EvictionTask(final CommandAsyncExecutor executor) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.sizeHistory = new LinkedList<Integer>();
        this.delay = 5;
        this.executor = executor;
        this.minDelay = executor.getServiceManager().getCfg().getMinCleanUpDelay();
        this.maxDelay = executor.getServiceManager().getCfg().getMaxCleanUpDelay();
        this.keysLimit = executor.getServiceManager().getCfg().getCleanUpKeysAmount();
        this.delay = this.minDelay;
    }
    
    public void schedule() {
        this.timeout = this.executor.getServiceManager().newTimeout((TimerTask)this, this.delay, TimeUnit.SECONDS);
    }
    
    public void cancel() {
        this.timeout.cancel();
    }
    
    abstract CompletionStage<Integer> execute();
    
    abstract String getName();
    
    public void run(final Timeout timeout) {
        if (this.executor.getServiceManager().isShuttingDown()) {
            return;
        }
        final CompletionStage<Integer> future = this.execute();
        future.whenComplete((size, e) -> {
            if (e != null) {
                this.log.error("Unable to evict elements for '{}'", (Object)this.getName(), (Object)e);
                this.schedule();
            }
            else {
                this.log.debug("{} elements evicted. Object name: {}", (Object)size, (Object)this.getName());
                if (size == -1) {
                    this.schedule();
                }
                else {
                    if (this.sizeHistory.size() == 2) {
                        if (this.sizeHistory.peekFirst() > this.sizeHistory.peekLast() && this.sizeHistory.peekLast() > size) {
                            this.delay = Math.min(this.maxDelay, (int)(this.delay * 1.5));
                        }
                        if (this.sizeHistory.peekFirst() == (int)this.sizeHistory.peekLast() && this.sizeHistory.peekLast() == (int)size) {
                            if (size >= this.keysLimit) {
                                this.delay = Math.max(this.minDelay, this.delay / 4);
                            }
                            if (size == 0) {
                                this.delay = Math.min(this.maxDelay, (int)(this.delay * 1.5));
                            }
                        }
                        this.sizeHistory.pollFirst();
                    }
                    this.sizeHistory.add(size);
                    this.schedule();
                }
            }
        });
    }
}
