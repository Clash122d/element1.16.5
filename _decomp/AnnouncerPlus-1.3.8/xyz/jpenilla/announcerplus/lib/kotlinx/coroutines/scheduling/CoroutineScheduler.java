// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling;

import xyz.jpenilla.announcerplus.lib.kotlin.random.Random;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.locks.LockSupport;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.TimeSource;
import java.util.concurrent.RejectedExecutionException;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.TimeSourceKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.io.Closeable;
import java.util.concurrent.Executor;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0000\u0018\u0000 \\2\u00020`2\u00020a:\u0003\\]^B+\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0004H\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001f\u001a\u00020\n2\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b \u0010\u0011J\u0015\u0010\"\u001a\b\u0018\u00010!R\u00020\u0000H\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0013H\u0082\b¢\u0006\u0004\b$\u0010\u0015J\u0010\u0010%\u001a\u00020\u0001H\u0082\b¢\u0006\u0004\b%\u0010\u0017J-\u0010'\u001a\u00020\u00132\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010&\u001a\u00020\f¢\u0006\u0004\b'\u0010(J\u001b\u0010*\u001a\u00020\u00132\n\u0010)\u001a\u00060\u0018j\u0002`\u0019H\u0016¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0001H\u0082\b¢\u0006\u0004\b.\u0010\u0017J\u001b\u00100\u001a\u00020\u00012\n\u0010/\u001a\u00060!R\u00020\u0000H\u0002¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\b\u0018\u00010!R\u00020\u0000H\u0002¢\u0006\u0004\b2\u0010#J\u001b\u00105\u001a\u00020\f2\n\u0010/\u001a\u00060!R\u00020\u0000H\u0000¢\u0006\u0004\b3\u00104J+\u0010:\u001a\u00020\u00132\n\u0010/\u001a\u00060!R\u00020\u00002\u0006\u00106\u001a\u00020\u00012\u0006\u00107\u001a\u00020\u0001H\u0000¢\u0006\u0004\b8\u00109J\u0010\u0010;\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b;\u0010-J\u0015\u0010<\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u0004¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\fH\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020\u0013H\u0000¢\u0006\u0004\bD\u0010\u0015J\u000f\u0010F\u001a\u00020\u0006H\u0016¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020\fH\u0082\b¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\fH\u0002¢\u0006\u0004\bL\u0010IJ+\u0010M\u001a\u0004\u0018\u00010\n*\b\u0018\u00010!R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\bM\u0010NR\u0017\u0010\u0010\u001a\u00020\u00018\u00c2\u0002@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u0017R\u0016\u0010\u0002\u001a\u00020\u00018\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010PR\u0017\u0010 \u001a\u00020\u00018\u00c2\u0002@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u0017R\u0016\u0010S\u001a\u00020R8\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020R8\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010TR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010VR\u0013\u0010W\u001a\u00020\f8F@\u0006¢\u0006\u0006\u001a\u0004\bW\u0010IR\u0016\u0010\u0003\u001a\u00020\u00018\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010PR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010XR\"\u0010Z\u001a\u000e\u0012\n\u0012\b\u0018\u00010!R\u00020\u00000Y8\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006_" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;", "task", "", "addToGlobalQueue", "(Lkotlinx/coroutines/scheduling/Task;)Z", "state", "availableCpuPermits", "(J)I", "blockingTasks", "", "close", "()V", "createNewWorker", "()I", "Ljava/lang/Runnable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Runnable;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/TaskContext;", "taskContext", "createTask$kotlinx_coroutines_core", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;)Lkotlinx/coroutines/scheduling/Task;", "createTask", "createdWorkers", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "currentWorker", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "decrementBlockingTasks", "decrementCreatedWorkers", "tailDispatch", "dispatch", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;Z)V", "command", "execute", "(Ljava/lang/Runnable;)V", "incrementBlockingTasks", "()J", "incrementCreatedWorkers", "worker", "parkedWorkersStackNextIndex", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)I", "parkedWorkersStackPop", "parkedWorkersStackPush$kotlinx_coroutines_core", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)Z", "parkedWorkersStackPush", "oldIndex", "newIndex", "parkedWorkersStackTopUpdate$kotlinx_coroutines_core", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;II)V", "parkedWorkersStackTopUpdate", "releaseCpuPermit", "runSafely", "(Lkotlinx/coroutines/scheduling/Task;)V", "timeout", "shutdown", "(J)V", "skipUnpark", "signalBlockingWork", "(Z)V", "signalCpuWork$kotlinx_coroutines_core", "signalCpuWork", "toString", "()Ljava/lang/String;", "tryAcquireCpuPermit", "()Z", "tryCreateWorker", "(J)Z", "tryUnpark", "submitToLocalQueue", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;Lkotlinx/coroutines/scheduling/Task;Z)Lkotlinx/coroutines/scheduling/Task;", "getAvailableCpuPermits", "I", "getCreatedWorkers", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;", "globalBlockingQueue", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;", "globalCpuQueue", "J", "isTerminated", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "workers", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Companion", "Worker", "WorkerState", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;" })
public final class CoroutineScheduler implements Executor, Closeable
{
    @JvmField
    @NotNull
    public final GlobalQueue globalCpuQueue;
    @JvmField
    @NotNull
    public final GlobalQueue globalBlockingQueue;
    private volatile long parkedWorkersStack;
    private static final AtomicLongFieldUpdater parkedWorkersStack$FU;
    @JvmField
    @NotNull
    public final AtomicReferenceArray<Worker> workers;
    volatile long controlState;
    static final AtomicLongFieldUpdater controlState$FU;
    private volatile int _isTerminated;
    private static final AtomicIntegerFieldUpdater _isTerminated$FU;
    @JvmField
    public final int corePoolSize;
    @JvmField
    public final int maxPoolSize;
    @JvmField
    public final long idleWorkerKeepAliveNs;
    @JvmField
    @NotNull
    public final String schedulerName;
    @JvmField
    @NotNull
    public static final Symbol NOT_IN_STACK;
    private static final int PARKED = -1;
    private static final int CLAIMED = 0;
    private static final int TERMINATED = 1;
    private static final int BLOCKING_SHIFT = 21;
    private static final long CREATED_MASK = 2097151L;
    private static final long BLOCKING_MASK = 4398044413952L;
    private static final int CPU_PERMITS_SHIFT = 42;
    private static final long CPU_PERMITS_MASK = 9223367638808264704L;
    public static final int MIN_SUPPORTED_POOL_SIZE = 1;
    public static final int MAX_SUPPORTED_POOL_SIZE = 2097150;
    private static final long PARKED_INDEX_MASK = 2097151L;
    private static final long PARKED_VERSION_MASK = -2097152L;
    private static final long PARKED_VERSION_INC = 2097152L;
    public static final Companion Companion;
    
    private final boolean addToGlobalQueue(final Task task) {
        final Task $this$isBlocking$iv = task;
        final int $i$f$isBlocking = 0;
        return ($this$isBlocking$iv.taskContext.getTaskMode() == 1) ? this.globalBlockingQueue.addLast(task) : this.globalCpuQueue.addLast(task);
    }
    
