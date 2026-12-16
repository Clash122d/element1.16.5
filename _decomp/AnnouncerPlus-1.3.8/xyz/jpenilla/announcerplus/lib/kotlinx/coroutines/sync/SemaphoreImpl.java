// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.sync;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0002\u0018\u00002\u00020\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0096@\u00f8\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0006H\u0082@\u00f8\u0001\u0000¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\u00060\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000eR\u0016\u0010\u0017\u001a\u00020\u00018V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u00188\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0002\u001a\u00020\u00018\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl;", "", "permits", "acquiredPermits", "<init>", "(II)V", "", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acquireSlowPath", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "cont", "", "addAcquireToQueue", "(Lkotlinx/coroutines/CancellableContinuation;)Z", "release", "()V", "tryAcquire", "()Z", "tryResumeNextFromQueue", "tryResumeAcquire", "getAvailablePermits", "()I", "availablePermits", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "onCancellationRelease", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;", "I", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Semaphore;" })
final class SemaphoreImpl implements Semaphore
{
    private volatile Object head;
    private static final AtomicReferenceFieldUpdater head$FU;
    private volatile long deqIdx;
    private static final AtomicLongFieldUpdater deqIdx$FU;
    private volatile Object tail;
    private static final AtomicReferenceFieldUpdater tail$FU;
    private volatile long enqIdx;
    private static final AtomicLongFieldUpdater enqIdx$FU;
    volatile int _availablePermits;
    static final AtomicIntegerFieldUpdater _availablePermits$FU;
    private final Function1<Throwable, Unit> onCancellationRelease;
    private final int permits;
    
    @Override
    public int getAvailablePermits() {
        return Math.max(this._availablePermits, 0);
    }
    
