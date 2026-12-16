// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.sync;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.CancellableKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListHead;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicOp;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DisposableHandle;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.UndispatchedKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicDesc;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectInstance;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.OpDescriptor;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectClause2;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00112\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110 :\u0006$%&'()B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096@\u00f8\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0082@\u00f8\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJT\u0010\u0014\u001a\u00020\t\"\u0004\b\u0000\u0010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\"\u0010\u0013\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0010H\u0016\u00f8\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\bJ\u0019\u0010\u001a\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00018V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00018@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001dR$\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110 8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl;", "", "locked", "<init>", "(Z)V", "", "owner", "holdsLock", "(Ljava/lang/Object;)Z", "", "lock", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockSuspend", "R", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "select", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Mutex;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "block", "registerSelectClause2", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "tryLock", "unlock", "(Ljava/lang/Object;)V", "isLocked", "()Z", "isLockedEmptyQueueState$kotlinx_coroutines_core", "isLockedEmptyQueueState", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause2;", "getOnLock", "()Lkotlinx/coroutines/selects/SelectClause2;", "onLock", "LockCont", "LockSelect", "LockWaiter", "LockedQueue", "TryLockDesc", "UnlockOp", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class MutexImpl implements Mutex, SelectClause2<Object, Mutex>
{
    volatile Object _state;
    static final AtomicReferenceFieldUpdater _state$FU;
    
    @Override
    public boolean isLocked() {
        final MutexImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Empty) {
                return ((Empty)state).locked != MutexKt.access$getUNLOCKED$p();
            }
            if (o instanceof LockedQueue) {
                return true;
            }
            if (!(o instanceof OpDescriptor)) {
                throw new IllegalStateException(("Illegal state " + state).toString());
            }
            ((OpDescriptor)state).perform(this);
        }
    }
    
    public final boolean isLockedEmptyQueueState$kotlinx_coroutines_core() {
        final Object state = this._state;
        return state instanceof LockedQueue && ((LockedQueue)state).isEmpty();
    }
    
    @Override
    public boolean tryLock(@Nullable final Object owner) {
        final MutexImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Empty) {
                if (((Empty)state).locked != MutexKt.access$getUNLOCKED$p()) {
                    return false;
                }
                final Empty update = (owner == null) ? MutexKt.access$getEMPTY_LOCKED$p() : new Empty(owner);
                if (MutexImpl._state$FU.compareAndSet(this, state, update)) {
                    return true;
                }
                continue;
            }
            else if (o instanceof LockedQueue) {
                if (((LockedQueue)state).owner == owner) {
                    final int n2 = 0;
                    throw new IllegalStateException(("Already locked by " + owner).toString());
                }
                return false;
            }
            else {
                if (!(o instanceof OpDescriptor)) {
                    throw new IllegalStateException(("Illegal state " + state).toString());
                }
                ((OpDescriptor)state).perform(this);
            }
        }
    }
    
    @Nullable
    @Override
    public Object lock(@Nullable final Object owner, @NotNull final Continuation<? super Unit> $completion) {
        if (this.tryLock(owner)) {
            return Unit.INSTANCE;
        }
        final Object lockSuspend = this.lockSuspend(owner, $completion);
        if (lockSuspend == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return lockSuspend;
        }
        return Unit.INSTANCE;
    }
    
    @Nullable
    final /* synthetic */ Object lockSuspend(@Nullable final Object owner, @NotNull final Continuation<? super Unit> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_3        /* $i$f$suspendCancellableCoroutineReusable */
        //     2: aload_2         /* $completion */
        //     3: astore          uCont$iv
        //     5: iconst_0       
        //     6: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-CancellableContinuationKt$suspendCancellableCoroutineReusable$2$iv
        //     8: aload           uCont$iv
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    13: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationKt.getOrCreateCancellableContinuation:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl;
        //    16: astore          cancellable$iv
        //    18: aload           cancellable$iv
        //    20: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;
        //    23: astore          cont
        //    25: iconst_0       
        //    26: istore          $i$a$-suspendCancellableCoroutineReusable-MutexImpl$lockSuspend$2
        //    28: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockCont;
        //    31: dup            
        //    32: aload_0         /* this */
        //    33: aload_1         /* owner */
        //    34: aload           cont
        //    36: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockCont.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;)V
        //    39: astore          waiter
        //    41: aload_0         /* this */
        //    42: astore          $this$loop$iv
        //    44: iconst_0       
        //    45: istore          $i$f$loop
        //    47: nop            
        //    48: aload           $this$loop$iv
        //    50: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl._state:Ljava/lang/Object;
        //    53: astore          state
        //    55: iconst_0       
        //    56: istore          $i$a$-loop-MutexImpl$lockSuspend$2$1
        //    58: aload           state
        //    60: astore          14
        //    62: aload           14
        //    64: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Empty;
        //    67: ifeq            180
        //    70: aload           state
        //    72: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Empty;
        //    75: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Empty.locked:Ljava/lang/Object;
        //    78: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexKt.access$getUNLOCKED$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //    81: if_acmpeq       113
        //    84: aload_0         /* this */
        //    85: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl._state$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //    88: swap           
        //    89: aload           state
        //    91: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockedQueue;
        //    94: dup            
        //    95: aload           state
        //    97: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Empty;
        //   100: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Empty.locked:Ljava/lang/Object;
        //   103: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockedQueue.<init>:(Ljava/lang/Object;)V
        //   106: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   109: pop            
        //   110: goto            445
        //   113: aload_1         /* owner */
        //   114: ifnonnull       123
        //   117: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexKt.access$getEMPTY_LOCKED$p:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Empty;
        //   120: goto            131
        //   123: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Empty;
        //   126: dup            
        //   127: aload_1         /* owner */
        //   128: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Empty.<init>:(Ljava/lang/Object;)V
        //   131: astore          update
        //   133: aload_0         /* this */
        //   134: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl._state$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   137: swap           
        //   138: aload           state
        //   140: aload           update
        //   142: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   145: ifeq            177
        //   148: aload           cont
        //   150: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   153: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$lockSuspend$$inlined$suspendCancellableCoroutineReusable$lambda$1;
        //   156: dup            
        //   157: aload           cont
        //   159: aload           waiter
        //   161: aload_0         /* this */
        //   162: aload_1         /* owner */
        //   163: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$lockSuspend$$inlined$suspendCancellableCoroutineReusable$lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockCont;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V
        //   166: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   169: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation.resume:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   174: goto            449
        //   177: goto            445
        //   180: aload           14
        //   182: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockedQueue;
        //   185: ifeq            383
        //   188: aload           state
        //   190: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockedQueue;
        //   193: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockedQueue.owner:Ljava/lang/Object;
        //   196: astore          curOwner
        //   198: aload           curOwner
        //   200: aload_1         /* owner */
        //   201: if_acmpeq       208
        //   204: iconst_1       
        //   205: goto            209
        //   208: iconst_0       
        //   209: istore          16
        //   211: iconst_0       
        //   212: istore          17
        //   214: iconst_0       
        //   215: istore          18
        //   217: iload           16
        //   219: ifne            262
        //   222: iconst_0       
        //   223: istore          $i$a$-check-MutexImpl$lockSuspend$2$1$2
        //   225: new             Ljava/lang/StringBuilder;
        //   228: dup            
        //   229: invokespecial   java/lang/StringBuilder.<init>:()V
        //   232: ldc             "Already locked by "
        //   234: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   237: aload_1         /* owner */
        //   238: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   241: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   244: astore          18
        //   246: new             Ljava/lang/IllegalStateException;
        //   249: dup            
        //   250: aload           18
        //   252: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   255: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   258: checkcast       Ljava/lang/Throwable;
        //   261: athrow         
        //   262: aload           state
        //   264: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockedQueue;
        //   267: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   270: astore          16
        //   272: aload           waiter
        //   274: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   277: astore          node$iv
        //   279: iconst_0       
        //   280: istore          $i$f$addLastIf
        //   282: aload           this_$iv
        //   284: astore          this_$iv$iv
        //   286: iconst_0       
        //   287: istore          $i$f$makeCondAddOp
        //   289: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$lockSuspend$$inlined$suspendCancellableCoroutineReusable$lambda$2;
        //   292: dup            
        //   293: aload           node$iv
        //   295: aload           node$iv
        //   297: aload           state
        //   299: aload           cont
        //   301: aload           waiter
        //   303: aload_0         /* this */
        //   304: aload_1         /* owner */
        //   305: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$lockSuspend$$inlined$suspendCancellableCoroutineReusable$lambda$2.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockCont;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V
        //   308: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;
        //   311: nop            
        //   312: astore          condAdd$iv
        //   314: nop            
        //   315: aload           this_$iv
        //   317: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode.getPrevNode:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   320: astore          prev$iv
        //   322: aload           prev$iv
        //   324: aload           node$iv
        //   326: aload           this_$iv
        //   328: aload           condAdd$iv
        //   330: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode.tryCondAddNext:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;)I
        //   333: tableswitch {
        //                2: 356
        //                3: 360
        //          default: 364
        //        }
        //   356: iconst_1       
        //   357: goto            367
        //   360: iconst_0       
        //   361: goto            367
        //   364: goto            314
        //   367: ifeq            445
        //   370: aload           cont
        //   372: aload           waiter
        //   374: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   377: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationKt.removeOnCancellation:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;)V
        //   380: goto            449
        //   383: aload           14
        //   385: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;
        //   388: ifeq            404
        //   391: aload           state
        //   393: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;
        //   396: aload_0         /* this */
        //   397: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor.perform:(Ljava/lang/Object;)Ljava/lang/Object;
        //   400: pop            
        //   401: goto            445
        //   404: new             Ljava/lang/StringBuilder;
        //   407: dup            
        //   408: invokespecial   java/lang/StringBuilder.<init>:()V
        //   411: ldc             "Illegal state "
        //   413: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   416: aload           state
        //   418: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   421: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   424: astore          15
        //   426: iconst_0       
        //   427: istore          16
        //   429: new             Ljava/lang/IllegalStateException;
        //   432: dup            
        //   433: aload           15
        //   435: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   438: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   441: checkcast       Ljava/lang/Throwable;
        //   444: athrow         
        //   445: nop            
        //   446: goto            47
        //   449: aload           cancellable$iv
        //   451: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.getResult:()Ljava/lang/Object;
        //   454: nop            
        //   455: dup            
        //   456: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   459: if_acmpne       466
        //   462: aload_2         /* $completion */
        //   463: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //   466: nop            
        //   467: areturn        
        //    Signature:
        //  (Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;>;)Ljava/lang/Object;
        //    StackMapTable: 00 13 FF 00 2F 00 0C 07 00 02 07 00 05 07 00 BC 01 07 00 BC 01 07 00 BE 07 00 B7 01 07 00 45 07 00 02 01 00 00 FE 00 41 07 00 05 01 07 00 05 09 47 07 00 51 FC 00 2D 07 00 51 FA 00 02 FC 00 1B 07 00 05 40 01 FE 00 34 01 01 01 FF 00 33 00 16 07 00 02 07 00 05 07 00 BC 01 07 00 BC 01 07 00 BE 07 00 B7 01 07 00 45 07 00 02 01 07 00 05 01 07 00 05 07 00 05 07 00 CC 07 00 CC 01 07 00 CC 01 07 00 D3 00 00 29 03 03 42 01 FF 00 0F 00 0F 07 00 02 07 00 05 07 00 BC 01 07 00 BC 01 07 00 BE 07 00 B7 01 07 00 45 07 00 02 01 07 00 05 01 07 00 05 00 00 14 28 FC 00 03 07 00 05 50 07 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public SelectClause2<Object, Mutex> getOnLock() {
        return this;
    }
    
    @Override
    public <R> void registerSelectClause2(@NotNull final SelectInstance<? super R> select, @Nullable final Object owner, @NotNull final Function2<? super Mutex, ? super Continuation<? super R>, ?> block) {
        while (!select.isSelected()) {
            final Object state = this._state;
            if (state instanceof Empty) {
                if (((Empty)state).locked != MutexKt.access$getUNLOCKED$p()) {
                    MutexImpl._state$FU.compareAndSet(this, state, new LockedQueue(((Empty)state).locked));
                }
                else {
                    final Object failure = select.performAtomicTrySelect(new TryLockDesc(this, owner));
                    if (failure == null) {
                        UndispatchedKt.startCoroutineUnintercepted((Function2<? super MutexImpl, ? super Continuation<? super Object>, ?>)block, this, select.getCompletion());
                        return;
                    }
                    if (failure == SelectKt.getALREADY_SELECTED()) {
                        return;
                    }
                    if (failure == MutexKt.access$getLOCK_FAIL$p()) {
                        continue;
                    }
                    if (failure == AtomicKt.RETRY_ATOMIC) {
                        continue;
                    }
                    throw new IllegalStateException(("performAtomicTrySelect(TryLockDesc) returned " + failure).toString());
                }
            }
            else if (state instanceof LockedQueue) {
                if (((LockedQueue)state).owner == owner) {
                    final int n = 0;
                    throw new IllegalStateException(("Already locked by " + owner).toString());
                }
                final LockSelect node = new LockSelect(owner, (SelectInstance<? super R>)select, (Function2<? super Mutex, ? super Continuation<? super R>, ?>)block);
                final LockFreeLinkedListNode this_$iv = (LockFreeLinkedListNode)state;
                final int $i$f$addLastIf = 0;
                final LockFreeLinkedListNode this_$iv$iv = this_$iv;
                final int $i$f$makeCondAddOp = 0;
                final LockFreeLinkedListNode.CondAddOp condAdd$iv = new LockFreeLinkedListNode.CondAddOp(node, node, this, state) {
                    @Nullable
                    @Override
                    public Object prepare(@NotNull final LockFreeLinkedListNode affected) {
                        final int n = 0;
                        return (this.this$0._state == this.$state$inlined) ? null : LockFreeLinkedListKt.getCONDITION_FALSE();
                    }
                };
                boolean b = false;
            Label_0375:
                while (true) {
                    final LockFreeLinkedListNode prev$iv = this_$iv.getPrevNode();
                    switch (prev$iv.tryCondAddNext(node, this_$iv, condAdd$iv)) {
                        case 1: {
                            b = true;
                            break Label_0375;
                        }
                        case 2: {
                            b = false;
                            break Label_0375;
                        }
                        default: {
                            continue;
                        }
                    }
                }
                if (b) {
                    select.disposeOnSelect(node);
                    return;
                }
                continue;
            }
            else {
                if (!(state instanceof OpDescriptor)) {
                    throw new IllegalStateException(("Illegal state " + state).toString());
                }
                ((OpDescriptor)state).perform(this);
            }
        }
    }
    
    @Override
    public boolean holdsLock(@NotNull final Object owner) {
        final Object state = this._state;
        final int n = 0;
        final Object o = state;
        return (o instanceof Empty) ? (((Empty)state).locked == owner) : (o instanceof LockedQueue && ((LockedQueue)state).owner == owner);
    }
    
    @Override
    public void unlock(@Nullable final Object owner) {
        final MutexImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Empty) {
                if (owner == null) {
                    if (((Empty)state).locked == MutexKt.access$getUNLOCKED$p()) {
                        final int n2 = 0;
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                }
                else if (((Empty)state).locked != owner) {
                    final int n3 = 0;
                    throw new IllegalStateException(("Mutex is locked by " + ((Empty)state).locked + " but expected " + owner).toString());
                }
                if (MutexImpl._state$FU.compareAndSet(this, state, MutexKt.access$getEMPTY_UNLOCKED$p())) {
                    return;
                }
                continue;
            }
            else if (o instanceof OpDescriptor) {
                ((OpDescriptor)state).perform(this);
            }
            else {
                if (!(o instanceof LockedQueue)) {
                    throw new IllegalStateException(("Illegal state " + state).toString());
                }
                if (owner != null && ((LockedQueue)state).owner != owner) {
                    final int n4 = 0;
                    throw new IllegalStateException(("Mutex is locked by " + ((LockedQueue)state).owner + " but expected " + owner).toString());
                }
                final LockFreeLinkedListNode waiter = ((LockedQueue)state).removeFirstOrNull();
                if (waiter == null) {
                    final UnlockOp op = new UnlockOp((LockedQueue)state);
                    if (MutexImpl._state$FU.compareAndSet(this, state, op) && op.perform(this) == null) {
                        return;
                    }
                    continue;
                }
                else {
                    final Object token = ((LockWaiter)waiter).tryResumeLockWaiter();
                    if (token != null) {
                        final LockedQueue lockedQueue = (LockedQueue)state;
                        Object owner2;
                        if ((owner2 = ((LockWaiter)waiter).owner) == null) {
                            owner2 = MutexKt.access$getLOCKED$p();
                        }
                        lockedQueue.owner = owner2;
                        ((LockWaiter)waiter).completeResumeLockWaiter(token);
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        final MutexImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Empty) {
                return "Mutex[" + ((Empty)state).locked + ']';
            }
            if (o instanceof OpDescriptor) {
                ((OpDescriptor)state).perform(this);
            }
            else {
                if (o instanceof LockedQueue) {
                    return "Mutex[" + ((LockedQueue)state).owner + ']';
                }
                throw new IllegalStateException(("Illegal state " + state).toString());
            }
        }
    }
    
    public MutexImpl(final boolean locked) {
        this._state = (locked ? MutexKt.access$getEMPTY_LOCKED$p() : MutexKt.access$getEMPTY_UNLOCKED$p());
    }
    
    static {
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "_state");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0016\u0010\f\u001a\u0004\u0018\u00010\u00052\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$TryLockDesc;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicDesc;", "mutex", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl;", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V", "complete", "", "op", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicOp;", "failure", "prepare", "PrepareOp", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class TryLockDesc extends AtomicDesc
    {
        @JvmField
        @NotNull
        public final MutexImpl mutex;
        @JvmField
        @Nullable
        public final Object owner;
        
        @Nullable
        @Override
        public Object prepare(@NotNull final AtomicOp<?> op) {
            final PrepareOp prepare = new PrepareOp(op);
            if (!MutexImpl._state$FU.compareAndSet(this.mutex, MutexKt.access$getEMPTY_UNLOCKED$p(), prepare)) {
                return MutexKt.access$getLOCK_FAIL$p();
            }
            return prepare.perform(this.mutex);
        }
        
        @Override
        public void complete(@NotNull final AtomicOp<?> op, @Nullable final Object failure) {
            final Empty update = (failure != null) ? MutexKt.access$getEMPTY_UNLOCKED$p() : ((this.owner == null) ? MutexKt.access$getEMPTY_LOCKED$p() : new Empty(this.owner));
            MutexImpl._state$FU.compareAndSet(this.mutex, op, update);
        }
        
        public TryLockDesc(@NotNull final MutexImpl mutex, @Nullable final Object owner) {
            this.mutex = mutex;
            this.owner = owner;
        }
        
        @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$TryLockDesc$PrepareOp;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;", "atomicOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicOp;", "(Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;Lkotlinx/coroutines/internal/AtomicOp;)V", "getAtomicOp", "()Lkotlinx/coroutines/internal/AtomicOp;", "perform", "", "affected", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
        private final class PrepareOp extends OpDescriptor
        {
            @NotNull
            private final AtomicOp<?> atomicOp;
            
            @Nullable
            @Override
            public Object perform(@Nullable final Object affected) {
                final Object update = this.getAtomicOp().isDecided() ? MutexKt.access$getEMPTY_UNLOCKED$p() : this.getAtomicOp();
                if (affected == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
                }
                MutexImpl._state$FU.compareAndSet(affected, this, update);
                return null;
            }
            
            @NotNull
            @Override
            public AtomicOp<?> getAtomicOp() {
                return this.atomicOp;
            }
            
            public PrepareOp(final AtomicOp<?> atomicOp) {
                this.atomicOp = atomicOp;
            }
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockedQueue;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;", "owner", "", "(Ljava/lang/Object;)V", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class LockedQueue extends LockFreeLinkedListHead
    {
        @JvmField
        @NotNull
        public Object owner;
        
        @NotNull
        @Override
        public String toString() {
            return "LockedQueue[" + this.owner + ']';
        }
        
        public LockedQueue(@NotNull final Object owner) {
            this.owner = owner;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b¢\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H&J\u0006\u0010\t\u001a\u00020\u0007J\n\u0010\n\u001a\u0004\u0018\u00010\u0004H&R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockWaiter;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V", "completeResumeLockWaiter", "", "token", "dispose", "tryResumeLockWaiter", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private abstract class LockWaiter extends LockFreeLinkedListNode implements DisposableHandle
    {
        @JvmField
        @Nullable
        public final Object owner;
        
        @Override
        public final void dispose() {
            this.remove();
        }
        
        @Nullable
        public abstract Object tryResumeLockWaiter();
        
        public abstract void completeResumeLockWaiter(@NotNull final Object p0);
        
        public LockWaiter(final Object owner) {
            this.owner = owner;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockCont;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockWaiter;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl;", "owner", "", "cont", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "completeResumeLockWaiter", "token", "toString", "", "tryResumeLockWaiter", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private final class LockCont extends LockWaiter
    {
        @JvmField
        @NotNull
        public final CancellableContinuation<Unit> cont;
        
        @Nullable
        @Override
        public Object tryResumeLockWaiter() {
            return this.cont.tryResume(Unit.INSTANCE, null, (Function1<? super Throwable, Unit>)new MutexImpl$LockCont$tryResumeLockWaiter.MutexImpl$LockCont$tryResumeLockWaiter$1(this));
        }
        
        @Override
        public void completeResumeLockWaiter(@NotNull final Object token) {
            this.cont.completeResume(token);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "LockCont[" + this.owner + ", " + this.cont + "] for " + MutexImpl.this;
        }
        
        public LockCont(@NotNull final Object owner, final CancellableContinuation<? super Unit> cont) {
            super(owner);
            this.cont = (CancellableContinuation<Unit>)cont;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002R\u00020\u0003BD\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t\u00f8\u0001\u0000¢\u0006\u0002\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016R1\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t8\u0006X\u0087\u0004\u00f8\u0001\u0000¢\u0006\u0004\n\u0002\u0010\rR\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockSelect;", "R", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockWaiter;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl;", "owner", "", "select", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Mutex;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;", "completeResumeLockWaiter", "", "token", "toString", "", "tryResumeLockWaiter", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private final class LockSelect<R> extends LockWaiter
    {
        @JvmField
        @NotNull
        public final SelectInstance<R> select;
        @JvmField
        @NotNull
        public final Function2<Mutex, Continuation<? super R>, Object> block;
        
        @Nullable
        @Override
        public Object tryResumeLockWaiter() {
            return this.select.trySelect() ? MutexKt.access$getSELECT_SUCCESS$p() : null;
        }
        
        @Override
        public void completeResumeLockWaiter(@NotNull final Object token) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (token != MutexKt.access$getSELECT_SUCCESS$p()) {
                    throw new AssertionError();
                }
            }
            CancellableKt.startCoroutineCancellable((Function2<? super MutexImpl, ? super Continuation<? super Object>, ?>)this.block, MutexImpl.this, (Continuation<? super Object>)this.select.getCompletion(), (Function1<? super Throwable, Unit>)new MutexImpl$LockSelect$completeResumeLockWaiter.MutexImpl$LockSelect$completeResumeLockWaiter$2(this));
        }
        
        @NotNull
        @Override
        public String toString() {
            return "LockSelect[" + this.owner + ", " + this.select + "] for " + MutexImpl.this;
        }
        
        public LockSelect(@NotNull final Object owner, @NotNull final SelectInstance<? super R> select, final Function2<? super Mutex, ? super Continuation<? super R>, ?> block) {
            super(owner);
            this.select = (SelectInstance<R>)select;
            this.block = (Function2<Mutex, Continuation<? super R>, Object>)block;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0002H\u0016R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$UnlockOp;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicOp;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl;", "queue", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/MutexImpl$LockedQueue;", "(Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;)V", "complete", "", "affected", "failure", "", "prepare", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class UnlockOp extends AtomicOp<MutexImpl>
    {
        @JvmField
        @NotNull
        public final LockedQueue queue;
        
        @Nullable
        @Override
        public Object prepare(@NotNull final MutexImpl affected) {
            return this.queue.isEmpty() ? null : MutexKt.access$getUNLOCK_FAIL$p();
        }
        
        @Override
        public void complete(@NotNull final MutexImpl affected, @Nullable final Object failure) {
            final Object update = (failure == null) ? MutexKt.access$getEMPTY_UNLOCKED$p() : this.queue;
            MutexImpl._state$FU.compareAndSet(affected, this, update);
        }
        
        public UnlockOp(@NotNull final LockedQueue queue) {
            this.queue = queue;
        }
    }
}
