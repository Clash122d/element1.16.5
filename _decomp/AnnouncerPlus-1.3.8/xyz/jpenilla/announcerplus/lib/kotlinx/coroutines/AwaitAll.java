// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u000e:\u0002\u000b\fB\u001d\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086@\u00f8\u0001\u0000¢\u0006\u0004\b\b\u0010\tR$\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00028\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll;", "T", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Deferred;", "deferreds", "<init>", "([Lkotlinx/coroutines/Deferred;)V", "", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Deferred;", "AwaitAllNode", "DisposeHandlersOnCancel", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "" })
final class AwaitAll<T>
{
    volatile int notCompletedCount;
    static final AtomicIntegerFieldUpdater notCompletedCount$FU;
    private final Deferred<T>[] deferreds;
    
    @Nullable
    public final Object await(@NotNull final Continuation<? super List<? extends T>> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_2        /* $i$f$suspendCancellableCoroutine */
        //     2: aload_1         /* $completion */
        //     3: astore_3        /* uCont$iv */
        //     4: iconst_0       
        //     5: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-CancellableContinuationKt$suspendCancellableCoroutine$2$iv
        //     7: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl;
        //    10: dup            
        //    11: aload_3         /* uCont$iv */
        //    12: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    15: iconst_1       
        //    16: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;I)V
        //    19: astore          cancellable$iv
        //    21: aload           cancellable$iv
        //    23: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.initCancellability:()V
        //    26: aload           cancellable$iv
        //    28: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;
        //    31: astore          cont
        //    33: iconst_0       
        //    34: istore          $i$a$-suspendCancellableCoroutine-AwaitAll$await$2
        //    36: aload_0         /* this */
        //    37: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll.access$getDeferreds$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll;)[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Deferred;
        //    40: arraylength    
        //    41: istore          8
        //    43: iload           8
        //    45: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode;
        //    48: astore          9
        //    50: iconst_0       
        //    51: istore          10
        //    53: iload           10
        //    55: iload           8
        //    57: if_icmpge       177
        //    60: aload           9
        //    62: iload           10
        //    64: iload           10
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/Boxing.boxInt:(I)Ljava/lang/Integer;
        //    69: checkcast       Ljava/lang/Number;
        //    72: invokevirtual   java/lang/Number.intValue:()I
        //    75: istore          11
        //    77: istore          12
        //    79: astore          13
        //    81: iconst_0       
        //    82: istore          $i$a$-<init>-AwaitAll$await$2$nodes$1
        //    84: aload_0         /* this */
        //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll.access$getDeferreds$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll;)[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Deferred;
        //    88: iload           i
        //    90: aaload         
        //    91: astore          deferred
        //    93: aload           deferred
        //    95: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Deferred.start:()Z
        //   100: pop            
        //   101: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode;
        //   104: dup            
        //   105: aload_0         /* this */
        //   106: aload           cont
        //   108: aload           deferred
        //   110: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;
        //   113: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;)V
        //   116: astore          16
        //   118: iconst_0       
        //   119: istore          17
        //   121: iconst_0       
        //   122: istore          18
        //   124: aload           16
        //   126: astore          $this$apply
        //   128: iconst_0       
        //   129: istore          $i$a$-apply-AwaitAll$await$2$nodes$1$1
        //   131: aload           $this$apply
        //   133: aload           deferred
        //   135: aload           $this$apply
        //   137: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandlerBase;
        //   140: astore          $this$asHandler$iv
        //   142: iconst_0       
        //   143: istore          $i$f$getAsHandler
        //   145: aload           $this$asHandler$iv
        //   147: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   150: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Deferred.invokeOnCompletion:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;
        //   155: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode.setHandle:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;)V
        //   158: nop            
        //   159: aload           16
        //   161: nop            
        //   162: astore          23
        //   164: aload           13
        //   166: iload           12
        //   168: aload           23
        //   170: aastore        
        //   171: iinc            10, 1
        //   174: goto            53
        //   177: aload           9
        //   179: astore          nodes
        //   181: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;
        //   184: dup            
        //   185: aload_0         /* this */
        //   186: aload           nodes
        //   188: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll;[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode;)V
        //   191: astore          disposer
        //   193: aload           nodes
        //   195: astore          $this$forEach$iv
        //   197: iconst_0       
        //   198: istore          $i$f$forEach
        //   200: aload           $this$forEach$iv
        //   202: astore          11
        //   204: aload           11
        //   206: arraylength    
        //   207: istore          14
        //   209: iconst_0       
        //   210: istore          15
        //   212: iload           15
        //   214: iload           14
        //   216: if_icmpge       246
        //   219: aload           11
        //   221: iload           15
        //   223: aaload         
        //   224: astore          element$iv
        //   226: aload           element$iv
        //   228: astore          it
        //   230: iconst_0       
        //   231: istore          $i$a$-forEach-AwaitAll$await$2$1
        //   233: aload           it
        //   235: aload           disposer
        //   237: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode.setDisposer:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;)V
        //   240: iinc            15, 1
        //   243: goto            212
        //   246: nop            
        //   247: aload           cont
        //   249: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation.isCompleted:()Z
        //   254: ifeq            265
        //   257: aload           disposer
        //   259: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel.disposeAll:()V
        //   262: goto            287
        //   265: aload           cont
        //   267: aload           disposer
        //   269: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancelHandlerBase;
        //   272: astore          $this$asHandler$iv
        //   274: iconst_0       
        //   275: istore          $i$f$getAsHandler
        //   277: aload           $this$asHandler$iv
        //   279: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   282: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation.invokeOnCancellation:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   287: nop            
        //   288: aload           cancellable$iv
        //   290: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.getResult:()Ljava/lang/Object;
        //   293: nop            
        //   294: dup            
        //   295: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   298: if_acmpne       305
        //   301: aload_1         /* $completion */
        //   302: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //   305: nop            
        //   306: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-Ljava/util/List<+TT;>;>;)Ljava/lang/Object;
        //    StackMapTable: 00 07 FF 00 35 00 0B 07 00 02 07 00 42 01 07 00 42 01 07 00 2D 07 00 3C 01 01 07 00 44 01 00 00 FB 00 7B FF 00 22 00 19 07 00 02 07 00 42 01 07 00 42 01 07 00 2D 07 00 3C 01 07 00 20 07 00 44 01 07 00 44 00 00 01 01 00 00 00 00 00 00 00 00 07 00 44 00 00 21 12 FF 00 15 00 19 07 00 02 07 00 42 01 07 00 42 01 07 00 2D 07 00 3C 01 07 00 20 07 00 05 01 07 00 44 00 00 01 01 00 00 00 00 00 00 00 00 07 00 44 00 00 51 07 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public AwaitAll(@NotNull final Deferred<? extends T>[] deferreds) {
        this.deferreds = (Deferred<T>[])deferreds;
        this.notCompletedCount = this.deferreds.length;
    }
    
