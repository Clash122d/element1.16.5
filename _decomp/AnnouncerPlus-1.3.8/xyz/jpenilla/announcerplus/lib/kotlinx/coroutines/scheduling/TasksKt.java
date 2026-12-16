// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.SystemPropsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000,\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0010\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\b\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0012\u0010\f\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000\"\u0019\u0010\u000e\u001a\u00020\u000f*\u00020\u00108\u00c0\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0012" }, d2 = { "BLOCKING_DEFAULT_PARALLELISM", "", "CORE_POOL_SIZE", "DEFAULT_DISPATCHER_NAME", "", "DEFAULT_SCHEDULER_NAME", "IDLE_WORKER_KEEP_ALIVE_NS", "", "MAX_POOL_SIZE", "TASK_NON_BLOCKING", "TASK_PROBABLY_BLOCKING", "WORK_STEALING_TIME_RESOLUTION_NS", "schedulerTimeSource", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/TimeSource;", "isBlocking", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;", "(Lkotlinx/coroutines/scheduling/Task;)Z", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class TasksKt
{
    @NotNull
    public static final String DEFAULT_DISPATCHER_NAME = "Dispatchers.Default";
    @NotNull
    public static final String DEFAULT_SCHEDULER_NAME = "DefaultDispatcher";
    @JvmField
    public static final long WORK_STEALING_TIME_RESOLUTION_NS;
    @JvmField
    public static final int BLOCKING_DEFAULT_PARALLELISM;
    @JvmField
    public static final int CORE_POOL_SIZE;
    @JvmField
    public static final int MAX_POOL_SIZE;
    @JvmField
    public static final long IDLE_WORKER_KEEP_ALIVE_NS;
    @JvmField
    @NotNull
    public static TimeSource schedulerTimeSource;
    public static final int TASK_NON_BLOCKING = 0;
    public static final int TASK_PROBABLY_BLOCKING = 1;
    
    public static final boolean isBlocking(@NotNull final Task $this$isBlocking) {
        final int $i$f$isBlocking = 0;
        return $this$isBlocking.taskContext.getTaskMode() == 1;
    }
    
    static {
        WORK_STEALING_TIME_RESOLUTION_NS = SystemPropsKt.systemProp$default("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        BLOCKING_DEFAULT_PARALLELISM = SystemPropsKt.systemProp$default("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduler.blocking.parallelism", 16, 0, 0, 12, null);
        CORE_POOL_SIZE = SystemPropsKt.systemProp$default("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduler.core.pool.size", RangesKt___RangesKt.coerceAtLeast(SystemPropsKt.getAVAILABLE_PROCESSORS(), 2), 1, 0, 8, null);
        MAX_POOL_SIZE = SystemPropsKt.systemProp$default("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduler.max.pool.size", RangesKt___RangesKt.coerceIn(SystemPropsKt.getAVAILABLE_PROCESSORS() * 128, TasksKt.CORE_POOL_SIZE, 2097150), 0, 2097150, 4, null);
        IDLE_WORKER_KEEP_ALIVE_NS = TimeUnit.SECONDS.toNanos(SystemPropsKt.systemProp$default("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null));
        TasksKt.schedulerTimeSource = NanoTimeSource.INSTANCE;
    }
}
