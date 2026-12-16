// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\b\u0000\u0018\u00002\u00020*B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J!\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\r*\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030 8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020#8@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020#8@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%¨\u0006)" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/WorkQueue;", "<init>", "()V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;", "task", "", "fair", "add", "(Lkotlinx/coroutines/scheduling/Task;Z)Lkotlinx/coroutines/scheduling/Task;", "addLast", "(Lkotlinx/coroutines/scheduling/Task;)Lkotlinx/coroutines/scheduling/Task;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;", "globalQueue", "", "offloadAllWorkTo", "(Lkotlinx/coroutines/scheduling/GlobalQueue;)V", "poll", "()Lkotlinx/coroutines/scheduling/Task;", "pollBuffer", "queue", "pollTo", "(Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "victim", "", "tryStealBlockingFrom", "(Lkotlinx/coroutines/scheduling/WorkQueue;)J", "tryStealFrom", "blockingOnly", "tryStealLastScheduled", "(Lkotlinx/coroutines/scheduling/WorkQueue;Z)J", "decrementIfBlocking", "(Lkotlinx/coroutines/scheduling/Task;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "", "getBufferSize$kotlinx_coroutines_core", "()I", "bufferSize", "getSize$kotlinx_coroutines_core", "size", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "" })
public final class WorkQueue
{
    private final AtomicReferenceArray<Task> buffer;
    private volatile Object lastScheduledTask;
    private static final AtomicReferenceFieldUpdater lastScheduledTask$FU;
    private volatile int producerIndex;
    private static final AtomicIntegerFieldUpdater producerIndex$FU;
    private volatile int consumerIndex;
    private static final AtomicIntegerFieldUpdater consumerIndex$FU;
    private volatile int blockingTasksInBuffer;
    private static final AtomicIntegerFieldUpdater blockingTasksInBuffer$FU;
    
    public final int getBufferSize$kotlinx_coroutines_core() {
        return this.producerIndex - this.consumerIndex;
    }
    
    public final int getSize$kotlinx_coroutines_core() {
        return (this.lastScheduledTask != null) ? (this.getBufferSize$kotlinx_coroutines_core() + 1) : this.getBufferSize$kotlinx_coroutines_core();
    }
    
    @Nullable
    public final Task poll() {
        Task pollBuffer;
        if ((pollBuffer = WorkQueue.lastScheduledTask$FU.getAndSet(this, null)) == null) {
            pollBuffer = this.pollBuffer();
        }
        return pollBuffer;
    }
    
    @Nullable
    public final Task add(@NotNull final Task task, final boolean fair) {
        if (fair) {
            return this.addLast(task);
        }
        final Task task2 = WorkQueue.lastScheduledTask$FU.getAndSet(this, task);
        if (task2 != null) {
            final Task previous = task2;
            return this.addLast(previous);
        }
        return null;
    }
    