    public final void parkedWorkersStackTopUpdate$kotlinx_coroutines_core(@NotNull final Worker worker, final int oldIndex, final int newIndex) {
        final CoroutineScheduler $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final long top = $this$loop$iv.parkedWorkersStack;
            final int n = 0;
            final int index = (int)(top & 0x1FFFFFL);
            final long updVersion = top + 2097152L & 0xFFFFFFFFFFE00000L;
            final int updIndex = (index == oldIndex) ? ((newIndex == 0) ? this.parkedWorkersStackNextIndex(worker) : newIndex) : index;
            if (updIndex < 0) {
                continue;
            }
            if (CoroutineScheduler.parkedWorkersStack$FU.compareAndSet(this, top, updVersion | (long)updIndex)) {
                break;
            }
        }
    }
    
    public final boolean parkedWorkersStackPush$kotlinx_coroutines_core(@NotNull final Worker worker) {
        if (worker.getNextParkedWorker() != CoroutineScheduler.NOT_IN_STACK) {
            return false;
        }
        final CoroutineScheduler $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final long top = $this$loop$iv.parkedWorkersStack;
            final int n = 0;
            final int index = (int)(top & 0x1FFFFFL);
            final long updVersion = top + 2097152L & 0xFFFFFFFFFFE00000L;
            final int updIndex = worker.getIndexInArray();
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n2 = 0;
                if (updIndex == 0) {
                    throw new AssertionError();
                }
            }
            worker.setNextParkedWorker(this.workers.get(index));
            if (CoroutineScheduler.parkedWorkersStack$FU.compareAndSet(this, top, updVersion | (long)updIndex)) {
                return true;
            }
        }
    }
    
    private final Worker parkedWorkersStackPop() {
        final CoroutineScheduler $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final long top = $this$loop$iv.parkedWorkersStack;
            final int n = 0;
            final int index = (int)(top & 0x1FFFFFL);
            final Worker worker2 = this.workers.get(index);
            if (worker2 == null) {
                return null;
            }
            final Worker worker = worker2;
            final long updVersion = top + 2097152L & 0xFFFFFFFFFFE00000L;
            final int updIndex = this.parkedWorkersStackNextIndex(worker);
            if (updIndex < 0) {
                continue;
            }
            if (CoroutineScheduler.parkedWorkersStack$FU.compareAndSet(this, top, updVersion | (long)updIndex)) {
                worker.setNextParkedWorker(CoroutineScheduler.NOT_IN_STACK);
                return worker;
            }
        }
    }
    
    private final int parkedWorkersStackNextIndex(final Worker worker) {
        Worker nextWorker;
        for (Object next = worker.getNextParkedWorker(); next != CoroutineScheduler.NOT_IN_STACK; next = nextWorker.getNextParkedWorker()) {
            if (next == null) {
                return 0;
            }
            nextWorker = (Worker)next;
            final int updIndex = nextWorker.getIndexInArray();
            if (updIndex != 0) {
                return updIndex;
            }
        }
        return -1;
    }
    
    private final int getCreatedWorkers() {
        final int $i$f$getCreatedWorkers = 0;
        return (int)(this.controlState & 0x1FFFFFL);
    }
    
    private final int getAvailableCpuPermits() {
        final int $i$f$getAvailableCpuPermits = 0;
        final long state$iv = this.controlState;
        final int $i$f$availableCpuPermits = 0;
        return (int)((state$iv & 0x7FFFFC0000000000L) >> 42);
    }
    
    private final int createdWorkers(final long state) {
        final int $i$f$createdWorkers = 0;
        return (int)(state & 0x1FFFFFL);
    }
    
    private final int blockingTasks(final long state) {
        final int $i$f$blockingTasks = 0;
        return (int)((state & 0x3FFFFE00000L) >> 21);
    }
    
    public final int availableCpuPermits(final long state) {
        final int $i$f$availableCpuPermits = 0;
        return (int)((state & 0x7FFFFC0000000000L) >> 42);
    }
    
    private final int incrementCreatedWorkers() {
        final int $i$f$incrementCreatedWorkers = 0;
        final long state$iv = CoroutineScheduler.controlState$FU.incrementAndGet(this);
        final int $i$f$createdWorkers = 0;
        return (int)(state$iv & 0x1FFFFFL);
    }
    
    private final int decrementCreatedWorkers() {
        final int $i$f$decrementCreatedWorkers = 0;
        final long state$iv = CoroutineScheduler.controlState$FU.getAndDecrement(this);
        final int $i$f$createdWorkers = 0;
        return (int)(state$iv & 0x1FFFFFL);
    }
    
    private final long incrementBlockingTasks() {
        final int $i$f$incrementBlockingTasks = 0;
        return CoroutineScheduler.controlState$FU.addAndGet(this, 2097152L);
    }
    
    private final void decrementBlockingTasks() {
        final int $i$f$decrementBlockingTasks = 0;
        CoroutineScheduler.controlState$FU.addAndGet(this, -2097152L);
    }
    
    private final boolean tryAcquireCpuPermit() {
        final int $i$f$tryAcquireCpuPermit = 0;
        final CoroutineScheduler $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final long state = $this$loop$iv.controlState;
            final int n = 0;
            final CoroutineScheduler this_$iv = this;
            final int $i$f$availableCpuPermits = 0;
            final int available = (int)((state & 0x7FFFFC0000000000L) >> 42);
            if (available == 0) {
                return false;
            }
            final long update = state - 4398046511104L;
            if (CoroutineScheduler.controlState$FU.compareAndSet(this, state, update)) {
                return true;
            }
        }
    }
    
    private final long releaseCpuPermit() {
        final int $i$f$releaseCpuPermit = 0;
        return CoroutineScheduler.controlState$FU.addAndGet(this, 4398046511104L);
    }
    
    public final boolean isTerminated() {
        return this._isTerminated != 0;
    }
    
    @Override
    public void execute(@NotNull final Runnable command) {
        dispatch$default(this, command, null, false, 6, null);
    }
    
    @Override
    public void close() {
        this.shutdown(10000L);
    }
    
    public final void shutdown(final long timeout) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler._isTerminated$FU:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
        //     4: swap           
        //     5: iconst_0       
        //     6: iconst_1       
        //     7: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.compareAndSet:(Ljava/lang/Object;II)Z
        //    10: ifne            14
        //    13: return         
        //    14: aload_0         /* this */
        //    15: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.currentWorker:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //    18: astore_3        /* currentWorker */
        //    19: aload_0         /* this */
        //    20: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.workers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    23: astore          lock$iv
        //    25: iconst_0       
        //    26: istore          $i$f$synchronized
        //    28: iconst_0       
        //    29: istore          7
        //    31: iconst_0       
        //    32: istore          8
        //    34: aload           lock$iv
        //    36: monitorenter   
        //    37: nop            
        //    38: iconst_0       
        //    39: istore          $i$a$-synchronized-CoroutineScheduler$shutdown$created$1
        //    41: aload_0         /* this */
        //    42: astore          this_$iv
        //    44: iconst_0       
        //    45: istore          $i$f$getCreatedWorkers
        //    47: aload           this_$iv
        //    49: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.controlState:J
        //    52: ldc2_w          2097151
        //    55: land           
        //    56: l2i            
        //    57: nop            
        //    58: istore          8
        //    60: aload           lock$iv
        //    62: monitorexit    
        //    63: iload           8
        //    65: goto            76
        //    68: astore          8
        //    70: aload           lock$iv
        //    72: monitorexit    
        //    73: aload           8
        //    75: athrow         
        //    76: nop            
        //    77: istore          created
        //    79: iconst_1       
        //    80: istore          5
        //    82: iload           created
        //    84: istore          6
        //    86: iload           5
        //    88: iload           6
        //    90: if_icmpgt       214
        //    93: nop            
        //    94: aload_0         /* this */
        //    95: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.workers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    98: iload           i
        //   100: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   103: dup            
        //   104: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   107: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //   110: astore          worker
        //   112: aload           worker
        //   114: aload_3         /* currentWorker */
        //   115: if_acmpeq       201
        //   118: aload           worker
        //   120: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.isAlive:()Z
        //   123: ifeq            143
        //   126: aload           worker
        //   128: checkcast       Ljava/lang/Thread;
        //   131: invokestatic    java/util/concurrent/locks/LockSupport.unpark:(Ljava/lang/Thread;)V
        //   134: aload           worker
        //   136: lload_1         /* timeout */
        //   137: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.join:(J)V
        //   140: goto            118
        //   143: aload           worker
        //   145: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.state:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;
        //   148: astore          state
        //   150: iconst_0       
        //   151: istore          9
        //   153: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //   156: ifeq            189
        //   159: iconst_0       
        //   160: istore          $i$a$-assert-CoroutineScheduler$shutdown$1
        //   162: aload           state
        //   164: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState.TERMINATED:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;
        //   167: if_acmpne       174
        //   170: iconst_1       
        //   171: goto            175
        //   174: iconst_0       
        //   175: ifne            189
        //   178: new             Ljava/lang/AssertionError;
        //   181: dup            
        //   182: invokespecial   java/lang/AssertionError.<init>:()V
        //   185: checkcast       Ljava/lang/Throwable;
        //   188: athrow         
        //   189: aload           worker
        //   191: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.localQueue:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/WorkQueue;
        //   194: aload_0         /* this */
        //   195: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.globalBlockingQueue:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;
        //   198: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/WorkQueue.offloadAllWorkTo:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;)V
        //   201: iload           i
        //   203: iload           6
        //   205: if_icmpeq       214
        //   208: iinc            i, 1
        //   211: goto            93
        //   214: aload_0         /* this */
        //   215: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.globalBlockingQueue:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;
        //   218: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue.close:()V
        //   221: aload_0         /* this */
        //   222: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.globalCpuQueue:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;
        //   225: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue.close:()V
        //   228: nop            
        //   229: aload_3         /* currentWorker */
        //   230: dup            
        //   231: ifnull          245
        //   234: iconst_1       
        //   235: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.findTask:(Z)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;
        //   238: dup            
        //   239: ifnull          245
        //   242: goto            256
        //   245: pop            
        //   246: aload_0         /* this */
        //   247: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.globalCpuQueue:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;
        //   250: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue.removeFirstOrNull:()Ljava/lang/Object;
        //   253: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;
        //   256: dup            
        //   257: ifnull          263
        //   260: goto            274
        //   263: pop            
        //   264: aload_0         /* this */
        //   265: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.globalBlockingQueue:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;
        //   268: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue.removeFirstOrNull:()Ljava/lang/Object;
        //   271: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;
        //   274: dup            
        //   275: ifnull          281
        //   278: goto            285
        //   281: pop            
        //   282: goto            296
        //   285: astore          task
        //   287: aload_0         /* this */
        //   288: aload           task
        //   290: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.runSafely:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;)V
        //   293: goto            228
        //   296: aload_3         /* currentWorker */
        //   297: dup            
        //   298: ifnull          311
        //   301: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState.TERMINATED:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;
        //   304: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.tryReleaseCpu$kotlinx_coroutines_core:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;)Z
        //   307: pop            
        //   308: goto            312
        //   311: pop            
        //   312: iconst_0       
        //   313: istore          5
        //   315: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //   318: ifeq            381
        //   321: iconst_0       
        //   322: istore          $i$a$-assert-CoroutineScheduler$shutdown$2
        //   324: aload_0         /* this */
        //   325: astore          this_$iv
        //   327: iconst_0       
        //   328: istore          $i$f$getAvailableCpuPermits
        //   330: aload           this_$iv
        //   332: astore          9
        //   334: aload           this_$iv
        //   336: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.controlState:J
        //   339: lstore          state$iv$iv
        //   341: iconst_0       
        //   342: istore          $i$f$availableCpuPermits
        //   344: lload           state$iv$iv
        //   346: ldc2_w          9223367638808264704
        //   349: land           
        //   350: bipush          42
        //   352: lshr           
        //   353: l2i            
        //   354: nop            
        //   355: aload_0         /* this */
        //   356: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.corePoolSize:I
        //   359: if_icmpne       366
        //   362: iconst_1       
        //   363: goto            367
        //   366: iconst_0       
        //   367: ifne            381
        //   370: new             Ljava/lang/AssertionError;
        //   373: dup            
        //   374: invokespecial   java/lang/AssertionError.<init>:()V
        //   377: checkcast       Ljava/lang/Throwable;
        //   380: athrow         
        //   381: aload_0         /* this */
        //   382: lconst_0       
        //   383: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.parkedWorkersStack:J
        //   386: aload_0         /* this */
        //   387: lconst_0       
        //   388: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.controlState:J
        //   391: return         
        //    StackMapTable: 00 18 0E FF 00 35 00 07 07 00 02 04 07 00 72 00 07 00 E4 01 01 00 01 07 00 E0 FF 00 07 00 0B 07 00 02 04 07 00 72 00 07 00 E4 01 01 01 01 07 00 02 01 00 01 01 FF 00 10 00 0B 07 00 02 04 07 00 72 01 01 01 00 00 01 00 01 00 00 FF 00 18 00 0B 07 00 02 04 07 00 72 01 01 01 07 00 72 00 01 00 01 00 00 18 FF 00 1E 00 0B 07 00 02 04 07 00 72 01 01 01 07 00 72 07 00 74 01 01 01 00 00 40 01 FF 00 0D 00 0B 07 00 02 04 07 00 72 01 01 01 07 00 72 07 00 74 01 00 01 00 00 FF 00 0B 00 0B 07 00 02 04 07 00 72 01 01 01 07 00 72 00 01 00 01 00 00 FF 00 0C 00 0B 07 00 02 04 07 00 72 01 01 01 00 00 01 00 01 00 00 FF 00 0D 00 0B 07 00 02 04 07 00 72 01 00 01 00 00 01 00 01 00 00 50 07 00 04 4A 07 00 A2 46 07 00 A2 4A 07 00 A2 46 07 00 A2 43 07 00 A2 0A 4E 07 00 72 00 FF 00 35 00 0B 07 00 02 04 07 00 72 01 01 01 07 00 02 01 07 00 02 04 01 00 00 40 01 FF 00 0D 00 06 07 00 02 04 07 00 72 01 01 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  37     60     68     76     Any
        //  68     70     68     76     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void dispatch(@NotNull final Runnable block, @NotNull final TaskContext taskContext, final boolean tailDispatch) {
        final TimeSource timeSource = TimeSourceKt.getTimeSource();
        if (timeSource != null) {
            timeSource.trackTask();
        }
        final Task task = this.createTask$kotlinx_coroutines_core(block, taskContext);
        final Worker currentWorker = this.currentWorker();
        final Task notAdded = this.submitToLocalQueue(currentWorker, task, tailDispatch);
        if (notAdded != null && !this.addToGlobalQueue(notAdded)) {
            throw new RejectedExecutionException(this.schedulerName + " was terminated");
        }
        final boolean skipUnpark = tailDispatch && currentWorker != null;
        final Task this_$iv = task;
        final int $i$f$getMode = 0;
        if (this_$iv.taskContext.getTaskMode() == 0) {
            if (skipUnpark) {
                return;
            }
            this.signalCpuWork$kotlinx_coroutines_core();
        }
        else {
            this.signalBlockingWork(skipUnpark);
        }
    }
    
    public static /* synthetic */ void dispatch$default(final CoroutineScheduler coroutineScheduler, final Runnable block, TaskContext taskContext, boolean tailDispatch, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            taskContext = NonBlockingContext.INSTANCE;
        }
        if ((n & 0x4) != 0x0) {
            tailDispatch = false;
        }
        coroutineScheduler.dispatch(block, taskContext, tailDispatch);
    }
    
    @NotNull
    public final Task createTask$kotlinx_coroutines_core(@NotNull final Runnable block, @NotNull final TaskContext taskContext) {
        final long nanoTime = TasksKt.schedulerTimeSource.nanoTime();
        if (block instanceof Task) {
            ((Task)block).submissionTime = nanoTime;
            ((Task)block).taskContext = taskContext;
            return (Task)block;
        }
        return new TaskImpl(block, nanoTime, taskContext);
    }
    
    private final void signalBlockingWork(final boolean skipUnpark) {
        final CoroutineScheduler this_$iv = this;
        final int $i$f$incrementBlockingTasks = 0;
        final long stateSnapshot = CoroutineScheduler.controlState$FU.addAndGet(this_$iv, 2097152L);
        if (skipUnpark) {
            return;
        }
        if (this.tryUnpark()) {
            return;
        }
        if (this.tryCreateWorker(stateSnapshot)) {
            return;
        }
        this.tryUnpark();
    }
    
    public final void signalCpuWork$kotlinx_coroutines_core() {
        if (this.tryUnpark()) {
            return;
        }
        if (tryCreateWorker$default(this, 0L, 1, null)) {
            return;
        }
        this.tryUnpark();
    }
    
    private final boolean tryCreateWorker(final long state) {
        final CoroutineScheduler this_$iv = this;
        final int $i$f$createdWorkers = 0;
        final int created = (int)(state & 0x1FFFFFL);
        final CoroutineScheduler this_$iv2 = this;
        final int $i$f$blockingTasks = 0;
        final int blocking = (int)((state & 0x3FFFFE00000L) >> 21);
        final int cpuWorkers = RangesKt___RangesKt.coerceAtLeast(created - blocking, 0);
        if (cpuWorkers < this.corePoolSize) {
            final int newCpuWorkers = this.createNewWorker();
            if (newCpuWorkers == 1 && this.corePoolSize > 1) {
                this.createNewWorker();
            }
            if (newCpuWorkers > 0) {
                return true;
            }
        }
        return false;
    }
    
    static /* synthetic */ boolean tryCreateWorker$default(final CoroutineScheduler coroutineScheduler, long controlState, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            controlState = coroutineScheduler.controlState;
        }
        return coroutineScheduler.tryCreateWorker(controlState);
    }
    
    private final boolean tryUnpark() {
        while (true) {
            final Worker parkedWorkersStackPop = this.parkedWorkersStackPop();
            if (parkedWorkersStackPop == null) {
                return false;
            }
            final Worker worker = parkedWorkersStackPop;
            if (Worker.workerCtl$FU.compareAndSet(worker, -1, 0)) {
                LockSupport.unpark(worker);
                return true;
            }
        }
    }
    
    private final int createNewWorker() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.workers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //     4: astore_1        /* lock$iv */
        //     5: iconst_0       
        //     6: istore_2        /* $i$f$synchronized */
        //     7: iconst_0       
        //     8: istore_3       
        //     9: iconst_0       
        //    10: istore          4
        //    12: aload_1         /* lock$iv */
        //    13: monitorenter   
        //    14: nop            
        //    15: iconst_0       
        //    16: istore          $i$a$-synchronized-CoroutineScheduler$createNewWorker$1
        //    18: aload_0         /* this */
        //    19: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.isTerminated:()Z
        //    22: ifeq            33
        //    25: iconst_m1      
        //    26: istore          24
        //    28: aload_1        
        //    29: monitorexit    
        //    30: iload           24
        //    32: ireturn        
        //    33: aload_0         /* this */
        //    34: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.controlState:J
        //    37: lstore          state
        //    39: aload_0         /* this */
        //    40: astore          this_$iv
        //    42: iconst_0       
        //    43: istore          $i$f$createdWorkers
        //    45: lload           state
        //    47: ldc2_w          2097151
        //    50: land           
        //    51: l2i            
        //    52: istore          created
        //    54: aload_0         /* this */
        //    55: astore          this_$iv
        //    57: iconst_0       
        //    58: istore          $i$f$blockingTasks
        //    60: lload           state
        //    62: ldc2_w          4398044413952
        //    65: land           
        //    66: bipush          21
        //    68: lshr           
        //    69: l2i            
        //    70: istore          blocking
        //    72: iload           created
        //    74: iload           blocking
        //    76: isub           
        //    77: iconst_0       
        //    78: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    81: istore          cpuWorkers
        //    83: iload           cpuWorkers
        //    85: aload_0         /* this */
        //    86: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.corePoolSize:I
        //    89: if_icmplt       100
        //    92: iconst_0       
        //    93: istore          23
        //    95: aload_1        
        //    96: monitorexit    
        //    97: iload           23
        //    99: ireturn        
        //   100: iload           created
        //   102: aload_0         /* this */
        //   103: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.maxPoolSize:I
        //   106: if_icmplt       117
        //   109: iconst_0       
        //   110: istore          22
        //   112: aload_1        
        //   113: monitorexit    
        //   114: iload           22
        //   116: ireturn        
        //   117: aload_0         /* this */
        //   118: astore          this_$iv
        //   120: iconst_0       
        //   121: istore          $i$f$getCreatedWorkers
        //   123: aload           this_$iv
        //   125: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.controlState:J
        //   128: ldc2_w          2097151
        //   131: land           
        //   132: l2i            
        //   133: iconst_1       
        //   134: iadd           
        //   135: istore          newIndex
        //   137: iload           newIndex
        //   139: ifle            158
        //   142: aload_0         /* this */
        //   143: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.workers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   146: iload           newIndex
        //   148: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   151: ifnonnull       158
        //   154: iconst_1       
        //   155: goto            159
        //   158: iconst_0       
        //   159: istore          12
        //   161: iconst_0       
        //   162: istore          13
        //   164: iconst_0       
        //   165: istore          14
        //   167: iconst_0       
        //   168: istore          14
        //   170: iconst_0       
        //   171: istore          15
        //   173: iload           12
        //   175: ifne            202
        //   178: iconst_0       
        //   179: istore          16
        //   181: ldc_w           "Failed requirement."
        //   184: astore          15
        //   186: new             Ljava/lang/IllegalArgumentException;
        //   189: dup            
        //   190: aload           15
        //   192: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   195: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   198: checkcast       Ljava/lang/Throwable;
        //   201: athrow         
        //   202: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //   205: dup            
        //   206: aload_0         /* this */
        //   207: iload           newIndex
        //   209: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler;I)V
        //   212: astore          worker
        //   214: aload_0         /* this */
        //   215: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.workers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   218: iload           newIndex
        //   220: aload           worker
        //   222: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.set:(ILjava/lang/Object;)V
        //   225: iload           newIndex
        //   227: aload_0         /* this */
        //   228: astore          this_$iv
        //   230: iconst_0       
        //   231: istore          $i$f$incrementCreatedWorkers
        //   233: aload           this_$iv
        //   235: astore          15
        //   237: aload           this_$iv
        //   239: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.controlState$FU:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   242: swap           
        //   243: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.incrementAndGet:(Ljava/lang/Object;)J
        //   246: lstore          state$iv$iv
        //   248: iconst_0       
        //   249: istore          $i$f$createdWorkers
        //   251: lload           state$iv$iv
        //   253: ldc2_w          2097151
        //   256: land           
        //   257: l2i            
        //   258: nop            
        //   259: if_icmpne       266
        //   262: iconst_1       
        //   263: goto            267
        //   266: iconst_0       
        //   267: istore          13
        //   269: iconst_0       
        //   270: istore          14
        //   272: iconst_0       
        //   273: istore          15
        //   275: iconst_0       
        //   276: istore          15
        //   278: iconst_0       
        //   279: istore          16
        //   281: iload           13
        //   283: ifne            310
        //   286: iconst_0       
        //   287: istore          20
        //   289: ldc_w           "Failed requirement."
        //   292: astore          16
        //   294: new             Ljava/lang/IllegalArgumentException;
        //   297: dup            
        //   298: aload           16
        //   300: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   303: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   306: checkcast       Ljava/lang/Throwable;
        //   309: athrow         
        //   310: aload           worker
        //   312: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.start:()V
        //   315: iload           cpuWorkers
        //   317: iconst_1       
        //   318: iadd           
        //   319: istore          21
        //   321: aload_1        
        //   322: monitorexit    
        //   323: iload           21
        //   325: ireturn        
        //   326: astore          4
        //   328: aload_1         /* lock$iv */
        //   329: monitorexit    
        //   330: aload           4
        //   332: athrow         
        //    StackMapTable: 00 0A FF 00 21 00 06 07 00 02 07 00 E4 01 01 01 01 00 00 FF 00 42 00 0B 07 00 02 07 00 E4 01 01 01 01 04 01 01 01 01 00 00 10 FD 00 28 07 00 02 01 40 01 FF 00 2A 00 0F 07 00 02 07 00 E4 01 01 01 01 04 01 01 01 01 01 01 01 01 00 00 FF 00 3F 00 12 07 00 02 07 00 E4 01 01 01 01 04 01 01 01 01 07 00 72 07 00 02 01 07 00 02 00 04 01 00 00 40 01 FF 00 2A 00 12 07 00 02 07 00 E4 01 01 01 01 04 01 01 01 01 07 00 72 01 01 01 01 04 01 00 00 FF 00 0F 00 04 07 00 02 07 00 E4 01 01 00 01 07 00 E0
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  14     28     326    333    Any
        //  33     95     326    333    Any
        //  100    112    326    333    Any
        //  117    321    326    333    Any
        //  326    328    326    333    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Task submitToLocalQueue(final Worker $this$submitToLocalQueue, final Task task, final boolean tailDispatch) {
        if ($this$submitToLocalQueue == null) {
            return task;
        }
        if ($this$submitToLocalQueue.state == WorkerState.TERMINATED) {
            return task;
        }
        final Task this_$iv = task;
        final int $i$f$getMode = 0;
        if (this_$iv.taskContext.getTaskMode() == 0 && $this$submitToLocalQueue.state == WorkerState.BLOCKING) {
            return task;
        }
        $this$submitToLocalQueue.mayHaveLocalTasks = true;
        return $this$submitToLocalQueue.localQueue.add(task, tailDispatch);
    }
    
    private final Worker currentWorker() {
        Thread currentThread;
        if (!((currentThread = Thread.currentThread()) instanceof Worker)) {
            currentThread = null;
        }
        final Worker worker = (Worker)currentThread;
        Worker worker2;
        if (worker != null) {
            final Worker it = worker;
            final int n = 0;
            final Worker this_$iv = it;
            final int $i$f$getScheduler = 0;
            worker2 = (Intrinsics.areEqual(this_$iv.this$0, this) ? it : null);
        }
        else {
            worker2 = null;
        }
        return worker2;
    }
    
    @NotNull
    @Override
    public String toString() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_1        /* parkedWorkers */
        //     2: iconst_0       
        //     3: istore_2        /* blockingWorkers */
        //     4: iconst_0       
        //     5: istore_3        /* cpuWorkers */
        //     6: iconst_0       
        //     7: istore          dormant
        //     9: iconst_0       
        //    10: istore          terminated
        //    12: iconst_0       
        //    13: istore          7
        //    15: new             Ljava/util/ArrayList;
        //    18: dup            
        //    19: invokespecial   java/util/ArrayList.<init>:()V
        //    22: astore          queueSizes
        //    24: iconst_1       
        //    25: istore          7
        //    27: aload_0         /* this */
        //    28: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.workers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    31: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.length:()I
        //    34: istore          8
        //    36: iload           7
        //    38: iload           8
        //    40: if_icmpge       303
        //    43: aload_0         /* this */
        //    44: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.workers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    47: iload           index
        //    49: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //    52: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //    55: dup            
        //    56: ifnull          62
        //    59: goto            66
        //    62: pop            
        //    63: goto            297
        //    66: astore          worker
        //    68: aload           worker
        //    70: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.localQueue:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/WorkQueue;
        //    73: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/WorkQueue.getSize$kotlinx_coroutines_core:()I
        //    76: istore          queueSize
        //    78: aload           worker
        //    80: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.state:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;
        //    83: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WhenMappings.$EnumSwitchMapping$0:[I
        //    86: swap           
        //    87: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState.ordinal:()I
        //    90: iaload         
        //    91: tableswitch {
        //                2: 124
        //                3: 130
        //                4: 182
        //                5: 234
        //                6: 291
        //          default: 297
        //        }
        //   124: iinc            parkedWorkers, 1
        //   127: goto            297
        //   130: iinc            blockingWorkers, 1
        //   133: aload           queueSizes
        //   135: checkcast       Ljava/util/Collection;
        //   138: astore          11
        //   140: new             Ljava/lang/StringBuilder;
        //   143: dup            
        //   144: invokespecial   java/lang/StringBuilder.<init>:()V
        //   147: iload           queueSize
        //   149: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   152: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   155: ldc_w           "b"
        //   158: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   161: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   164: astore          12
        //   166: iconst_0       
        //   167: istore          13
        //   169: aload           11
        //   171: aload           12
        //   173: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   178: pop            
        //   179: goto            297
        //   182: iinc            cpuWorkers, 1
        //   185: aload           queueSizes
        //   187: checkcast       Ljava/util/Collection;
        //   190: astore          11
        //   192: new             Ljava/lang/StringBuilder;
        //   195: dup            
        //   196: invokespecial   java/lang/StringBuilder.<init>:()V
        //   199: iload           queueSize
        //   201: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   204: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   207: ldc_w           "c"
        //   210: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   213: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   216: astore          12
        //   218: iconst_0       
        //   219: istore          13
        //   221: aload           11
        //   223: aload           12
        //   225: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   230: pop            
        //   231: goto            297
        //   234: iinc            dormant, 1
        //   237: iload           queueSize
        //   239: ifle            297
        //   242: aload           queueSizes
        //   244: checkcast       Ljava/util/Collection;
        //   247: astore          11
        //   249: new             Ljava/lang/StringBuilder;
        //   252: dup            
        //   253: invokespecial   java/lang/StringBuilder.<init>:()V
        //   256: iload           queueSize
        //   258: invokestatic    java/lang/String.valueOf:(I)Ljava/lang/String;
        //   261: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   264: ldc_w           "d"
        //   267: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   270: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   273: astore          12
        //   275: iconst_0       
        //   276: istore          13
        //   278: aload           11
        //   280: aload           12
        //   282: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   287: pop            
        //   288: goto            297
        //   291: iinc            terminated, 1
        //   294: goto            297
        //   297: iinc            index, 1
        //   300: goto            36
        //   303: aload_0         /* this */
        //   304: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.controlState:J
        //   307: lstore          state
        //   309: new             Ljava/lang/StringBuilder;
        //   312: dup            
        //   313: invokespecial   java/lang/StringBuilder.<init>:()V
        //   316: aload_0         /* this */
        //   317: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.schedulerName:Ljava/lang/String;
        //   320: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   323: bipush          64
        //   325: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   328: aload_0         /* this */
        //   329: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugStringsKt.getHexAddress:(Ljava/lang/Object;)Ljava/lang/String;
        //   332: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   335: bipush          91
        //   337: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   340: ldc_w           "Pool Size {"
        //   343: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   346: ldc_w           "core = "
        //   349: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   352: aload_0         /* this */
        //   353: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.corePoolSize:I
        //   356: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   359: ldc_w           ", "
        //   362: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   365: ldc_w           "max = "
        //   368: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   371: aload_0         /* this */
        //   372: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.maxPoolSize:I
        //   375: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   378: ldc_w           "}, "
        //   381: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   384: ldc_w           "Worker States {"
        //   387: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   390: ldc_w           "CPU = "
        //   393: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   396: iload_3         /* cpuWorkers */
        //   397: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   400: ldc_w           ", "
        //   403: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   406: ldc_w           "blocking = "
        //   409: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   412: iload_2         /* blockingWorkers */
        //   413: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   416: ldc_w           ", "
        //   419: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   422: ldc_w           "parked = "
        //   425: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   428: iload_1         /* parkedWorkers */
        //   429: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   432: ldc_w           ", "
        //   435: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   438: ldc_w           "dormant = "
        //   441: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   444: iload           dormant
        //   446: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   449: ldc_w           ", "
        //   452: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   455: ldc_w           "terminated = "
        //   458: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   461: iload           terminated
        //   463: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   466: ldc_w           "}, "
        //   469: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   472: ldc_w           "running workers queues = "
        //   475: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   478: aload           queueSizes
        //   480: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   483: ldc_w           ", "
        //   486: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   489: ldc_w           "global CPU queue size = "
        //   492: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   495: aload_0         /* this */
        //   496: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.globalCpuQueue:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;
        //   499: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue.getSize:()I
        //   502: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   505: ldc_w           ", "
        //   508: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   511: ldc_w           "global blocking queue size = "
        //   514: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   517: aload_0         /* this */
        //   518: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.globalBlockingQueue:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue;
        //   521: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/GlobalQueue.getSize:()I
        //   524: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   527: ldc_w           ", "
        //   530: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   533: ldc_w           "Control State {"
        //   536: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   539: ldc_w           "created workers= "
        //   542: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   545: aload_0         /* this */
        //   546: astore          this_$iv
        //   548: iconst_0       
        //   549: istore          $i$f$createdWorkers
        //   551: lload           state
        //   553: ldc2_w          2097151
        //   556: land           
        //   557: l2i            
        //   558: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   561: ldc_w           ", "
        //   564: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   567: ldc_w           "blocking tasks = "
        //   570: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   573: aload_0         /* this */
        //   574: astore          this_$iv
        //   576: iconst_0       
        //   577: istore          $i$f$blockingTasks
        //   579: lload           state
        //   581: ldc2_w          4398044413952
        //   584: land           
        //   585: bipush          21
        //   587: lshr           
        //   588: l2i            
        //   589: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   592: ldc_w           ", "
        //   595: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   598: ldc_w           "CPUs acquired = "
        //   601: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   604: aload_0         /* this */
        //   605: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler.corePoolSize:I
        //   608: aload_0         /* this */
        //   609: astore          this_$iv
        //   611: iconst_0       
        //   612: istore          $i$f$availableCpuPermits
        //   614: lload           state
        //   616: ldc2_w          9223367638808264704
        //   619: land           
        //   620: bipush          42
        //   622: lshr           
        //   623: l2i            
        //   624: isub           
        //   625: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   628: ldc_w           "}]"
        //   631: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   634: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   637: areturn        
        //    StackMapTable: 00 0A FF 00 24 00 09 07 00 02 01 01 01 01 01 07 01 F7 01 01 00 00 59 07 00 72 43 07 00 72 FD 00 39 07 00 72 01 05 33 33 38 F9 00 05 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void runSafely(@NotNull final Task task) {
        try {
            task.run();
        }
        catch (final Throwable e) {
            final Thread thread = Thread.currentThread();
            thread.getUncaughtExceptionHandler().uncaughtException(thread, e);
        }
        finally {
            final TimeSource timeSource = TimeSourceKt.getTimeSource();
            if (timeSource != null) {
                timeSource.unTrackTask();
            }
        }
    }
    
    public CoroutineScheduler(final int corePoolSize, final int maxPoolSize, final long idleWorkerKeepAliveNs, @NotNull final String schedulerName) {
        this.corePoolSize = corePoolSize;
        this.maxPoolSize = maxPoolSize;
        this.idleWorkerKeepAliveNs = idleWorkerKeepAliveNs;
        this.schedulerName = schedulerName;
        if (this.corePoolSize < 1) {
            final int n = 0;
            throw new IllegalArgumentException(("Core pool size " + this.corePoolSize + " should be at least 1").toString());
        }
        if (this.maxPoolSize < this.corePoolSize) {
            final int n2 = 0;
            throw new IllegalArgumentException(("Max pool size " + this.maxPoolSize + " should be greater than or equals to core pool size " + this.corePoolSize).toString());
        }
        if (this.maxPoolSize > 2097150) {
            final int n3 = 0;
            throw new IllegalArgumentException(("Max pool size " + this.maxPoolSize + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (this.idleWorkerKeepAliveNs <= 0L) {
            final int n4 = 0;
            throw new IllegalArgumentException(("Idle worker keep alive time " + this.idleWorkerKeepAliveNs + " must be positive").toString());
        }
        this.globalCpuQueue = new GlobalQueue();
        this.globalBlockingQueue = new GlobalQueue();
        this.parkedWorkersStack = 0L;
        this.workers = new AtomicReferenceArray<Worker>(this.maxPoolSize + 1);
        this.controlState = (long)this.corePoolSize << 42;
        this._isTerminated = 0;
    }
    
    static {
        Companion = new Companion(null);
        NOT_IN_STACK = new Symbol("NOT_IN_STACK");
        parkedWorkersStack$FU = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");
        controlState$FU = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");
        _isTerminated$FU = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Companion;", "", "()V", "BLOCKING_MASK", "", "BLOCKING_SHIFT", "", "CLAIMED", "CPU_PERMITS_MASK", "CPU_PERMITS_SHIFT", "CREATED_MASK", "MAX_SUPPORTED_POOL_SIZE", "MIN_SUPPORTED_POOL_SIZE", "NOT_IN_STACK", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "PARKED", "PARKED_INDEX_MASK", "PARKED_VERSION_INC", "PARKED_VERSION_MASK", "TERMINATED", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class Companion
    {
        private Companion() {
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\b\u0080\u0004\u0018\u00002\u00020IB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\tJ\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010\u0017J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u001dJ\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u0004\u0018\u00010\u000b2\u0006\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010\u0012J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u001dR*\u0010,\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\tR\u0016\u00102\u001a\u0002018\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R$\u0010:\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010-R\u0014\u0010D\u001a\u00020A8\u00c6\u0002@\u0006¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00108¨\u0006H" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "", "index", "<init>", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;I)V", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;)V", "taskMode", "", "afterTask", "(I)V", "beforeTask", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;", "task", "executeTask", "(Lkotlinx/coroutines/scheduling/Task;)V", "", "scanLocalQueue", "findAnyTask", "(Z)Lkotlinx/coroutines/scheduling/Task;", "findTask", "mode", "idleReset", "inStack", "()Z", "upperBound", "nextInt$kotlinx_coroutines_core", "(I)I", "nextInt", "park", "()V", "pollGlobalQueues", "()Lkotlinx/coroutines/scheduling/Task;", "run", "runWorker", "tryAcquireCpuPermit", "tryPark", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "newState", "tryReleaseCpu$kotlinx_coroutines_core", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;)Z", "tryReleaseCpu", "blockingOnly", "trySteal", "tryTerminateWorker", "indexInArray", "I", "getIndexInArray", "()I", "setIndexInArray", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/WorkQueue;", "localQueue", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/WorkQueue;", "mayHaveLocalTasks", "Z", "", "minDelayUntilStealableTaskNs", "J", "", "nextParkedWorker", "Ljava/lang/Object;", "getNextParkedWorker", "()Ljava/lang/Object;", "setNextParkedWorker", "(Ljava/lang/Object;)V", "rngState", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler;", "getScheduler", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "scheduler", "state", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "terminationDeadline", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Ljava/lang/Thread;" })
    public final class Worker extends Thread
    {
        private volatile int indexInArray;
        @JvmField
        @NotNull
        public final WorkQueue localQueue;
        @JvmField
        @NotNull
        public WorkerState state;
        @NotNull
        volatile int workerCtl;
        static final AtomicIntegerFieldUpdater workerCtl$FU;
        private long terminationDeadline;
        @Nullable
        private volatile Object nextParkedWorker;
        private long minDelayUntilStealableTaskNs;
        private int rngState;
        @JvmField
        public boolean mayHaveLocalTasks;
        final /* synthetic */ CoroutineScheduler this$0;
        
        public final int getIndexInArray() {
            return this.indexInArray;
        }
        
        public final void setIndexInArray(final int index) {
            this.setName(CoroutineScheduler.this.schedulerName + "-worker-" + ((index == 0) ? "TERMINATED" : String.valueOf(index)));
            this.indexInArray = index;
        }
        
        @NotNull
        public final CoroutineScheduler getScheduler() {
            final int $i$f$getScheduler = 0;
            return CoroutineScheduler.this;
        }
        
        @Nullable
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }
        
        public final void setNextParkedWorker(@Nullable final Object <set-?>) {
            this.nextParkedWorker = <set-?>;
        }
        
        private final boolean tryAcquireCpuPermit() {
            boolean b;
            if (this.state == WorkerState.CPU_ACQUIRED) {
                b = true;
            }
            else {
                final CoroutineScheduler this_$iv = CoroutineScheduler.this;
                final int $i$f$tryAcquireCpuPermit = 0;
                final CoroutineScheduler $this$loop$iv$iv = this_$iv;
                final int $i$f$loop = 0;
                boolean b2;
                while (true) {
                    final long state$iv = $this$loop$iv$iv.controlState;
                    final int n = 0;
                    final CoroutineScheduler this_$iv$iv = this_$iv;
                    final int $i$f$availableCpuPermits = 0;
                    final int available$iv = (int)((state$iv & 0x7FFFFC0000000000L) >> 42);
                    if (available$iv == 0) {
                        b2 = false;
                        break;
                    }
                    final long update$iv = state$iv - 4398046511104L;
                    if (CoroutineScheduler.controlState$FU.compareAndSet(this_$iv, state$iv, update$iv)) {
                        b2 = true;
                        break;
                    }
                }
                if (b2) {
                    this.state = WorkerState.CPU_ACQUIRED;
                    b = true;
                }
                else {
                    b = false;
                }
            }
            return b;
        }
        
        public final boolean tryReleaseCpu$kotlinx_coroutines_core(@NotNull final WorkerState newState) {
            final WorkerState previousState = this.state;
            final boolean hadCpu = previousState == WorkerState.CPU_ACQUIRED;
            if (hadCpu) {
                final CoroutineScheduler this_$iv = CoroutineScheduler.this;
                final int $i$f$releaseCpuPermit = 0;
                CoroutineScheduler.controlState$FU.addAndGet(this_$iv, 4398046511104L);
            }
            if (previousState != newState) {
                this.state = newState;
            }
            return hadCpu;
        }
        
        @Override
        public void run() {
            this.runWorker();
        }
        
        private final void runWorker() {
            boolean rescanned = false;
            while (!CoroutineScheduler.this.isTerminated() && this.state != WorkerState.TERMINATED) {
                final Task task = this.findTask(this.mayHaveLocalTasks);
                if (task != null) {
                    rescanned = false;
                    this.minDelayUntilStealableTaskNs = 0L;
                    this.executeTask(task);
                }
                else {
                    this.mayHaveLocalTasks = false;
                    if (this.minDelayUntilStealableTaskNs != 0L) {
                        if (!rescanned) {
                            rescanned = true;
                        }
                        else {
                            rescanned = false;
                            this.tryReleaseCpu$kotlinx_coroutines_core(WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                            this.minDelayUntilStealableTaskNs = 0L;
                        }
                    }
                    else {
                        this.tryPark();
                    }
                }
            }
            this.tryReleaseCpu$kotlinx_coroutines_core(WorkerState.TERMINATED);
        }
        
        private final void tryPark() {
            if (!this.inStack()) {
                CoroutineScheduler.this.parkedWorkersStackPush$kotlinx_coroutines_core(this);
                return;
            }
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (this.localQueue.getSize$kotlinx_coroutines_core() != 0) {
                    throw new AssertionError();
                }
            }
            this.workerCtl = -1;
            while (this.inStack() && this.workerCtl == -1 && !CoroutineScheduler.this.isTerminated() && this.state != WorkerState.TERMINATED) {
                this.tryReleaseCpu$kotlinx_coroutines_core(WorkerState.PARKING);
                Thread.interrupted();
                this.park();
            }
        }
        
        private final boolean inStack() {
            return this.nextParkedWorker != CoroutineScheduler.NOT_IN_STACK;
        }
        
        private final void executeTask(final Task task) {
            final Task this_$iv = task;
            final int $i$f$getMode = 0;
            final int taskMode = this_$iv.taskContext.getTaskMode();
            this.idleReset(taskMode);
            this.beforeTask(taskMode);
            CoroutineScheduler.this.runSafely(task);
            this.afterTask(taskMode);
        }
        
        private final void beforeTask(final int taskMode) {
            if (taskMode == 0) {
                return;
            }
            if (this.tryReleaseCpu$kotlinx_coroutines_core(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.signalCpuWork$kotlinx_coroutines_core();
            }
        }
        
        private final void afterTask(final int taskMode) {
            if (taskMode == 0) {
                return;
            }
            final CoroutineScheduler this_$iv = CoroutineScheduler.this;
            final int $i$f$decrementBlockingTasks = 0;
            CoroutineScheduler.controlState$FU.addAndGet(this_$iv, -2097152L);
            final WorkerState currentState = this.state;
            if (currentState != WorkerState.TERMINATED) {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n = 0;
                    if (currentState != WorkerState.BLOCKING) {
                        throw new AssertionError();
                    }
                }
                this.state = WorkerState.DORMANT;
            }
        }
        
        public final int nextInt$kotlinx_coroutines_core(final int upperBound) {
            int r = this.rngState;
            r ^= r << 13;
            r ^= r >> 17;
            r ^= r << 5;
            this.rngState = r;
            final int mask = upperBound - 1;
            if ((mask & upperBound) == 0x0) {
                return r & mask;
            }
            return (r & Integer.MAX_VALUE) % upperBound;
        }
        
        private final void park() {
            if (this.terminationDeadline == 0L) {
                this.terminationDeadline = System.nanoTime() + CoroutineScheduler.this.idleWorkerKeepAliveNs;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.idleWorkerKeepAliveNs);
            if (System.nanoTime() - this.terminationDeadline >= 0L) {
                this.terminationDeadline = 0L;
                this.tryTerminateWorker();
            }
        }
        
        private final void tryTerminateWorker() {
            final Object lock$iv = CoroutineScheduler.this.workers;
            final int $i$f$synchronized = 0;
            synchronized (lock$iv) {
                final int n = 0;
                if (CoroutineScheduler.this.isTerminated()) {
                    return;
                }
                if (CoroutineScheduler.this.getCreatedWorkers() <= CoroutineScheduler.this.corePoolSize) {
                    return;
                }
                if (!Worker.workerCtl$FU.compareAndSet(this, -1, 1)) {
                    return;
                }
                final int oldIndex = this.indexInArray;
                this.setIndexInArray(0);
                CoroutineScheduler.this.parkedWorkersStackTopUpdate$kotlinx_coroutines_core(this, oldIndex, 0);
                final CoroutineScheduler this_$iv = CoroutineScheduler.this;
                final int $i$f$decrementCreatedWorkers = 0;
                final long state$iv$iv = CoroutineScheduler.controlState$FU.getAndDecrement(this_$iv);
                final int $i$f$createdWorkers = 0;
                final int lastIndex = (int)(state$iv$iv & 0x1FFFFFL);
                if (lastIndex != oldIndex) {
                    final Worker value = CoroutineScheduler.this.workers.get(lastIndex);
                    Intrinsics.checkNotNull(value);
                    final Worker lastWorker = value;
                    CoroutineScheduler.this.workers.set(oldIndex, lastWorker);
                    lastWorker.setIndexInArray(oldIndex);
                    CoroutineScheduler.this.parkedWorkersStackTopUpdate$kotlinx_coroutines_core(lastWorker, lastIndex, oldIndex);
                }
                CoroutineScheduler.this.workers.set(lastIndex, null);
                final Unit instance = Unit.INSTANCE;
            }
            this.state = WorkerState.TERMINATED;
        }
        
        private final void idleReset(final int mode) {
            this.terminationDeadline = 0L;
            if (this.state == WorkerState.PARKING) {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n = 0;
                    if (mode != 1) {
                        throw new AssertionError();
                    }
                }
                this.state = WorkerState.BLOCKING;
            }
        }
        
        @Nullable
        public final Task findTask(final boolean scanLocalQueue) {
            if (this.tryAcquireCpuPermit()) {
                return this.findAnyTask(scanLocalQueue);
            }
            Task poll;
            if (scanLocalQueue) {
                if ((poll = this.localQueue.poll()) == null) {
                    poll = CoroutineScheduler.this.globalBlockingQueue.removeFirstOrNull();
                }
            }
            else {
                poll = CoroutineScheduler.this.globalBlockingQueue.removeFirstOrNull();
            }
            final Task task = poll;
            Task trySteal;
            if ((trySteal = task) == null) {
                trySteal = this.trySteal(true);
            }
            return trySteal;
        }
        
        private final Task findAnyTask(final boolean scanLocalQueue) {
            if (scanLocalQueue) {
                final boolean globalFirst = this.nextInt$kotlinx_coroutines_core(2 * CoroutineScheduler.this.corePoolSize) == 0;
                if (globalFirst) {
                    final Task pollGlobalQueues = this.pollGlobalQueues();
                    if (pollGlobalQueues != null) {
                        final Task it = pollGlobalQueues;
                        final int n = 0;
                        return it;
                    }
                }
                final Task poll = this.localQueue.poll();
                if (poll != null) {
                    final Task it = poll;
                    final int n2 = 0;
                    return it;
                }
                if (!globalFirst) {
                    final Task pollGlobalQueues2 = this.pollGlobalQueues();
                    if (pollGlobalQueues2 != null) {
                        final Task it = pollGlobalQueues2;
                        final int n3 = 0;
                        return it;
                    }
                }
            }
            else {
                final Task pollGlobalQueues3 = this.pollGlobalQueues();
                if (pollGlobalQueues3 != null) {
                    final Task it2 = pollGlobalQueues3;
                    final int n4 = 0;
                    return it2;
                }
            }
            return this.trySteal(false);
        }
        
        private final Task pollGlobalQueues() {
            if (this.nextInt$kotlinx_coroutines_core(2) == 0) {
                final Task task = CoroutineScheduler.this.globalCpuQueue.removeFirstOrNull();
                if (task != null) {
                    final Task it = task;
                    final int n = 0;
                    return it;
                }
                return CoroutineScheduler.this.globalBlockingQueue.removeFirstOrNull();
            }
            else {
                final Task task2 = CoroutineScheduler.this.globalBlockingQueue.removeFirstOrNull();
                if (task2 != null) {
                    final Task it = task2;
                    final int n2 = 0;
                    return it;
                }
                return CoroutineScheduler.this.globalCpuQueue.removeFirstOrNull();
            }
        }
        
        private final Task trySteal(final boolean blockingOnly) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (this.localQueue.getSize$kotlinx_coroutines_core() != 0) {
                    throw new AssertionError();
                }
            }
            final int created = CoroutineScheduler.this.getCreatedWorkers();
            if (created < 2) {
                return null;
            }
            int currentIndex = this.nextInt$kotlinx_coroutines_core(created);
            long minDelay = Long.MAX_VALUE;
            for (int i = 0; i < created; ++i) {
                final int it = i;
                final int n2 = 0;
                ++currentIndex;
                if (currentIndex > created) {
                    currentIndex = 1;
                }
                final Worker worker = CoroutineScheduler.this.workers.get(currentIndex);
                if (worker != null && worker != this) {
                    if (DebugKt.getASSERTIONS_ENABLED()) {
                        final int n3 = 0;
                        if (this.localQueue.getSize$kotlinx_coroutines_core() != 0) {
                            throw new AssertionError();
                        }
                    }
                    final long stealResult = blockingOnly ? this.localQueue.tryStealBlockingFrom(worker.localQueue) : this.localQueue.tryStealFrom(worker.localQueue);
                    if (stealResult == -1L) {
                        return this.localQueue.poll();
                    }
                    if (stealResult > 0L) {
                        minDelay = Math.min(minDelay, stealResult);
                    }
                }
            }
            this.minDelayUntilStealableTaskNs = ((minDelay != Long.MAX_VALUE) ? minDelay : 0L);
            return null;
        }
        
        private Worker() {
            this.setDaemon(true);
            this.localQueue = new WorkQueue();
            this.state = WorkerState.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = CoroutineScheduler.NOT_IN_STACK;
            this.rngState = Random.Default.nextInt();
        }
        
        public Worker(final CoroutineScheduler this$0, final int index) {
            this();
            this.setIndexInArray(index);
        }
        
        static {
            workerCtl$FU = AtomicIntegerFieldUpdater.newUpdater(Worker.class, "workerCtl");
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public enum WorkerState
    {
        CPU_ACQUIRED, 
        BLOCKING, 
        PARKING, 
        DORMANT, 
        TERMINATED;
    }
}