    static {
        notCompletedCount$FU = AtomicIntegerFieldUpdater.newUpdater(AwaitAll.class, "notCompletedCount");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\b\u001a\u00020\tJ\u0013\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016R \u0010\u0002\u001a\u0012\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00050\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancelHandler;", "nodes", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll;", "(Lkotlinx/coroutines/AwaitAll;[Lkotlinx/coroutines/AwaitAll$AwaitAllNode;)V", "[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode;", "disposeAll", "", "invoke", "cause", "", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private final class DisposeHandlersOnCancel extends CancelHandler
    {
        private final AwaitAllNode[] nodes;
        
        public final void disposeAll() {
            final Object[] $this$forEach$iv = this.nodes;
            final int $i$f$forEach = 0;
            for (final AwaitAllNode it : $this$forEach$iv) {
                final Object element$iv = it;
                final int n = 0;
                it.getHandle().dispose();
            }
        }
        
        @Override
        public void invoke(@Nullable final Throwable cause) {
            this.disposeAll();
        }
        
        @NotNull
        @Override
        public String toString() {
            return "DisposeHandlersOnCancel[" + this.nodes + ']';
        }
        
        public DisposeHandlersOnCancel(final AwaitAllNode[] nodes) {
            this.nodes = nodes;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00040\u001eB#\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00018\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR<\u0010\u0015\u001a\u000e\u0018\u00010\u000eR\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0010\u001a\u000e\u0018\u00010\u000eR\b\u0012\u0004\u0012\u00028\u00000\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "", "continuation", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "job", "<init>", "(Lkotlinx/coroutines/AwaitAll;Lkotlinx/coroutines/CancellableContinuation;Lkotlinx/coroutines/Job;)V", "", "cause", "", "invoke", "(Ljava/lang/Throwable;)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll;", "value", "getDisposer", "()Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "setDisposer", "(Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;)V", "disposer", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "handle", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "getHandle", "()Lkotlinx/coroutines/DisposableHandle;", "setHandle", "(Lkotlinx/coroutines/DisposableHandle;)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;" })
    private final class AwaitAllNode extends JobNode<Job>
    {
        @NotNull
        public DisposableHandle handle;
        private volatile Object _disposer;
        private final CancellableContinuation<List<? extends T>> continuation;
        
        @NotNull
        public final DisposableHandle getHandle() {
            final DisposableHandle handle = this.handle;
            if (handle == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handle");
            }
            return handle;
        }
        
        public final void setHandle(@NotNull final DisposableHandle <set-?>) {
            this.handle = <set-?>;
        }
        
        @Nullable
        public final DisposeHandlersOnCancel getDisposer() {
            return (DisposeHandlersOnCancel)this._disposer;
        }
        
        public final void setDisposer(@Nullable final DisposeHandlersOnCancel value) {
            this._disposer = value;
        }
        
        @Override
        public void invoke(@Nullable final Throwable cause) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ifnull          47
            //     4: aload_0         /* this */
            //     5: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode.continuation:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;
            //     8: aload_1         /* cause */
            //     9: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation.tryResumeWithException:(Ljava/lang/Throwable;)Ljava/lang/Object;
            //    14: astore_2        /* token */
            //    15: aload_2         /* token */
            //    16: ifnull          189
            //    19: aload_0         /* this */
            //    20: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode.continuation:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;
            //    23: aload_2         /* token */
            //    24: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation.completeResume:(Ljava/lang/Object;)V
            //    29: aload_0         /* this */
            //    30: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode.getDisposer:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;
            //    33: dup            
            //    34: ifnull          43
            //    37: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel.disposeAll:()V
            //    40: goto            189
            //    43: pop            
            //    44: goto            189
            //    47: aload_0         /* this */
            //    48: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode.this$0:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll;
            //    51: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll.notCompletedCount$FU:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
            //    54: swap           
            //    55: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.decrementAndGet:(Ljava/lang/Object;)I
            //    58: ifne            189
            //    61: aload_0         /* this */
            //    62: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode.continuation:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;
            //    65: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
            //    68: astore_2       
            //    69: aload_0         /* this */
            //    70: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll$AwaitAllNode.this$0:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll;
            //    73: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll.access$getDeferreds$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AwaitAll;)[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Deferred;
            //    76: astore_3        /* $this$map$iv */
            //    77: iconst_0       
            //    78: istore          $i$f$map
            //    80: aload_3         /* $this$map$iv */
            //    81: astore          5
            //    83: new             Ljava/util/ArrayList;
            //    86: dup            
            //    87: aload_3         /* $this$map$iv */
            //    88: arraylength    
            //    89: invokespecial   java/util/ArrayList.<init>:(I)V
            //    92: checkcast       Ljava/util/Collection;
            //    95: astore          destination$iv$iv
            //    97: iconst_0       
            //    98: istore          $i$f$mapTo
            //   100: aload           $this$mapTo$iv$iv
            //   102: astore          8
            //   104: aload           8
            //   106: arraylength    
            //   107: istore          9
            //   109: iconst_0       
            //   110: istore          10
            //   112: iload           10
            //   114: iload           9
            //   116: if_icmpge       162
            //   119: aload           8
            //   121: iload           10
            //   123: aaload         
            //   124: astore          item$iv$iv
            //   126: aload           destination$iv$iv
            //   128: aload           item$iv$iv
            //   130: astore          12
            //   132: astore          14
            //   134: iconst_0       
            //   135: istore          $i$a$-map-AwaitAll$AwaitAllNode$invoke$1
            //   137: aload           it
            //   139: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Deferred.getCompleted:()Ljava/lang/Object;
            //   144: astore          15
            //   146: aload           14
            //   148: aload           15
            //   150: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   155: pop            
            //   156: iinc            10, 1
            //   159: goto            112
            //   162: aload           destination$iv$iv
            //   164: checkcast       Ljava/util/List;
            //   167: astore_3        /* $this$map$iv */
            //   168: iconst_0       
            //   169: istore          4
            //   171: aload_2        
            //   172: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
            //   175: astore          5
            //   177: iconst_0       
            //   178: istore          6
            //   180: aload_3        
            //   181: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
            //   184: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
            //   189: return         
            //    StackMapTable: 00 05 FF 00 2B 00 03 07 00 02 07 00 60 07 00 62 00 01 07 00 4A FA 00 03 FF 00 40 00 0B 07 00 02 07 00 60 07 00 70 07 00 7D 01 07 00 7D 07 00 7B 01 07 00 7D 01 01 00 00 31 FF 00 1A 00 02 07 00 02 07 00 60 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        public AwaitAllNode(@NotNull final CancellableContinuation<? super List<? extends T>> continuation, final Job job) {
            super(job);
            this.continuation = (CancellableContinuation<List<? extends T>>)continuation;
            this._disposer = null;
        }
    }
}
