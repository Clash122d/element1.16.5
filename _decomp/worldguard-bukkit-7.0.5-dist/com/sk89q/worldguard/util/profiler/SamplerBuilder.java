// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profiler;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.Map;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.management.ManagementFactory;
import java.util.TreeMap;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.management.ThreadMXBean;
import java.util.SortedMap;
import java.util.TimerTask;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;
import java.lang.management.ThreadInfo;
import java.util.function.Predicate;
import java.util.Timer;

public class SamplerBuilder
{
    private static final Timer timer;
    private int interval;
    private long runTime;
    private Predicate<ThreadInfo> threadFilter;
    
    public SamplerBuilder() {
        this.interval = 100;
        this.runTime = TimeUnit.MINUTES.toMillis(5L);
        this.threadFilter = (thread -> true);
    }
    
    public int getInterval() {
        return this.interval;
    }
    
    public void setInterval(final int interval) {
        Preconditions.checkArgument(interval >= 1, (Object)"interval >= 1");
        this.interval = interval;
    }
    
    public Predicate<ThreadInfo> getThreadFilter() {
        return this.threadFilter;
    }
    
    public void setThreadFilter(final Predicate<ThreadInfo> threadFilter) {
        Preconditions.checkNotNull((Object)threadFilter, (Object)"threadFilter");
        this.threadFilter = threadFilter;
    }
    
    public long getRunTime(final TimeUnit timeUnit) {
        return timeUnit.convert(this.runTime, TimeUnit.MILLISECONDS);
    }
    
    public void setRunTime(final long time, final TimeUnit timeUnit) {
        Preconditions.checkArgument(time > 0L, (Object)"time > 0");
        this.runTime = timeUnit.toMillis(time);
    }
    
    public Sampler start() {
        final Sampler sampler = new Sampler(this.interval, (Predicate)this.threadFilter, System.currentTimeMillis() + this.runTime);
        SamplerBuilder.timer.scheduleAtFixedRate(sampler, 0L, this.interval);
        return sampler;
    }
    
    static {
        timer = new Timer("WorldGuard Sampler", true);
    }
    
    public static class Sampler extends TimerTask
    {
        private final int interval;
        private final Predicate<ThreadInfo> threadFilter;
        private final long endTime;
        private final SortedMap<String, StackNode> nodes;
        private final ThreadMXBean threadBean;
        private final SettableFuture<Sampler> future;
        
        private Sampler(final int interval, final Predicate<ThreadInfo> threadFilter, final long endTime) {
            this.nodes = new TreeMap<String, StackNode>();
            this.threadBean = ManagementFactory.getThreadMXBean();
            this.future = (SettableFuture<Sampler>)SettableFuture.create();
            this.interval = interval;
            this.threadFilter = threadFilter;
            this.endTime = endTime;
        }
        
        public ListenableFuture<Sampler> getFuture() {
            return (ListenableFuture<Sampler>)this.future;
        }
        
        private Map<String, StackNode> getData() {
            return this.nodes;
        }
        
        private StackNode getNode(final String name) {
            StackNode node = this.nodes.get(name);
            if (node == null) {
                node = new StackNode(name);
                this.nodes.put(name, node);
            }
            return node;
        }
        
        @Override
        public boolean cancel() {
            this.future.setException((Throwable)new CancellationException());
            return super.cancel();
        }
        
        @Override
        public synchronized void run() {
            try {
                if (this.endTime <= System.currentTimeMillis()) {
                    this.future.set((Object)this);
                    this.cancel();
                    return;
                }
                final ThreadInfo[] dumpAllThreads;
                final ThreadInfo[] threadDumps = dumpAllThreads = this.threadBean.dumpAllThreads(false, false);
                for (final ThreadInfo threadInfo : dumpAllThreads) {
                    final String threadName = threadInfo.getThreadName();
                    final StackTraceElement[] stack = threadInfo.getStackTrace();
                    if (threadName != null && stack != null && this.threadFilter.test(threadInfo)) {
                        final StackNode node = this.getNode(threadName);
                        node.log(stack, this.interval);
                    }
                }
            }
            catch (final Throwable t) {
                this.future.setException(t);
                super.cancel();
            }
        }
        
        @Override
        public String toString() {
            final StringBuilder builder = new StringBuilder();
            for (final Map.Entry<String, StackNode> entry : this.getData().entrySet()) {
                builder.append(entry.getKey());
                builder.append(" ");
                builder.append(entry.getValue().getTotalTime()).append("ms");
                builder.append("\n");
                entry.getValue().writeString(builder, 1);
            }
            return builder.toString();
        }
    }
}
