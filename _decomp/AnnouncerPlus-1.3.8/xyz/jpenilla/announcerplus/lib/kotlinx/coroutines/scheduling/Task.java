// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b \u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0012\u0010\t\u001a\u00020\n8\u00c6\u0002¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;", "Ljava/lang/Runnable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Runnable;", "()V", "submissionTime", "", "taskContext", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/TaskContext;", "(JLkotlinx/coroutines/scheduling/TaskContext;)V", "mode", "", "getMode", "()I", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class Task implements Runnable
{
    @JvmField
    public long submissionTime;
    @JvmField
    @NotNull
    public TaskContext taskContext;
    
    public final int getMode() {
        final int $i$f$getMode = 0;
        return this.taskContext.getTaskMode();
    }
    
    public Task(final long submissionTime, @NotNull final TaskContext taskContext) {
        this.submissionTime = submissionTime;
        this.taskContext = taskContext;
    }
    
    public Task() {
        this(0L, NonBlockingContext.INSTANCE);
    }
}