    @Override
    public boolean tryAcquire() {
        final SemaphoreImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int p = $this$loop$iv._availablePermits;
            final int n = 0;
            if (p <= 0) {
                return false;
            }
            if (SemaphoreImpl._availablePermits$FU.compareAndSet(this, p, p - 1)) {
                return true;
            }
        }
    }
    
    @Nullable
    @Override
    public Object acquire(@NotNull final Continuation<? super Unit> $completion) {
        final int p = SemaphoreImpl._availablePermits$FU.getAndDecrement(this);
        if (p > 0) {
            return Unit.INSTANCE;
        }
        final Object acquireSlowPath = this.acquireSlowPath($completion);
        if (acquireSlowPath == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return acquireSlowPath;
        }
        return Unit.INSTANCE;
    }
    
    @Nullable
    final /* synthetic */ Object acquireSlowPath(@NotNull final Continuation<? super Unit> $completion) {
        final int $i$f$suspendCancellableCoroutineReusable = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(uCont$iv));
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        while (true) {
            while (!this.addAcquireToQueue(cont)) {
                final int p = SemaphoreImpl._availablePermits$FU.getAndDecrement(this);
                if (p > 0) {
                    cont.resume(Unit.INSTANCE, access$getOnCancellationRelease$p(this));
                    final Object result = cancellable$iv.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended($completion);
                    }
                    return result;
                }
            }
            continue;
        }
    }
    
    @Override
    public void release() {
        while (true) {
            final SemaphoreImpl $this$getAndUpdate$iv = this;
            final int $i$f$getAndUpdate = 0;
            while (true) {
                final int cur;
                final int cur$iv = cur = $this$getAndUpdate$iv._availablePermits;
                final int n = 0;
                if (cur >= this.permits) {
                    final int n2 = 0;
                    throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
                }
                final int upd$iv = cur + 1;
                if (!SemaphoreImpl._availablePermits$FU.compareAndSet($this$getAndUpdate$iv, cur$iv, upd$iv)) {
                    continue;
                }
                final int p = cur$iv;
                if (p >= 0) {
                    return;
                }
                if (this.tryResumeNextFromQueue()) {
                    return;
                }
                break;
            }
        }
    }
    
    private final boolean addAcquireToQueue(final CancellableContinuation<? super Unit> cont) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl.tail:Ljava/lang/Object;
        //     4: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;
        //     7: astore_2        /* curTail */
        //     8: aload_0         /* this */
        //     9: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl.enqIdx$FU:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //    12: swap           
        //    13: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.getAndIncrement:(Ljava/lang/Object;)J
        //    16: lstore_3        /* enqIdx */
        //    17: aload_0         /* this */
        //    18: astore          6
        //    20: lload_3         /* enqIdx */
        //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getSEGMENT_SIZE$p:()I
        //    24: i2l            
        //    25: ldiv           
        //    26: lstore          id$iv
        //    28: iconst_0       
        //    29: istore          $i$f$findSegmentAndMoveForward
        //    31: nop            
        //    32: aload_2         /* curTail */
        //    33: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //    36: astore          $this$findSegmentInternal$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$findSegmentInternal
        //    41: aload           $this$findSegmentInternal$iv$iv
        //    43: astore          cur$iv$iv
        //    45: aload           cur$iv$iv
        //    47: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getId:()J
        //    50: lload           id$iv
        //    52: lcmp           
        //    53: iflt            64
        //    56: aload           cur$iv$iv
        //    58: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getRemoved:()Z
        //    61: ifeq            203
        //    64: aload           cur$iv$iv
        //    66: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;
        //    69: astore          this_$iv$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$nextOrIfClosed
        //    74: aload           this_$iv$iv$iv
        //    76: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode.access$getNextOrClosed$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;)Ljava/lang/Object;
        //    79: astore          15
        //    81: iconst_0       
        //    82: istore          16
        //    84: iconst_0       
        //    85: istore          17
        //    87: aload           15
        //    89: astore          it$iv$iv$iv
        //    91: iconst_0       
        //    92: istore          $i$a$-let-ConcurrentLinkedListNode$nextOrIfClosed$1$iv$iv$iv
        //    94: aload           it$iv$iv$iv
        //    96: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListKt.access$getCLOSED$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //    99: if_acmpne       114
        //   102: iconst_0       
        //   103: istore          $i$a$-nextOrIfClosed-ConcurrentLinkedListKt$findSegmentInternal$next$1$iv$iv
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListKt.access$getCLOSED$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   108: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   111: goto            208
        //   114: aload           it$iv$iv$iv
        //   116: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;
        //   119: nop            
        //   120: nop            
        //   121: nop            
        //   122: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //   125: astore          next$iv$iv
        //   127: aload           next$iv$iv
        //   129: ifnull          139
        //   132: aload           next$iv$iv
        //   134: astore          cur$iv$iv
        //   136: goto            45
        //   139: aload           cur$iv$iv
        //   141: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getId:()J
        //   144: lconst_1       
        //   145: ladd           
        //   146: aload           cur$iv$iv
        //   148: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;
        //   151: astore          22
        //   153: lstore          p1
        //   155: iconst_0       
        //   156: istore          $i$a$-unknown-SemaphoreImpl$addAcquireToQueue$segment$1
        //   158: lload           p1
        //   160: aload           p2
        //   162: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$createSegment:(JLxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;
        //   165: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //   168: astore          newTail$iv$iv
        //   170: aload           cur$iv$iv
        //   172: aload           newTail$iv$iv
        //   174: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;
        //   177: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.trySetNext:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;)Z
        //   180: ifeq            200
        //   183: aload           cur$iv$iv
        //   185: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getRemoved:()Z
        //   188: ifeq            196
        //   191: aload           cur$iv$iv
        //   193: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.remove:()V
        //   196: aload           newTail$iv$iv
        //   198: astore          cur$iv$iv
        //   200: goto            45
        //   203: aload           cur$iv$iv
        //   205: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   208: astore          s$iv
        //   210: aload           s$iv
        //   212: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed.isClosed-impl:(Ljava/lang/Object;)Z
        //   215: ifne            336
        //   218: aload           $this$findSegmentAndMoveForward$iv
        //   220: astore          10
        //   222: aload           s$iv
        //   224: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed.getSegment-impl:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //   227: astore          to$iv$iv
        //   229: iconst_0       
        //   230: istore          $i$f$moveForward
        //   232: aload           $this$moveForward$iv$iv
        //   234: astore          $this$loop$iv$iv$iv
        //   236: iconst_0       
        //   237: istore          $i$f$loop
        //   239: nop            
        //   240: aload           $this$loop$iv$iv$iv
        //   242: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl.tail:Ljava/lang/Object;
        //   245: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //   248: astore          cur$iv$iv
        //   250: iconst_0       
        //   251: istore          $i$a$-loop-ConcurrentLinkedListKt$moveForward$1$iv$iv
        //   253: aload           cur$iv$iv
        //   255: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getId:()J
        //   258: aload           to$iv$iv
        //   260: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getId:()J
        //   263: lcmp           
        //   264: iflt            271
        //   267: iconst_1       
        //   268: goto            333
        //   271: aload           to$iv$iv
        //   273: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.tryIncPointers$kotlinx_coroutines_core:()Z
        //   276: ifne            283
        //   279: iconst_0       
        //   280: goto            333
        //   283: aload           $this$moveForward$iv$iv
        //   285: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl.tail$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   288: swap           
        //   289: aload           cur$iv$iv
        //   291: aload           to$iv$iv
        //   293: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   296: ifeq            316
        //   299: aload           cur$iv$iv
        //   301: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.decPointers$kotlinx_coroutines_core:()Z
        //   304: ifeq            312
        //   307: aload           cur$iv$iv
        //   309: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.remove:()V
        //   312: iconst_1       
        //   313: goto            333
        //   316: aload           to$iv$iv
        //   318: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.decPointers$kotlinx_coroutines_core:()Z
        //   321: ifeq            329
        //   324: aload           to$iv$iv
        //   326: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.remove:()V
        //   329: nop            
        //   330: goto            239
        //   333: ifeq            341
        //   336: aload           s$iv
        //   338: goto            344
        //   341: goto            31
        //   344: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed.getSegment-impl:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //   347: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;
        //   350: astore          segment
        //   352: lload_3         /* enqIdx */
        //   353: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getSEGMENT_SIZE$p:()I
        //   356: i2l            
        //   357: lrem           
        //   358: l2i            
        //   359: istore          i
        //   361: aload           segment
        //   363: astore          7
        //   365: aconst_null    
        //   366: astore          expected$iv
        //   368: iconst_0       
        //   369: istore          $i$f$cas
        //   371: aload           this_$iv
        //   373: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   376: iload           i
        //   378: aload           expected$iv
        //   380: aload_1         /* cont */
        //   381: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.compareAndSet:(ILjava/lang/Object;Ljava/lang/Object;)Z
        //   384: ifeq            419
        //   387: aload_1         /* cont */
        //   388: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/CancelSemaphoreAcquisitionHandler;
        //   391: dup            
        //   392: aload           segment
        //   394: iload           i
        //   396: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/CancelSemaphoreAcquisitionHandler.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;I)V
        //   399: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancelHandlerBase;
        //   402: astore          $this$asHandler$iv
        //   404: iconst_0       
        //   405: istore          $i$f$getAsHandler
        //   407: aload           $this$asHandler$iv
        //   409: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   412: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation.invokeOnCancellation:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   417: iconst_1       
        //   418: ireturn        
        //   419: aload           segment
        //   421: astore          7
        //   423: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getPERMIT$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   426: astore          8
        //   428: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getTAKEN$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   431: astore          value$iv
        //   433: iconst_0       
        //   434: istore          $i$f$cas
        //   436: aload           this_$iv
        //   438: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   441: iload           i
        //   443: aload           expected$iv
        //   445: aload           value$iv
        //   447: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.compareAndSet:(ILjava/lang/Object;Ljava/lang/Object;)Z
        //   450: ifeq            468
        //   453: aload_1         /* cont */
        //   454: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   457: aload_0         /* this */
        //   458: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl.onCancellationRelease:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   461: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation.resume:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   466: iconst_1       
        //   467: ireturn        
        //   468: iconst_0       
        //   469: istore          7
        //   471: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //   474: ifeq            526
        //   477: iconst_0       
        //   478: istore          $i$a$-assert-SemaphoreImpl$addAcquireToQueue$1
        //   480: aload           segment
        //   482: astore          9
        //   484: iload           i
        //   486: istore          index$iv
        //   488: iconst_0       
        //   489: istore          $i$f$get
        //   491: aload           this_$iv
        //   493: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   496: iload           index$iv
        //   498: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   501: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getBROKEN$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   504: if_acmpne       511
        //   507: iconst_1       
        //   508: goto            512
        //   511: iconst_0       
        //   512: ifne            526
        //   515: new             Ljava/lang/AssertionError;
        //   518: dup            
        //   519: invokespecial   java/lang/AssertionError.<init>:()V
        //   522: checkcast       Ljava/lang/Throwable;
        //   525: athrow         
        //   526: iconst_0       
        //   527: ireturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation<-Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;>;)Z
        //    StackMapTable: 00 18 FF 00 1F 00 08 07 00 02 07 00 79 07 00 C2 04 00 07 00 02 04 01 00 00 FE 00 0D 07 00 D1 01 07 00 D1 12 FF 00 31 00 12 07 00 02 07 00 79 07 00 C2 04 00 07 00 02 04 01 07 00 D1 01 07 00 D1 07 00 DA 01 07 00 04 01 01 07 00 04 01 00 00 FD 00 18 00 07 00 D1 FF 00 38 00 17 07 00 02 07 00 79 07 00 C2 04 00 07 00 02 04 01 07 00 D1 01 07 00 D1 07 00 D1 01 07 00 04 01 01 07 00 04 01 00 07 00 D1 07 00 C2 04 01 00 00 03 FF 00 02 00 0B 07 00 02 07 00 79 07 00 C2 04 00 07 00 02 04 01 07 00 D1 01 07 00 D1 00 00 44 07 00 04 FF 00 1E 00 19 07 00 02 07 00 79 07 00 C2 04 00 07 00 02 04 01 07 00 02 07 00 D1 01 07 00 02 01 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 1F 00 19 07 00 02 07 00 79 07 00 C2 04 00 07 00 02 04 01 07 00 02 07 00 D1 01 07 00 02 01 07 00 D1 01 00 00 00 00 00 00 00 00 00 07 00 04 00 00 0B 1C 03 0C 43 01 FF 00 02 00 19 07 00 02 07 00 79 07 00 C2 04 00 07 00 02 04 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 04 00 19 07 00 02 07 00 79 07 00 C2 04 00 07 00 02 04 01 07 00 02 07 00 D1 01 07 00 02 01 07 00 D1 01 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 02 00 19 07 00 02 07 00 79 07 00 C2 04 00 07 00 02 04 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 01 07 00 04 FF 00 4A 00 1A 07 00 02 07 00 79 07 00 C2 04 07 00 C2 01 07 00 C2 05 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 30 00 1A 07 00 02 07 00 79 07 00 C2 04 07 00 C2 01 07 00 C2 07 01 2A 07 01 2A 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 2A 00 1A 07 00 02 07 00 79 07 00 C2 04 07 00 C2 01 01 01 07 00 C2 01 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 40 01 FF 00 0D 00 1A 07 00 02 07 00 79 07 00 C2 04 07 00 C2 01 01 00 07 00 04 01 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean tryResumeNextFromQueue() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl.head:Ljava/lang/Object;
        //     4: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;
        //     7: astore_1        /* curHead */
        //     8: aload_0         /* this */
        //     9: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl.deqIdx$FU:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //    12: swap           
        //    13: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.getAndIncrement:(Ljava/lang/Object;)J
        //    16: lstore_2        /* deqIdx */
        //    17: lload_2         /* deqIdx */
        //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getSEGMENT_SIZE$p:()I
        //    21: i2l            
        //    22: ldiv           
        //    23: lstore          id
        //    25: aload_0         /* this */
        //    26: astore          $this$findSegmentAndMoveForward$iv
        //    28: iconst_0       
        //    29: istore          $i$f$findSegmentAndMoveForward
        //    31: nop            
        //    32: aload_1         /* curHead */
        //    33: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //    36: astore          $this$findSegmentInternal$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$findSegmentInternal
        //    41: aload           $this$findSegmentInternal$iv$iv
        //    43: astore          cur$iv$iv
        //    45: aload           cur$iv$iv
        //    47: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getId:()J
        //    50: lload           id
        //    52: lcmp           
        //    53: iflt            64
        //    56: aload           cur$iv$iv
        //    58: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getRemoved:()Z
        //    61: ifeq            203
        //    64: aload           cur$iv$iv
        //    66: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;
        //    69: astore          this_$iv$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$nextOrIfClosed
        //    74: aload           this_$iv$iv$iv
        //    76: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode.access$getNextOrClosed$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;)Ljava/lang/Object;
        //    79: astore          14
        //    81: iconst_0       
        //    82: istore          15
        //    84: iconst_0       
        //    85: istore          16
        //    87: aload           14
        //    89: astore          it$iv$iv$iv
        //    91: iconst_0       
        //    92: istore          $i$a$-let-ConcurrentLinkedListNode$nextOrIfClosed$1$iv$iv$iv
        //    94: aload           it$iv$iv$iv
        //    96: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListKt.access$getCLOSED$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //    99: if_acmpne       114
        //   102: iconst_0       
        //   103: istore          $i$a$-nextOrIfClosed-ConcurrentLinkedListKt$findSegmentInternal$next$1$iv$iv
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListKt.access$getCLOSED$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   108: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   111: goto            208
        //   114: aload           it$iv$iv$iv
        //   116: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;
        //   119: nop            
        //   120: nop            
        //   121: nop            
        //   122: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //   125: astore          next$iv$iv
        //   127: aload           next$iv$iv
        //   129: ifnull          139
        //   132: aload           next$iv$iv
        //   134: astore          cur$iv$iv
        //   136: goto            45
        //   139: aload           cur$iv$iv
        //   141: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getId:()J
        //   144: lconst_1       
        //   145: ladd           
        //   146: aload           cur$iv$iv
        //   148: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;
        //   151: astore          21
        //   153: lstore          p1
        //   155: iconst_0       
        //   156: istore          $i$a$-unknown-SemaphoreImpl$tryResumeNextFromQueue$segment$1
        //   158: lload           p1
        //   160: aload           p2
        //   162: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$createSegment:(JLxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;
        //   165: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //   168: astore          newTail$iv$iv
        //   170: aload           cur$iv$iv
        //   172: aload           newTail$iv$iv
        //   174: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;
        //   177: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.trySetNext:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ConcurrentLinkedListNode;)Z
        //   180: ifeq            200
        //   183: aload           cur$iv$iv
        //   185: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getRemoved:()Z
        //   188: ifeq            196
        //   191: aload           cur$iv$iv
        //   193: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.remove:()V
        //   196: aload           newTail$iv$iv
        //   198: astore          cur$iv$iv
        //   200: goto            45
        //   203: aload           cur$iv$iv
        //   205: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   208: astore          s$iv
        //   210: aload           s$iv
        //   212: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed.isClosed-impl:(Ljava/lang/Object;)Z
        //   215: ifne            336
        //   218: aload           $this$findSegmentAndMoveForward$iv
        //   220: astore          9
        //   222: aload           s$iv
        //   224: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed.getSegment-impl:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //   227: astore          to$iv$iv
        //   229: iconst_0       
        //   230: istore          $i$f$moveForward
        //   232: aload           $this$moveForward$iv$iv
        //   234: astore          $this$loop$iv$iv$iv
        //   236: iconst_0       
        //   237: istore          $i$f$loop
        //   239: nop            
        //   240: aload           $this$loop$iv$iv$iv
        //   242: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl.head:Ljava/lang/Object;
        //   245: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //   248: astore          cur$iv$iv
        //   250: iconst_0       
        //   251: istore          $i$a$-loop-ConcurrentLinkedListKt$moveForward$1$iv$iv
        //   253: aload           cur$iv$iv
        //   255: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getId:()J
        //   258: aload           to$iv$iv
        //   260: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.getId:()J
        //   263: lcmp           
        //   264: iflt            271
        //   267: iconst_1       
        //   268: goto            333
        //   271: aload           to$iv$iv
        //   273: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.tryIncPointers$kotlinx_coroutines_core:()Z
        //   276: ifne            283
        //   279: iconst_0       
        //   280: goto            333
        //   283: aload           $this$moveForward$iv$iv
        //   285: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl.head$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   288: swap           
        //   289: aload           cur$iv$iv
        //   291: aload           to$iv$iv
        //   293: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   296: ifeq            316
        //   299: aload           cur$iv$iv
        //   301: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.decPointers$kotlinx_coroutines_core:()Z
        //   304: ifeq            312
        //   307: aload           cur$iv$iv
        //   309: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.remove:()V
        //   312: iconst_1       
        //   313: goto            333
        //   316: aload           to$iv$iv
        //   318: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.decPointers$kotlinx_coroutines_core:()Z
        //   321: ifeq            329
        //   324: aload           to$iv$iv
        //   326: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment.remove:()V
        //   329: nop            
        //   330: goto            239
        //   333: ifeq            341
        //   336: aload           s$iv
        //   338: goto            344
        //   341: goto            31
        //   344: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SegmentOrClosed.getSegment-impl:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Segment;
        //   347: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;
        //   350: astore          segment
        //   352: aload           segment
        //   354: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment.cleanPrev:()V
        //   357: aload           segment
        //   359: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment.getId:()J
        //   362: lload           id
        //   364: lcmp           
        //   365: ifle            370
        //   368: iconst_0       
        //   369: ireturn        
        //   370: lload_2         /* deqIdx */
        //   371: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getSEGMENT_SIZE$p:()I
        //   374: i2l            
        //   375: lrem           
        //   376: l2i            
        //   377: istore          i
        //   379: aload           segment
        //   381: astore          9
        //   383: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getPERMIT$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   386: astore          value$iv
        //   388: iconst_0       
        //   389: istore          $i$f$getAndSet
        //   391: aload           this_$iv
        //   393: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   396: iload           i
        //   398: aload           value$iv
        //   400: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.getAndSet:(ILjava/lang/Object;)Ljava/lang/Object;
        //   403: astore          cellState
        //   405: nop            
        //   406: aload           cellState
        //   408: ifnonnull       519
        //   411: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getMAX_SPIN_CYCLES$p:()I
        //   414: istore          9
        //   416: iconst_0       
        //   417: istore          10
        //   419: iconst_0       
        //   420: istore          11
        //   422: iconst_0       
        //   423: istore          11
        //   425: iload           9
        //   427: istore          12
        //   429: iload           11
        //   431: iload           12
        //   433: if_icmpge       479
        //   436: iload           11
        //   438: istore          it
        //   440: iconst_0       
        //   441: istore          $i$a$-repeat-SemaphoreImpl$tryResumeNextFromQueue$1
        //   443: aload           segment
        //   445: astore          15
        //   447: iload           i
        //   449: istore          index$iv
        //   451: iconst_0       
        //   452: istore          $i$f$get
        //   454: aload           this_$iv
        //   456: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   459: iload           index$iv
        //   461: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //   464: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getTAKEN$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   467: if_acmpne       472
        //   470: iconst_1       
        //   471: ireturn        
        //   472: nop            
        //   473: iinc            11, 1
        //   476: goto            429
        //   479: aload           segment
        //   481: astore          9
        //   483: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getPERMIT$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   486: astore          10
        //   488: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getBROKEN$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   491: astore          value$iv
        //   493: iconst_0       
        //   494: istore          $i$f$cas
        //   496: aload           this_$iv
        //   498: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   501: iload           i
        //   503: aload           expected$iv
        //   505: aload           value$iv
        //   507: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.compareAndSet:(ILjava/lang/Object;Ljava/lang/Object;)Z
        //   510: ifne            517
        //   513: iconst_1       
        //   514: goto            518
        //   517: iconst_0       
        //   518: ireturn        
        //   519: aload           cellState
        //   521: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreKt.access$getCANCELLED$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   524: if_acmpne       529
        //   527: iconst_0       
        //   528: ireturn        
        //   529: aload_0         /* this */
        //   530: aload           cellState
        //   532: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;
        //   535: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreImpl.tryResumeAcquire:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;)Z
        //   538: ireturn        
        //    StackMapTable: 00 1B FF 00 1F 00 07 07 00 02 07 00 C2 04 04 00 07 00 02 01 00 00 FE 00 0D 07 00 D1 01 07 00 D1 12 FF 00 31 00 11 07 00 02 07 00 C2 04 04 00 07 00 02 01 07 00 D1 01 07 00 D1 07 00 DA 01 07 00 04 01 01 07 00 04 01 00 00 FD 00 18 00 07 00 D1 FF 00 38 00 16 07 00 02 07 00 C2 04 04 00 07 00 02 01 07 00 D1 01 07 00 D1 07 00 D1 01 07 00 04 01 01 07 00 04 01 00 07 00 D1 07 00 C2 04 01 00 00 03 FF 00 02 00 0A 07 00 02 07 00 C2 04 04 00 07 00 02 01 07 00 D1 01 07 00 D1 00 00 44 07 00 04 FF 00 1E 00 18 07 00 02 07 00 C2 04 04 00 07 00 02 01 07 00 02 07 00 D1 01 07 00 02 01 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 1F 00 18 07 00 02 07 00 C2 04 04 00 07 00 02 01 07 00 02 07 00 D1 01 07 00 02 01 07 00 D1 01 00 00 00 00 00 00 00 00 00 07 00 04 00 00 0B 1C 03 0C 43 01 FF 00 02 00 18 07 00 02 07 00 C2 04 04 00 07 00 02 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 04 00 18 07 00 02 07 00 C2 04 04 00 07 00 02 01 07 00 02 07 00 D1 01 07 00 02 01 07 00 D1 01 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 02 00 18 07 00 02 07 00 C2 04 04 00 07 00 02 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 01 07 00 04 FF 00 19 00 18 07 00 02 07 00 C2 04 04 07 00 C2 07 00 02 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 3A 00 18 07 00 02 07 00 C2 04 04 07 00 C2 01 07 00 04 01 01 01 01 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 2A 00 18 07 00 02 07 00 C2 04 04 07 00 C2 01 07 00 04 01 01 01 01 01 01 07 00 C2 01 01 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 06 00 18 07 00 02 07 00 C2 04 04 07 00 C2 01 07 00 04 01 01 01 01 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 FF 00 25 00 18 07 00 02 07 00 C2 04 04 07 00 C2 01 07 00 04 07 00 C2 07 01 2A 07 01 2A 01 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 40 01 FF 00 00 00 18 07 00 02 07 00 C2 04 04 07 00 C2 01 07 00 04 07 00 C2 07 01 2A 01 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 04 00 00 09
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean tryResumeAcquire(final CancellableContinuation<? super Unit> $this$tryResumeAcquire) {
        final Object tryResume = $this$tryResumeAcquire.tryResume(Unit.INSTANCE, null, this.onCancellationRelease);
        if (tryResume != null) {
            final Object token = tryResume;
            $this$tryResumeAcquire.completeResume(token);
            return true;
        }
        return false;
    }
    
    public SemaphoreImpl(final int permits, final int acquiredPermits) {
        this.permits = permits;
        this.deqIdx = 0L;
        this.enqIdx = 0L;
        if (this.permits <= 0) {
            final int n = 0;
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + this.permits).toString());
        }
        final int permits2 = this.permits;
        boolean b = false;
        Label_0111: {
            if (0 <= acquiredPermits) {
                if (permits2 >= acquiredPermits) {
                    b = true;
                    break Label_0111;
                }
            }
            b = false;
        }
        if (!b) {
            final int n2 = 0;
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + this.permits).toString());
        }
        final SemaphoreSegment s = new SemaphoreSegment(0L, null, 2);
        this.head = s;
        this.tail = s;
        this._availablePermits = this.permits - acquiredPermits;
        this.onCancellationRelease = (Function1<Throwable, Unit>)new SemaphoreImpl$onCancellationRelease.SemaphoreImpl$onCancellationRelease$1(this);
    }
    
    public static final /* synthetic */ Function1 access$getOnCancellationRelease$p(final SemaphoreImpl $this) {
        return $this.onCancellationRelease;
    }
    
    static {
        head$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head");
        deqIdx$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");
        tail$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail");
        enqIdx$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");
        _availablePermits$FU = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");
    }
}
