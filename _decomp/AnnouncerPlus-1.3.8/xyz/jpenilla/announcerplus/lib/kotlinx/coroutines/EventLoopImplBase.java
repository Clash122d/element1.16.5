// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ThreadSafeHeap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ThreadSafeHeapNode;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000Z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b \u0018\u00002\u0002092\u00020::\u00044567B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0002J\u0017\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00032\n\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0002J\u000f\u0010\u0018\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\u0018\u0010\u0002J\u001d\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u00142\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0003H\u0014¢\u0006\u0004\b+\u0010\u0002R$\u0010-\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00118B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00118T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b1\u0010.R\u0016\u00103\u001a\u00020\u00148T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0016¨\u00068" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase;", "<init>", "()V", "", "closeQueue", "Ljava/lang/Runnable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Runnable;", "dequeue", "()Ljava/lang/Runnable;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "context", "block", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "task", "enqueue", "(Ljava/lang/Runnable;)V", "", "enqueueImpl", "(Ljava/lang/Runnable;)Z", "", "processNextEvent", "()J", "rescheduleAllDelayed", "resetAll", "now", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask;", "delayedTask", "schedule", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "", "scheduleImpl", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)I", "timeMillis", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "scheduleInvokeOnTimeout", "(JLjava/lang/Runnable;)Lkotlinx/coroutines/DisposableHandle;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "continuation", "scheduleResumeAfterDelay", "(JLkotlinx/coroutines/CancellableContinuation;)V", "shouldUnpark", "(Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;)Z", "shutdown", "value", "isCompleted", "()Z", "setCompleted", "(Z)V", "isEmpty", "getNextTime", "nextTime", "DelayedResumeTask", "DelayedRunnableTask", "DelayedTask", "DelayedTaskQueue", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplPlatform;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Delay;" })
public abstract class EventLoopImplBase extends EventLoopImplPlatform implements Delay
{
    private volatile Object _queue;
    private static final AtomicReferenceFieldUpdater _queue$FU;
    private volatile Object _delayed;
    private static final AtomicReferenceFieldUpdater _delayed$FU;
    private volatile int _isCompleted;
    
    private final boolean isCompleted() {
        return this._isCompleted != 0;
    }
    
    private final void setCompleted(final boolean value) {
        this._isCompleted = (value ? 1 : 0);
    }
    
    @Override
    protected boolean isEmpty() {
        if (!this.isUnconfinedQueueEmpty()) {
            return false;
        }
        final DelayedTaskQueue delayed = (DelayedTaskQueue)this._delayed;
        if (delayed != null && !delayed.isEmpty()) {
            return false;
        }
        final Object queue = this._queue;
        return queue == null || ((queue instanceof LockFreeTaskQueueCore) ? ((LockFreeTaskQueueCore)queue).isEmpty() : (queue == EventLoop_commonKt.access$getCLOSED_EMPTY$p()));
    }
    