    public static /* synthetic */ Task add$default(final WorkQueue workQueue, final Task task, boolean fair, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            fair = false;
        }
        return workQueue.add(task, fair);
    }
    
    private final Task addLast(final Task task) {
        final Task $this$isBlocking$iv = task;
        final int $i$f$isBlocking = 0;
        if ($this$isBlocking$iv.taskContext.getTaskMode() == 1) {
            WorkQueue.blockingTasksInBuffer$FU.incrementAndGet(this);
        }
        if (this.getBufferSize$kotlinx_coroutines_core() == 127) {
            return task;
        }
        final int nextIndex = this.producerIndex & 0x7F;
        while (this.buffer.get(nextIndex) != null) {
            Thread.yield();
        }
        this.buffer.lazySet(nextIndex, task);
        WorkQueue.producerIndex$FU.incrementAndGet(this);
        return null;
    }
    
    public final long tryStealFrom(@NotNull final WorkQueue victim) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.getBufferSize$kotlinx_coroutines_core() != 0) {
                throw new AssertionError();
            }
        }
        final Task task = victim.pollBuffer();
        if (task != null) {
            final Task notAdded = add$default(this, task, false, 2, null);
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n2 = 0;
                if (notAdded != null) {
                    throw new AssertionError();
                }
            }
            return -1L;
        }
        return this.tryStealLastScheduled(victim, false);
    }
    
    public final long tryStealBlockingFrom(@NotNull final WorkQueue victim) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.getBufferSize$kotlinx_coroutines_core() != 0) {
                throw new AssertionError();
            }
        }
        int start = victim.consumerIndex;
        final int end = victim.producerIndex;
        final AtomicReferenceArray buffer = victim.buffer;
        while (start != end) {
            final int index = start & 0x7F;
            if (victim.blockingTasksInBuffer == 0) {
                break;
            }
            final Task value = buffer.get(index);
            if (value != null) {
                final Task $this$isBlocking$iv = value;
                final int $i$f$isBlocking = 0;
                if ($this$isBlocking$iv.taskContext.getTaskMode() == 1 && buffer.compareAndSet(index, value, null)) {
                    WorkQueue.blockingTasksInBuffer$FU.decrementAndGet(victim);
                    add$default(this, value, false, 2, null);
                    return -1L;
                }
            }
            ++start;
        }
        return this.tryStealLastScheduled(victim, true);
    }
    
    public final void offloadAllWorkTo(@NotNull final GlobalQueue globalQueue) {
        final Task task = WorkQueue.lastScheduledTask$FU.getAndSet(this, null);
        if (task != null) {
            final Task it = task;
            final int n = 0;
            globalQueue.addLast(it);
        }
        while (this.pollTo(globalQueue)) {}
    }
    
    private final long tryStealLastScheduled(final WorkQueue victim, final boolean blockingOnly) {
        while (true) {
            final Task task = (Task)victim.lastScheduledTask;
            if (task == null) {
                return -2L;
            }
            final Task lastScheduled = task;
            if (blockingOnly) {
                final Task $this$isBlocking$iv = lastScheduled;
                final int $i$f$isBlocking = 0;
                if ($this$isBlocking$iv.taskContext.getTaskMode() != 1) {
                    return -2L;
                }
            }
            final long time = TasksKt.schedulerTimeSource.nanoTime();
            final long staleness = time - lastScheduled.submissionTime;
            if (staleness < TasksKt.WORK_STEALING_TIME_RESOLUTION_NS) {
                return TasksKt.WORK_STEALING_TIME_RESOLUTION_NS - staleness;
            }
            if (WorkQueue.lastScheduledTask$FU.compareAndSet(victim, lastScheduled, null)) {
                add$default(this, lastScheduled, false, 2, null);
                return -1L;
            }
        }
    }
    
    private final boolean pollTo(final GlobalQueue queue) {
        final Task pollBuffer = this.pollBuffer();
        if (pollBuffer != null) {
            final Task task = pollBuffer;
            queue.addLast(task);
            return true;
        }
        return false;
    }
    
    private final Task pollBuffer() {
        while (true) {
            final int tailLocal = this.consumerIndex;
            if (tailLocal - this.producerIndex == 0) {
                return null;
            }
            final int index = tailLocal & 0x7F;
            if (!WorkQueue.consumerIndex$FU.compareAndSet(this, tailLocal, tailLocal + 1)) {
                continue;
            }
            final Task task = this.buffer.getAndSet(index, null);
            if (task != null) {
                final Task value = task;
                this.decrementIfBlocking(value);
                return value;
            }
        }
    }
    
    private final void decrementIfBlocking(final Task $this$decrementIfBlocking) {
        if ($this$decrementIfBlocking != null) {
            final Task $this$isBlocking$iv = $this$decrementIfBlocking;
            final int $i$f$isBlocking = 0;
            if ($this$isBlocking$iv.taskContext.getTaskMode() == 1) {
                final int value = WorkQueue.blockingTasksInBuffer$FU.decrementAndGet(this);
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n = 0;
                    if (value < 0) {
                        throw new AssertionError();
                    }
                }
            }
        }
    }
    
    public WorkQueue() {
        this.buffer = new AtomicReferenceArray<Task>(128);
        this.lastScheduledTask = null;
        this.producerIndex = 0;
        this.consumerIndex = 0;
        this.blockingTasksInBuffer = 0;
    }
    
    static {
        lastScheduledTask$FU = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask");
        producerIndex$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex");
        consumerIndex$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex");
        blockingTasksInBuffer$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "blockingTasksInBuffer");
    }
}
