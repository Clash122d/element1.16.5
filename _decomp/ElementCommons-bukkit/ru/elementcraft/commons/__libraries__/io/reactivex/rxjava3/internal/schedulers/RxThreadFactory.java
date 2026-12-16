// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class RxThreadFactory extends AtomicLong implements ThreadFactory
{
    private static final long serialVersionUID = -7789753024099756196L;
    final String prefix;
    final int priority;
    final boolean nonBlocking;
    
    public RxThreadFactory(final String prefix) {
        this(prefix, 5, false);
    }
    
    public RxThreadFactory(final String prefix, final int priority) {
        this(prefix, priority, false);
    }
    
    public RxThreadFactory(final String prefix, final int priority, final boolean nonBlocking) {
        this.prefix = prefix;
        this.priority = priority;
        this.nonBlocking = nonBlocking;
    }
    
    @Override
    public Thread newThread(@NonNull final Runnable r) {
        final StringBuilder nameBuilder = new StringBuilder(this.prefix).append('-').append(this.incrementAndGet());
        final String name = nameBuilder.toString();
        final Thread t = this.nonBlocking ? new RxCustomThread(r, name) : new Thread(r, name);
        t.setPriority(this.priority);
        t.setDaemon(true);
        return t;
    }
    
    @Override
    public String toString() {
        return "RxThreadFactory[" + this.prefix + "]";
    }
    
    static final class RxCustomThread extends Thread implements NonBlockingThread
    {
        RxCustomThread(final Runnable run, final String name) {
            super(run, name);
        }
    }
}