    @Override
    protected long getNextTime() {
        if (super.getNextTime() == 0L) {
            return 0L;
        }
        final Object queue = this._queue;
        if (queue != null) {
            if (queue instanceof LockFreeTaskQueueCore) {
                if (!((LockFreeTaskQueueCore)queue).isEmpty()) {
                    return 0L;
                }
            }
            else {
                if (queue == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                    return Long.MAX_VALUE;
                }
                return 0L;
            }
        }
        final DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue)this._delayed;
        if (delayedTaskQueue != null) {
            final DelayedTask delayedTask = delayedTaskQueue.peek();
            if (delayedTask != null) {
                final DelayedTask nextDelayedTask = delayedTask;
                final long nanoTime = nextDelayedTask.nanoTime;
                final TimeSource timeSource = TimeSourceKt.getTimeSource();
                return RangesKt___RangesKt.coerceAtLeast(nanoTime - ((timeSource != null) ? timeSource.nanoTime() : System.nanoTime()), 0L);
            }
        }
        return Long.MAX_VALUE;
    }
    
    @Override
    protected void shutdown() {
        ThreadLocalEventLoop.INSTANCE.resetEventLoop$kotlinx_coroutines_core();
        this.setCompleted(true);
        this.closeQueue();
        while (this.processNextEvent() <= 0L) {}
        this.rescheduleAllDelayed();
    }
    
    @Override
    public void scheduleResumeAfterDelay(final long timeMillis, @NotNull final CancellableContinuation<? super Unit> continuation) {
        final long timeNanos = EventLoop_commonKt.delayToNanos(timeMillis);
        if (timeNanos < 4611686018427387903L) {
            final TimeSource timeSource = TimeSourceKt.getTimeSource();
            final long now = (timeSource != null) ? timeSource.nanoTime() : System.nanoTime();
            final DelayedResumeTask task = new DelayedResumeTask(now + timeNanos, continuation);
            final int n = 0;
            CancellableContinuationKt.disposeOnCancellation(continuation, task);
            this.schedule(now, (DelayedTask)task);
        }
    }
    
    @NotNull
    protected final DisposableHandle scheduleInvokeOnTimeout(final long timeMillis, @NotNull final Runnable block) {
        final long timeNanos = EventLoop_commonKt.delayToNanos(timeMillis);
        DisposableHandle disposableHandle;
        if (timeNanos < 4611686018427387903L) {
            final TimeSource timeSource = TimeSourceKt.getTimeSource();
            final long now = (timeSource != null) ? timeSource.nanoTime() : System.nanoTime();
            final DelayedRunnableTask task = new DelayedRunnableTask(now + timeNanos, block);
            final int n = 0;
            this.schedule(now, (DelayedTask)task);
            disposableHandle = task;
        }
        else {
            disposableHandle = NonDisposableHandle.INSTANCE;
        }
        return disposableHandle;
    }
    
    @Override
    public long processNextEvent() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase.processUnconfinedEvent:()Z
        //     4: ifeq            9
        //     7: lconst_0       
        //     8: lreturn        
        //     9: aload_0         /* this */
        //    10: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase._delayed:Ljava/lang/Object;
        //    13: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;
        //    16: astore_1        /* delayed */
        //    17: aload_1         /* delayed */
        //    18: ifnull          191
        //    21: aload_1         /* delayed */
        //    22: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.isEmpty:()Z
        //    25: ifne            191
        //    28: iconst_0       
        //    29: istore          4
        //    31: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeSourceKt.getTimeSource:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeSource;
        //    34: dup            
        //    35: ifnull          46
        //    38: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeSource.nanoTime:()J
        //    43: goto            50
        //    46: pop            
        //    47: invokestatic    java/lang/System.nanoTime:()J
        //    50: lstore_2        /* now */
        //    51: nop            
        //    52: aload_1         /* delayed */
        //    53: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap;
        //    56: astore          this_$iv
        //    58: iconst_0       
        //    59: istore          $i$f$removeFirstIf
        //    61: aload           this_$iv
        //    63: astore          lock$iv$iv
        //    65: iconst_0       
        //    66: istore          $i$f$synchronized
        //    68: iconst_0       
        //    69: istore          8
        //    71: iconst_0       
        //    72: istore          9
        //    74: aload           lock$iv$iv
        //    76: monitorenter   
        //    77: nop            
        //    78: iconst_0       
        //    79: istore          $i$a$-synchronized-ThreadSafeHeap$removeFirstIf$1$iv
        //    81: aload           this_$iv
        //    83: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    86: dup            
        //    87: ifnull          93
        //    90: goto            105
        //    93: pop            
        //    94: aconst_null    
        //    95: astore          11
        //    97: aload           6
        //    99: monitorexit    
        //   100: aload           11
        //   102: goto            173
        //   105: astore          first$iv
        //   107: aload           first$iv
        //   109: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask;
        //   112: astore          it
        //   114: iconst_0       
        //   115: istore          $i$a$-removeFirstIf-EventLoopImplBase$processNextEvent$1
        //   117: aload           it
        //   119: lload_2         /* now */
        //   120: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask.timeToExecute:(J)Z
        //   123: ifeq            138
        //   126: aload_0         /* this */
        //   127: aload           it
        //   129: checkcast       Ljava/lang/Runnable;
        //   132: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase.enqueueImpl:(Ljava/lang/Runnable;)Z
        //   135: goto            139
        //   138: iconst_0       
        //   139: ifeq            151
        //   142: aload           this_$iv
        //   144: iconst_0       
        //   145: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.removeAtImpl:(I)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;
        //   148: goto            153
        //   151: aconst_null    
        //   152: nop            
        //   153: astore          9
        //   155: aload           lock$iv$iv
        //   157: monitorexit    
        //   158: aload           9
        //   160: goto            171
        //   163: astore          9
        //   165: aload           lock$iv$iv
        //   167: monitorexit    
        //   168: aload           9
        //   170: athrow         
        //   171: nop            
        //   172: nop            
        //   173: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask;
        //   176: dup            
        //   177: ifnull          183
        //   180: goto            187
        //   183: pop            
        //   184: goto            191
        //   187: pop            
        //   188: goto            51
        //   191: aload_0         /* this */
        //   192: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase.dequeue:()Ljava/lang/Runnable;
        //   195: astore_2        /* task */
        //   196: aload_2         /* task */
        //   197: ifnull          208
        //   200: aload_2         /* task */
        //   201: invokeinterface java/lang/Runnable.run:()V
        //   206: lconst_0       
        //   207: lreturn        
        //   208: aload_0         /* this */
        //   209: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase.getNextTime:()J
        //   212: lreturn        
        //    StackMapTable: 00 11 09 FF 00 24 00 05 07 00 02 07 00 52 00 00 01 00 01 07 00 89 43 04 FF 00 00 00 03 07 00 02 07 00 52 04 00 00 FF 00 29 00 0A 07 00 02 07 00 52 04 07 00 D4 01 07 00 D4 01 01 01 01 00 01 07 00 D9 4B 07 00 D9 FF 00 20 00 0E 07 00 02 07 00 52 04 07 00 D4 01 07 00 D4 01 01 01 01 00 07 00 D9 07 00 4C 01 00 00 40 01 0B 41 07 00 D9 FF 00 09 00 08 07 00 02 07 00 52 04 07 00 D4 01 07 00 D4 01 01 00 01 07 00 E5 FF 00 07 00 0E 07 00 02 07 00 52 04 07 00 D4 01 07 00 D4 01 01 07 00 D9 01 00 07 00 D9 07 00 4C 01 00 01 07 00 D9 FF 00 01 00 0A 07 00 02 07 00 52 04 07 00 D4 01 07 00 D4 01 01 00 01 00 01 07 00 D9 49 07 00 4C 43 07 00 4C FF 00 03 00 02 07 00 02 07 00 52 00 00 FC 00 10 07 00 C5
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  77     97     163    171    Any
        //  105    155    163    171    Any
        //  163    165    163    171    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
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
    
    @Override
    public final void dispatch(@NotNull final CoroutineContext context, @NotNull final Runnable block) {
        this.enqueue(block);
    }
    
    public final void enqueue(@NotNull final Runnable task) {
        if (this.enqueueImpl(task)) {
            this.unpark();
        }
        else {
            DefaultExecutor.INSTANCE.enqueue(task);
        }
    }
    
    private final boolean enqueueImpl(final Runnable task) {
        final EventLoopImplBase $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object queue = $this$loop$iv._queue;
            final int n = 0;
            if (this.isCompleted()) {
                return false;
            }
            final Object o = queue;
            if (o == null) {
                if (EventLoopImplBase._queue$FU.compareAndSet(this, null, task)) {
                    return true;
                }
                continue;
            }
            else if (o instanceof LockFreeTaskQueueCore) {
                final Object o2 = queue;
                if (o2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
                }
                switch (((LockFreeTaskQueueCore<Runnable>)o2).addLast(task)) {
                    case 0: {
                        return true;
                    }
                    case 2: {
                        return false;
                    }
                    case 1: {
                        EventLoopImplBase._queue$FU.compareAndSet(this, queue, ((LockFreeTaskQueueCore)queue).next());
                        continue;
                    }
                }
            }
            else {
                if (queue == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                    return false;
                }
                final LockFreeTaskQueueCore<Runnable> lockFreeTaskQueueCore;
                final LockFreeTaskQueueCore newQueue = lockFreeTaskQueueCore = new LockFreeTaskQueueCore<Runnable>(8, true);
                final Object o3 = queue;
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
                lockFreeTaskQueueCore.addLast((Runnable)o3);
                newQueue.addLast(task);
                if (EventLoopImplBase._queue$FU.compareAndSet(this, queue, newQueue)) {
                    return true;
                }
                continue;
            }
        }
    }
    
    private final Runnable dequeue() {
        final EventLoopImplBase $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object queue = $this$loop$iv._queue;
            final int n = 0;
            final Object o = queue;
            if (o == null) {
                return null;
            }
            if (o instanceof LockFreeTaskQueueCore) {
                final Object o2 = queue;
                if (o2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
                }
                final Object result = ((LockFreeTaskQueueCore)o2).removeFirstOrNull();
                if (result != LockFreeTaskQueueCore.REMOVE_FROZEN) {
                    return (Runnable)result;
                }
                EventLoopImplBase._queue$FU.compareAndSet(this, queue, ((LockFreeTaskQueueCore)queue).next());
            }
            else {
                if (queue == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                    return null;
                }
                if (!EventLoopImplBase._queue$FU.compareAndSet(this, queue, null)) {
                    continue;
                }
                final Object o3 = queue;
                if (o3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
                return (Runnable)o3;
            }
        }
    }
    
    private final void closeQueue() {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (!this.isCompleted()) {
                throw new AssertionError();
            }
        }
        final EventLoopImplBase $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object queue = $this$loop$iv._queue;
            final int n2 = 0;
            final Object o = queue;
            if (o == null) {
                if (EventLoopImplBase._queue$FU.compareAndSet(this, null, EventLoop_commonKt.access$getCLOSED_EMPTY$p())) {
                    return;
                }
                continue;
            }
            else {
                if (o instanceof LockFreeTaskQueueCore) {
                    ((LockFreeTaskQueueCore)queue).close();
                    return;
                }
                if (queue == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                    return;
                }
                final LockFreeTaskQueueCore<Runnable> lockFreeTaskQueueCore;
                final LockFreeTaskQueueCore newQueue = lockFreeTaskQueueCore = new LockFreeTaskQueueCore<Runnable>(8, true);
                final Object o2 = queue;
                if (o2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
                lockFreeTaskQueueCore.addLast((Runnable)o2);
                if (EventLoopImplBase._queue$FU.compareAndSet(this, queue, newQueue)) {
                    return;
                }
                continue;
            }
        }
    }
    
    public final void schedule(final long now, @NotNull final DelayedTask delayedTask) {
        switch (this.scheduleImpl(now, delayedTask)) {
            case 0: {
                if (this.shouldUnpark(delayedTask)) {
                    this.unpark();
                    break;
                }
                break;
            }
            case 1: {
                this.reschedule(now, delayedTask);
                break;
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("unexpected result".toString());
            }
        }
    }
    
    private final boolean shouldUnpark(final DelayedTask task) {
        final DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue)this._delayed;
        return ((delayedTaskQueue != null) ? delayedTaskQueue.peek() : null) == task;
    }
    
    private final int scheduleImpl(final long now, final DelayedTask delayedTask) {
        if (this.isCompleted()) {
            return 1;
        }
        DelayedTaskQueue delayedTaskQueue;
        if ((delayedTaskQueue = (DelayedTaskQueue)this._delayed) == null) {
            final EventLoopImplBase $this$run = this;
            final int n = 0;
            EventLoopImplBase._delayed$FU.compareAndSet($this$run, null, new DelayedTaskQueue(now));
            final Object delayed = $this$run._delayed;
            Intrinsics.checkNotNull(delayed);
            delayedTaskQueue = (DelayedTaskQueue)delayed;
        }
        final DelayedTaskQueue delayedQueue = delayedTaskQueue;
        return delayedTask.scheduleTask(now, delayedQueue, this);
    }
    
    protected final void resetAll() {
        this._queue = null;
        this._delayed = null;
    }
    
    private final void rescheduleAllDelayed() {
        final TimeSource timeSource = TimeSourceKt.getTimeSource();
        final long now = (timeSource != null) ? timeSource.nanoTime() : System.nanoTime();
        while (true) {
            final DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue)this._delayed;
            if (delayedTaskQueue == null) {
                break;
            }
            final DelayedTask delayedTask2 = delayedTaskQueue.removeFirstOrNull();
            if (delayedTask2 == null) {
                break;
            }
            final DelayedTask delayedTask = delayedTask2;
            this.reschedule(now, delayedTask);
        }
    }
    
    public EventLoopImplBase() {
        this._queue = null;
        this._delayed = null;
        this._isCompleted = 0;
    }
    
    @Nullable
    @Override
    public Object delay(final long time, @NotNull final Continuation<? super Unit> $completion) {
        return Delay.DefaultImpls.delay(this, time, $completion);
    }
    
    @NotNull
    @Override
    public DisposableHandle invokeOnTimeout(final long timeMillis, @NotNull final Runnable block, @NotNull final CoroutineContext context) {
        return Delay.DefaultImpls.invokeOnTimeout(this, timeMillis, block, context);
    }
    
    static {
        _queue$FU = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_queue");
        _delayed$FU = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_delayed");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u0007J\b\u0010$\u001a\u00020%H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006&" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask;", "Ljava/lang/Runnable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Runnable;", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;", "nanoTime", "", "(J)V", "_heap", "", "value", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap;", "heap", "getHeap", "()Lkotlinx/coroutines/internal/ThreadSafeHeap;", "setHeap", "(Lkotlinx/coroutines/internal/ThreadSafeHeap;)V", "index", "", "getIndex", "()I", "setIndex", "(I)V", "compareTo", "other", "dispose", "", "scheduleTask", "now", "delayed", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "eventLoop", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase;", "timeToExecute", "", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public abstract static class DelayedTask implements Runnable, Comparable<DelayedTask>, DisposableHandle, ThreadSafeHeapNode
    {
        private Object _heap;
        private int index;
        @JvmField
        public long nanoTime;
        
        @Nullable
        @Override
        public ThreadSafeHeap<?> getHeap() {
            Object heap;
            if (!((heap = this._heap) instanceof ThreadSafeHeap)) {
                heap = null;
            }
            return (ThreadSafeHeap<?>)heap;
        }
        
        @Override
        public void setHeap(@Nullable final ThreadSafeHeap<?> value) {
            if (this._heap == EventLoop_commonKt.access$getDISPOSED_TASK$p()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = value;
        }
        
        @Override
        public int getIndex() {
            return this.index;
        }
        
        @Override
        public void setIndex(final int <set-?>) {
            this.index = <set-?>;
        }
        
        @Override
        public int compareTo(@NotNull final DelayedTask other) {
            final long dTime = this.nanoTime - other.nanoTime;
            return (dTime > 0L) ? 1 : ((dTime < 0L) ? -1 : 0);
        }
        
        public final boolean timeToExecute(final long now) {
            return now - this.nanoTime >= 0L;
        }
        
        public final synchronized int scheduleTask(final long now, @NotNull final DelayedTaskQueue delayed, @NotNull final EventLoopImplBase eventLoop) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask._heap:Ljava/lang/Object;
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop_commonKt.access$getDISPOSED_TASK$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
            //     7: if_acmpne       12
            //    10: iconst_2       
            //    11: ireturn        
            //    12: aload_3         /* delayed */
            //    13: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap;
            //    16: astore          5
            //    18: aload_0         /* this */
            //    19: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;
            //    22: astore          node$iv
            //    24: iconst_0       
            //    25: istore          $i$f$addLastIf
            //    27: aload           this_$iv
            //    29: astore          lock$iv$iv
            //    31: iconst_0       
            //    32: istore          $i$f$synchronized
            //    34: iconst_0       
            //    35: istore          10
            //    37: iconst_0       
            //    38: istore          11
            //    40: aload           lock$iv$iv
            //    42: monitorenter   
            //    43: nop            
            //    44: iconst_0       
            //    45: istore          $i$a$-synchronized-ThreadSafeHeap$addLastIf$1$iv
            //    47: aload           this_$iv
            //    49: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;
            //    52: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask;
            //    55: astore          firstTask
            //    57: iconst_0       
            //    58: istore          $i$a$-addLastIf-EventLoopImplBase$DelayedTask$scheduleTask$1
            //    60: aload           eventLoop
            //    62: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase.access$isCompleted$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase;)Z
            //    65: ifeq            77
            //    68: iconst_1       
            //    69: istore          19
            //    71: aload           8
            //    73: monitorexit    
            //    74: iload           19
            //    76: ireturn        
            //    77: aload           firstTask
            //    79: ifnonnull       90
            //    82: aload_3         /* delayed */
            //    83: lload_1         /* now */
            //    84: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow:J
            //    87: goto            132
            //    90: aload           firstTask
            //    92: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask.nanoTime:J
            //    95: lstore          firstTime
            //    97: lload           firstTime
            //    99: lload_1         /* now */
            //   100: lsub           
            //   101: lconst_0       
            //   102: lcmp           
            //   103: iflt            110
            //   106: lload_1         /* now */
            //   107: goto            112
            //   110: lload           firstTime
            //   112: lstore          minTime
            //   114: lload           minTime
            //   116: aload_3         /* delayed */
            //   117: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow:J
            //   120: lsub           
            //   121: lconst_0       
            //   122: lcmp           
            //   123: ifle            132
            //   126: aload_3         /* delayed */
            //   127: lload           minTime
            //   129: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow:J
            //   132: aload_0         /* this */
            //   133: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask.nanoTime:J
            //   136: aload_3         /* delayed */
            //   137: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow:J
            //   140: lsub           
            //   141: lconst_0       
            //   142: lcmp           
            //   143: ifge            154
            //   146: aload_0         /* this */
            //   147: aload_3         /* delayed */
            //   148: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow:J
            //   151: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask.nanoTime:J
            //   154: iconst_1       
            //   155: ifeq            169
            //   158: aload           this_$iv
            //   160: aload           node$iv
            //   162: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.addImpl:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;)V
            //   165: iconst_1       
            //   166: goto            170
            //   169: iconst_0       
            //   170: istore          11
            //   172: aload           lock$iv$iv
            //   174: monitorexit    
            //   175: goto            186
            //   178: astore          11
            //   180: aload           lock$iv$iv
            //   182: monitorexit    
            //   183: aload           11
            //   185: athrow         
            //   186: nop            
            //   187: nop            
            //   188: iconst_0       
            //   189: ireturn        
            //    StackMapTable: 00 0B 0C FF 00 40 00 0E 07 00 02 04 07 00 75 07 00 3C 07 00 48 07 00 0D 01 07 00 48 01 01 01 01 07 00 02 01 00 00 0C FC 00 13 04 41 04 FA 00 13 15 0E 40 01 FF 00 07 00 0A 07 00 02 04 07 00 75 07 00 3C 07 00 48 07 00 0D 01 07 00 48 01 01 00 01 07 00 5E FF 00 07 00 0E 07 00 02 04 07 00 75 07 00 3C 07 00 48 07 00 0D 01 07 00 48 01 01 01 01 07 00 02 01 00 00
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  43     71     178    186    Any
            //  77     172    178    186    Any
            //  178    180    178    186    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Override
        public final synchronized void dispose() {
            final Object heap = this._heap;
            if (heap == EventLoop_commonKt.access$getDISPOSED_TASK$p()) {
                return;
            }
            Object o;
            if (!((o = heap) instanceof DelayedTaskQueue)) {
                o = null;
            }
            final DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue)o;
            if (delayedTaskQueue != null) {
                delayedTaskQueue.remove(this);
            }
            this._heap = EventLoop_commonKt.access$getDISPOSED_TASK$p();
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
        
        public DelayedTask(final long nanoTime) {
            this.nanoTime = nanoTime;
            this.index = -1;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedResumeTask;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask;", "nanoTime", "", "cont", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/EventLoopImplBase;JLkotlinx/coroutines/CancellableContinuation;)V", "run", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private final class DelayedResumeTask extends DelayedTask
    {
        private final CancellableContinuation<Unit> cont;
        
        @Override
        public void run() {
            final CancellableContinuation $this$with = this.cont;
            final int n = 0;
            $this$with.resumeUndispatched(EventLoopImplBase.this, Unit.INSTANCE);
        }
        
        @NotNull
        @Override
        public String toString() {
            return super.toString() + this.cont.toString();
        }
        
        public DelayedResumeTask(@NotNull final long nanoTime, final CancellableContinuation<? super Unit> cont) {
            super(nanoTime);
            this.cont = (CancellableContinuation<Unit>)cont;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0012\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedRunnableTask;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask;", "nanoTime", "", "block", "Ljava/lang/Runnable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Runnable;", "(JLjava/lang/Runnable;)V", "run", "", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class DelayedRunnableTask extends DelayedTask
    {
        private final Runnable block;
        
        @Override
        public void run() {
            this.block.run();
        }
        
        @NotNull
        @Override
        public String toString() {
            return super.toString() + this.block.toString();
        }
        
        public DelayedRunnableTask(final long nanoTime, @NotNull final Runnable block) {
            super(nanoTime);
            this.block = block;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoopImplBase$DelayedTask;", "timeNow", "", "(J)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class DelayedTaskQueue extends ThreadSafeHeap<DelayedTask>
    {
        @JvmField
        public long timeNow;
        
        public DelayedTaskQueue(final long timeNow) {
            this.timeNow = timeNow;
        }
    }
}
