// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.java;

import java.util.concurrent.TimeUnit;
import java.util.List;
import me.lucko.spark.common.sampler.node.ThreadNode;
import java.lang.management.ThreadInfo;
import me.lucko.spark.common.sampler.ThreadGrouper;
import java.util.concurrent.ExecutorService;
import me.lucko.spark.common.sampler.node.StackTraceNode;
import me.lucko.spark.common.sampler.aggregator.AbstractDataAggregator;

public abstract class JavaDataAggregator extends AbstractDataAggregator
{
    private static final StackTraceNode.Describer<StackTraceElement> STACK_TRACE_DESCRIBER;
    protected final ExecutorService workerPool;
    protected final int interval;
    private final boolean ignoreSleeping;
    private final boolean ignoreNative;
    
    public JavaDataAggregator(final ExecutorService workerPool, final ThreadGrouper threadGrouper, final int interval, final boolean ignoreSleeping, final boolean ignoreNative) {
        super(threadGrouper);
        this.workerPool = workerPool;
        this.interval = interval;
        this.ignoreSleeping = ignoreSleeping;
        this.ignoreNative = ignoreNative;
    }
    
    public abstract void insertData(final ThreadInfo p0, final int p1);
    
    protected void writeData(final ThreadInfo threadInfo, final int window) {
        if (this.ignoreSleeping && isSleeping(threadInfo)) {
            return;
        }
        if (this.ignoreNative && threadInfo.isInNative()) {
            return;
        }
        try {
            final ThreadNode node = this.getNode(this.threadGrouper.getGroup(threadInfo.getThreadId(), threadInfo.getThreadName()));
            node.log(JavaDataAggregator.STACK_TRACE_DESCRIBER, threadInfo.getStackTrace(), this.interval, window);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public List<ThreadNode> exportData() {
        this.workerPool.shutdown();
        try {
            this.workerPool.awaitTermination(15L, TimeUnit.SECONDS);
        }
        catch (final InterruptedException e) {
            e.printStackTrace();
        }
        return super.exportData();
    }
    
    private static boolean isSleeping(final ThreadInfo thread) {
        if (thread.getThreadState() == Thread.State.WAITING || thread.getThreadState() == Thread.State.TIMED_WAITING) {
            return true;
        }
        final StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace.length == 0) {
            return false;
        }
        final StackTraceElement call = stackTrace[0];
        final String clazz = call.getClassName();
        final String method = call.getMethodName();
        return (clazz.equals("java.lang.Thread") && method.equals("yield")) || (clazz.equals("jdk.internal.misc.Unsafe") && method.equals("park")) || (clazz.equals("sun.misc.Unsafe") && method.equals("park"));
    }
    
    static {
        STACK_TRACE_DESCRIBER = ((element, parent) -> {
            final int parentLineNumber = (parent == null) ? -1 : parent.getLineNumber();
            return new StackTraceNode.Description(element.getClassName(), element.getMethodName(), element.getLineNumber(), parentLineNumber);
        });
    }
}
