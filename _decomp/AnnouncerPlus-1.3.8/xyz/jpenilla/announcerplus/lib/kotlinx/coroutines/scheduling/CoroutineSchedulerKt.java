// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¨\u0006\u0005" }, d2 = { "isSchedulerWorker", "", "thread", "Ljava/lang/Thread;", "mayNotBlock", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class CoroutineSchedulerKt
{
    @JvmName(name = "isSchedulerWorker")
    public static final boolean isSchedulerWorker(@NotNull final Thread thread) {
        return thread instanceof CoroutineScheduler.Worker;
    }
    
    @JvmName(name = "mayNotBlock")
    public static final boolean mayNotBlock(@NotNull final Thread thread) {
        return thread instanceof CoroutineScheduler.Worker && ((CoroutineScheduler.Worker)thread).state == CoroutineScheduler.WorkerState.CPU_ACQUIRED;
    }
}
