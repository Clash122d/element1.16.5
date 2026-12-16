// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import java.util.concurrent.ThreadFactory;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class NewThreadScheduler extends Scheduler
{
    final ThreadFactory threadFactory;
    private static final String THREAD_NAME_PREFIX = "RxNewThreadScheduler";
    private static final RxThreadFactory THREAD_FACTORY;
    private static final String KEY_NEWTHREAD_PRIORITY = "rx3.newthread-priority";
    
    public NewThreadScheduler() {
        this(NewThreadScheduler.THREAD_FACTORY);
    }
    
    public NewThreadScheduler(final ThreadFactory threadFactory) {
        this.threadFactory = threadFactory;
    }
    
    @NonNull
    @Override
    public Worker createWorker() {
        return new NewThreadWorker(this.threadFactory);
    }
    
    static {
        final int priority = Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5)));
        THREAD_FACTORY = new RxThreadFactory("RxNewThreadScheduler", priority);
    }
}
