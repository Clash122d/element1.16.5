// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.util;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicInteger;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.util.concurrent.ThreadFactory;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/util/AsyncTasksThreadFactory;", "Ljava/util/concurrent/ThreadFactory;", "<init>", "()V", "threadNumber", "Ljava/util/concurrent/atomic/AtomicInteger;", "newThread", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "AnnouncerPlus" })
public final class AsyncTasksThreadFactory implements ThreadFactory
{
    @NotNull
    private final AtomicInteger threadNumber;
    
    public AsyncTasksThreadFactory() {
        this.threadNumber = new AtomicInteger(1);
    }
    
    @NotNull
    @Override
    public Thread newThread(@NotNull final Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        final Thread $this$newThread_u24lambda_u240 = new Thread(null, r, "AnnouncerPlus-Async-Task-Thread-" + this.threadNumber.getAndIncrement(), 0L);
        final int n = 0;
        $this$newThread_u24lambda_u240.setDaemon(true);
        return $this$newThread_u24lambda_u240;
    }
}
