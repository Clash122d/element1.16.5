// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobCancellingNode;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DelayKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.CancellableKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.UndispatchedKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicDesc;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicOp;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImplKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.OpDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineExceptionHandlerKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CompletionHandlerBase;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CompletedExceptionally;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DisposableHandle;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListHead;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000®\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020Y2\b\u0012\u0004\u0012\u00028\u00000Z2\b\u0012\u0004\u0012\u00028\u00000[2\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060Bj\u0002`C:\u0004TUVWB\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\u0011\u001a\u00020\b2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\fJ8\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u001c\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000e0 H\u0016\u00f8\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010\u000e2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010\u001cJ \u0010+\u001a\u00020\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)H\u0016\u00f8\u0001\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u001b\u00105\u001a\u0004\u0018\u00010\u000e2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J5\u00108\u001a\u00020\b*\u0002072\u001c\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000e0 H\u0096\u0002\u00f8\u0001\u0000¢\u0006\u0004\b8\u00109JG\u00108\u001a\u00020\b\"\u0004\b\u0001\u0010:*\b\u0012\u0004\u0012\u00028\u00010;2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000e0<H\u0096\u0002\u00f8\u0001\u0000¢\u0006\u0004\b8\u0010=J[\u00108\u001a\u00020\b\"\u0004\b\u0001\u0010>\"\u0004\b\u0002\u0010:*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020?2\u0006\u0010@\u001a\u00028\u00012\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000e0<H\u0096\u0002\u00f8\u0001\u0000¢\u0006\u0004\b8\u0010AR\u001e\u0010F\u001a\n\u0018\u00010Bj\u0004\u0018\u0001`C8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0016\u0010N\u001a\u0002008V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u00102R(\u0010R\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010\nR\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010S\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006X" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl;", "R", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "uCont", "<init>", "(Lkotlin/coroutines/Continuation;)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "handle", "", "disposeOnSelect", "(Lkotlinx/coroutines/DisposableHandle;)V", "doAfterSelect", "()V", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "", "value", "block", "doResume", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getResult", "()Ljava/lang/Object;", "Ljava/lang/StackTraceElement;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "", "e", "handleBuilderException", "(Ljava/lang/Throwable;)V", "initCancellability", "", "timeMillis", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "onTimeout", "(JLkotlin/jvm/functions/Function1;)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicDesc;", "desc", "performAtomicTrySelect", "(Lkotlinx/coroutines/internal/AtomicDesc;)Ljava/lang/Object;", "exception", "resumeSelectWithException", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "trySelect", "()Z", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "otherOp", "trySelectOther", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause0;", "invoke", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", "P", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/CoroutineStackFrame;", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "getCompletion", "()Lkotlin/coroutines/Continuation;", "completion", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "isSelected", "getParentHandle", "()Lkotlinx/coroutines/DisposableHandle;", "setParentHandle", "parentHandle", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "AtomicSelectOp", "DisposeNode", "PairSelectOp", "SelectOnCancelling", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListHead;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilder;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;" })
@PublishedApi
public final class SelectBuilderImpl<R> extends LockFreeLinkedListHead implements SelectBuilder<R>, SelectInstance<R>, Continuation<R>, CoroutineStackFrame
{
    volatile Object _state;
    static final AtomicReferenceFieldUpdater _state$FU;
    volatile Object _result;
    static final AtomicReferenceFieldUpdater _result$FU;
    private volatile Object _parentHandle;
    private final Continuation<R> uCont;
    
    @Nullable
    @Override
    public CoroutineStackFrame getCallerFrame() {
        Continuation<R> uCont;
        if (!((uCont = this.uCont) instanceof CoroutineStackFrame)) {
            uCont = null;
        }
        return (CoroutineStackFrame)uCont;
    }
    
    @Nullable
    @Override
    public StackTraceElement getStackTraceElement() {
        return null;
    }
    
    private final DisposableHandle getParentHandle() {
        return (DisposableHandle)this._parentHandle;
    }
    
    private final void setParentHandle(final DisposableHandle value) {
        this._parentHandle = value;
    }
    
    @NotNull
    @Override
    public CoroutineContext getContext() {
        return this.uCont.getContext();
    }
    
    @NotNull
    @Override
    public Continuation<R> getCompletion() {
        return this;
    }
    
    private final void doResume(final Function0<?> value, final Function0<Unit> block) {
        final int $i$f$doResume = 0;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (!this.isSelected()) {
                throw new AssertionError();
            }
        }
        final SelectBuilderImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object result = $this$loop$iv._result;
            final int n2 = 0;
            if (result == SelectKt.access$getUNDECIDED$p()) {
                final Object update = value.invoke();
                if (SelectBuilderImpl._result$FU.compareAndSet(this, SelectKt.access$getUNDECIDED$p(), update)) {
                    return;
                }
                continue;
            }
            else {
                if (result != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (SelectBuilderImpl._result$FU.compareAndSet(this, IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED(), SelectKt.access$getRESUMED$p())) {
                    block.invoke();
                    return;
                }
                continue;
            }
        }
    }
    
    @Override
    public void resumeWith(@NotNull final Object result) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* this_$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$doResume */
        //     4: iconst_0       
        //     5: istore          4
        //     7: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    10: ifeq            34
        //    13: iconst_0       
        //    14: istore          $i$a$-assert-SelectBuilderImpl$doResume$1$iv
        //    16: aload_2         /* this_$iv */
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl.isSelected:()Z
        //    20: ifne            34
        //    23: new             Ljava/lang/AssertionError;
        //    26: dup            
        //    27: invokespecial   java/lang/AssertionError.<init>:()V
        //    30: checkcast       Ljava/lang/Throwable;
        //    33: athrow         
        //    34: aload_2         /* this_$iv */
        //    35: astore          $this$loop$iv$iv
        //    37: iconst_0       
        //    38: istore          $i$f$loop
        //    40: nop            
        //    41: aload           $this$loop$iv$iv
        //    43: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl._result:Ljava/lang/Object;
        //    46: astore          result$iv
        //    48: iconst_0       
        //    49: istore          $i$a$-loop-SelectBuilderImpl$doResume$2$iv
        //    51: nop            
        //    52: aload           result$iv
        //    54: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectKt.access$getUNDECIDED$p:()Ljava/lang/Object;
        //    57: if_acmpne       91
        //    60: iconst_0       
        //    61: istore          $i$a$-doResume-SelectBuilderImpl$resumeWith$1
        //    63: aload_1         /* result */
        //    64: aconst_null    
        //    65: iconst_1       
        //    66: aconst_null    
        //    67: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionStateKt.toState$default:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Object;
        //    70: astore          update$iv
        //    72: aload_2         /* this_$iv */
        //    73: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl._result$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //    76: swap           
        //    77: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectKt.access$getUNDECIDED$p:()Ljava/lang/Object;
        //    80: aload           update$iv
        //    82: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //    85: ifeq            232
        //    88: goto            236
        //    91: aload           result$iv
        //    93: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    96: if_acmpne       219
        //    99: aload_2         /* this_$iv */
        //   100: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl._result$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   103: swap           
        //   104: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   107: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectKt.access$getRESUMED$p:()Ljava/lang/Object;
        //   110: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   113: ifeq            232
        //   116: iconst_0       
        //   117: istore          $i$a$-doResume-SelectBuilderImpl$resumeWith$2
        //   119: aload_1         /* result */
        //   120: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.isFailure-impl:(Ljava/lang/Object;)Z
        //   123: ifeq            205
        //   126: aload_0         /* this */
        //   127: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   130: astore          10
        //   132: aload_1         /* result */
        //   133: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.exceptionOrNull-impl:(Ljava/lang/Object;)Ljava/lang/Throwable;
        //   136: dup            
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   140: astore          exception$iv
        //   142: iconst_0       
        //   143: istore          $i$f$resumeWithStackTrace
        //   145: aload           $this$resumeWithStackTrace$iv
        //   147: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   150: astore          13
        //   152: iconst_0       
        //   153: istore          $i$f$recoverStackTrace
        //   155: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getRECOVER_STACK_TRACES:()Z
        //   158: ifeq            169
        //   161: aload           $this$resumeWithStackTrace$iv
        //   163: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   166: ifne            174
        //   169: aload           exception$iv
        //   171: goto            184
        //   174: aload           exception$iv
        //   176: aload           $this$resumeWithStackTrace$iv
        //   178: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   181: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.access$recoverFromStackFrame:(Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;
        //   184: astore          null
        //   186: iconst_0       
        //   187: istore          15
        //   189: aload           14
        //   191: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   194: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   197: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   202: goto            215
        //   205: aload_0         /* this */
        //   206: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   209: aload_1         /* result */
        //   210: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   215: nop            
        //   216: goto            236
        //   219: new             Ljava/lang/IllegalStateException;
        //   222: dup            
        //   223: ldc             "Already resumed"
        //   225: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   228: checkcast       Ljava/lang/Throwable;
        //   231: athrow         
        //   232: nop            
        //   233: goto            40
        //   236: return         
        //    StackMapTable: 00 0B FE 00 22 07 00 02 01 01 FF 00 05 00 06 07 00 02 07 00 B5 07 00 02 01 07 00 02 01 00 00 FD 00 32 07 00 B5 01 FF 00 4D 00 0F 07 00 02 07 00 B5 07 00 02 01 07 00 02 01 07 00 B5 01 01 00 07 00 0B 07 00 A0 01 07 00 EA 01 00 01 07 00 0B 44 07 00 0B FF 00 09 00 0F 07 00 02 07 00 B5 07 00 02 01 07 00 02 01 07 00 B5 01 01 00 07 00 0B 07 00 A0 01 07 00 EA 01 00 02 07 00 0B 07 00 A0 FF 00 14 00 09 07 00 02 07 00 B5 07 00 02 01 07 00 02 01 07 00 B5 01 01 00 00 09 FA 00 03 0C FC 00 03 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void resumeSelectWithException(@NotNull final Throwable exception) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* this_$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$doResume */
        //     4: iconst_0       
        //     5: istore          4
        //     7: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    10: ifeq            34
        //    13: iconst_0       
        //    14: istore          $i$a$-assert-SelectBuilderImpl$doResume$1$iv
        //    16: aload_2         /* this_$iv */
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl.isSelected:()Z
        //    20: ifne            34
        //    23: new             Ljava/lang/AssertionError;
        //    26: dup            
        //    27: invokespecial   java/lang/AssertionError.<init>:()V
        //    30: checkcast       Ljava/lang/Throwable;
        //    33: athrow         
        //    34: aload_2         /* this_$iv */
        //    35: astore          $this$loop$iv$iv
        //    37: iconst_0       
        //    38: istore          $i$f$loop
        //    40: nop            
        //    41: aload           $this$loop$iv$iv
        //    43: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl._result:Ljava/lang/Object;
        //    46: astore          result$iv
        //    48: iconst_0       
        //    49: istore          $i$a$-loop-SelectBuilderImpl$doResume$2$iv
        //    51: nop            
        //    52: aload           result$iv
        //    54: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectKt.access$getUNDECIDED$p:()Ljava/lang/Object;
        //    57: if_acmpne       135
        //    60: iconst_0       
        //    61: istore          $i$a$-doResume-SelectBuilderImpl$resumeSelectWithException$1
        //    63: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //    66: dup            
        //    67: aload_1         /* exception */
        //    68: astore          9
        //    70: aload_0         /* this */
        //    71: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    74: astore          continuation$iv
        //    76: iconst_0       
        //    77: istore          $i$f$recoverStackTrace
        //    79: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getRECOVER_STACK_TRACES:()Z
        //    82: ifeq            93
        //    85: aload           continuation$iv
        //    87: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //    90: ifne            98
        //    93: aload           exception$iv
        //    95: goto            108
        //    98: aload           exception$iv
        //   100: aload           continuation$iv
        //   102: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.access$recoverFromStackFrame:(Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;
        //   108: iconst_0       
        //   109: iconst_2       
        //   110: aconst_null    
        //   111: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   114: astore          update$iv
        //   116: aload_2         /* this_$iv */
        //   117: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl._result$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   120: swap           
        //   121: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectKt.access$getUNDECIDED$p:()Ljava/lang/Object;
        //   124: aload           update$iv
        //   126: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   129: ifeq            211
        //   132: goto            215
        //   135: aload           result$iv
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   140: if_acmpne       198
        //   143: aload_2         /* this_$iv */
        //   144: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl._result$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   147: swap           
        //   148: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   151: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectKt.access$getRESUMED$p:()Ljava/lang/Object;
        //   154: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   157: ifeq            211
        //   160: iconst_0       
        //   161: istore          $i$a$-doResume-SelectBuilderImpl$resumeSelectWithException$2
        //   163: aload_0         /* this */
        //   164: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   167: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   170: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   173: astore          9
        //   175: aload_1         /* exception */
        //   176: astore          10
        //   178: iconst_0       
        //   179: istore          11
        //   181: aload           10
        //   183: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   186: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   189: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   194: nop            
        //   195: goto            215
        //   198: new             Ljava/lang/IllegalStateException;
        //   201: dup            
        //   202: ldc             "Already resumed"
        //   204: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   207: checkcast       Ljava/lang/Throwable;
        //   210: athrow         
        //   211: nop            
        //   212: goto            40
        //   215: return         
        //    StackMapTable: 00 09 FE 00 22 07 00 02 01 01 FF 00 05 00 06 07 00 02 07 00 A0 07 00 02 01 07 00 02 01 00 00 FF 00 34 00 0C 07 00 02 07 00 A0 07 00 02 01 07 00 02 01 07 00 B5 01 01 07 00 A0 07 00 0B 01 00 02 08 00 3F 08 00 3F FF 00 04 00 0C 07 00 02 07 00 A0 07 00 02 01 07 00 02 01 07 00 B5 01 01 07 00 A0 07 00 0B 01 00 02 08 00 3F 08 00 3F FF 00 09 00 0C 07 00 02 07 00 A0 07 00 02 01 07 00 02 01 07 00 B5 01 01 07 00 A0 07 00 0B 01 00 03 08 00 3F 08 00 3F 07 00 A0 FF 00 1A 00 08 07 00 02 07 00 A0 07 00 02 01 07 00 02 01 07 00 B5 01 00 00 3E 0C FF 00 03 00 0C 07 00 02 07 00 A0 07 00 02 01 07 00 02 01 07 00 B5 01 01 07 00 B5 07 00 B5 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @PublishedApi
    @Nullable
    public final Object getResult() {
        if (!this.isSelected()) {
            this.initCancellability();
        }
        Object result = this._result;
        if (result == SelectKt.access$getUNDECIDED$p()) {
            if (SelectBuilderImpl._result$FU.compareAndSet(this, SelectKt.access$getUNDECIDED$p(), IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED())) {
                return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            }
            result = this._result;
        }
        if (result == SelectKt.access$getRESUMED$p()) {
            throw new IllegalStateException("Already resumed");
        }
        if (result instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally)result).cause;
        }
        return result;
    }
    
    private final void initCancellability() {
        final Job job = this.getContext().get((CoroutineContext.Key<Job>)Job.Key);
        if (job != null) {
            final Job job2;
            final Job parent = job2 = job;
            final boolean b = true;
            final boolean b2 = false;
            final CompletionHandlerBase $this$asHandler$iv = new SelectOnCancelling(parent);
            final int $i$f$getAsHandler = 0;
            final DisposableHandle newRegistration = Job.DefaultImpls.invokeOnCompletion$default(job2, b, b2, $this$asHandler$iv, 2, null);
            this.setParentHandle(newRegistration);
            if (this.isSelected()) {
                newRegistration.dispose();
            }
        }
    }
    
    @PublishedApi
    public final void handleBuilderException(@NotNull final Throwable e) {
        if (this.trySelect()) {
            final Result.Companion companion = Result.Companion;
            this.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
        }
        else if (!(e instanceof CancellationException)) {
            final Object result = this.getResult();
            if (result instanceof CompletedExceptionally) {
                final Throwable exception$iv = ((CompletedExceptionally)result).cause;
                final int $i$f$unwrap = 0;
                final Throwable t = DebugKt.getRECOVER_STACK_TRACES() ? StackTraceRecoveryKt.unwrapImpl(exception$iv) : exception$iv;
                final int $i$f$unwrap2 = 0;
                if (t == (DebugKt.getRECOVER_STACK_TRACES() ? StackTraceRecoveryKt.unwrapImpl(e) : e)) {
                    return;
                }
            }
            CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), e);
        }
    }
    
    @Override
    public boolean isSelected() {
        final SelectBuilderImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            if (state == SelectKt.getNOT_SELECTED()) {
                return false;
            }
            if (!(state instanceof OpDescriptor)) {
                return true;
            }
            ((OpDescriptor)state).perform(this);
        }
    }
    
    @Override
    public void disposeOnSelect(@NotNull final DisposableHandle handle) {
        final DisposeNode node = new DisposeNode(handle);
        if (!this.isSelected()) {
            this.addLast(node);
            if (!this.isSelected()) {
                return;
            }
        }
        handle.dispose();
    }
    
    private final void doAfterSelect() {
        final DisposableHandle parentHandle = this.getParentHandle();
        if (parentHandle != null) {
            parentHandle.dispose();
        }
        final LockFreeLinkedListHead this_$iv = this;
        final int $i$f$forEach = 0;
        final Object next = this_$iv.getNext();
        if (next == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        for (LockFreeLinkedListNode cur$iv = (LockFreeLinkedListNode)next; Intrinsics.areEqual(cur$iv, this_$iv) ^ true; cur$iv = cur$iv.getNextNode()) {
            if (cur$iv instanceof DisposeNode) {
                final DisposeNode it = (DisposeNode)cur$iv;
                final int n = 0;
                it.handle.dispose();
            }
        }
    }
    
    @Override
    public boolean trySelect() {
        final Object result = this.trySelectOther(null);
        boolean b;
        if (result == CancellableContinuationImplKt.RESUME_TOKEN) {
            b = true;
        }
        else {
            if (result != null) {
                throw new IllegalStateException(("Unexpected trySelectIdempotent result " + result).toString());
            }
            b = false;
        }
        return b;
    }
    
    @Nullable
    @Override
    public Object trySelectOther(@Nullable final PrepareOp otherOp) {
        final SelectBuilderImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        Object state = null;
        Label_0194: {
            while (true) {
                state = $this$loop$iv._state;
                final int n = 0;
                if (state == SelectKt.getNOT_SELECTED()) {
                    if (otherOp == null) {
                        if (!SelectBuilderImpl._state$FU.compareAndSet(this, SelectKt.getNOT_SELECTED(), null)) {
                            continue;
                        }
                        break;
                    }
                    else {
                        final PairSelectOp pairSelectOp = new PairSelectOp(otherOp);
                        if (!SelectBuilderImpl._state$FU.compareAndSet(this, SelectKt.getNOT_SELECTED(), pairSelectOp)) {
                            continue;
                        }
                        final Object decision = pairSelectOp.perform(this);
                        if (decision != null) {
                            return decision;
                        }
                        break;
                    }
                }
                else {
                    if (!(state instanceof OpDescriptor)) {
                        break Label_0194;
                    }
                    if (otherOp != null) {
                        final AtomicOp otherAtomicOp = otherOp.getAtomicOp();
                        if (otherAtomicOp instanceof AtomicSelectOp && ((AtomicSelectOp)otherAtomicOp).impl == this) {
                            throw new IllegalStateException("Cannot use matching select clauses on the same object".toString());
                        }
                        if (otherAtomicOp.isEarlierThan((OpDescriptor)state)) {
                            return AtomicKt.RETRY_ATOMIC;
                        }
                    }
                    ((OpDescriptor)state).perform(this);
                }
            }
            this.doAfterSelect();
            return CancellableContinuationImplKt.RESUME_TOKEN;
        }
        if (otherOp == null) {
            return null;
        }
        if (state == otherOp.desc) {
            return CancellableContinuationImplKt.RESUME_TOKEN;
        }
        return null;
    }
    
    @Nullable
    @Override
    public Object performAtomicTrySelect(@NotNull final AtomicDesc desc) {
        return new AtomicSelectOp(this, desc).perform(null);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "SelectInstance(state=" + this._state + ", result=" + this._result + ')';
    }
    
    @Override
    public void invoke(@NotNull final SelectClause0 $this$invoke, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        $this$invoke.registerSelectClause0((SelectInstance<? super Object>)this, (Function1<? super Continuation<? super Object>, ?>)block);
    }
    
    @Override
    public <Q> void invoke(@NotNull final SelectClause1<? extends Q> $this$invoke, @NotNull final Function2<? super Q, ? super Continuation<? super R>, ?> block) {
        $this$invoke.registerSelectClause1((SelectInstance<? super Object>)this, (Function2<? super Q, ? super Continuation<? super Object>, ?>)block);
    }
    
    @Override
    public <P, Q> void invoke(@NotNull final SelectClause2<? super P, ? extends Q> $this$invoke, final P param, @NotNull final Function2<? super Q, ? super Continuation<? super R>, ?> block) {
        $this$invoke.registerSelectClause2((SelectInstance<? super Object>)this, param, (Function2<? super Q, ? super Continuation<? super Object>, ?>)block);
    }
    
    @Override
    public void onTimeout(final long timeMillis, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        if (timeMillis <= 0L) {
            if (this.trySelect()) {
                UndispatchedKt.startCoroutineUnintercepted((Function1<? super Continuation<? super Object>, ?>)block, this.getCompletion());
            }
            return;
        }
        final int $i$f$Runnable = 0;
        final Runnable action = new Runnable(this, block) {
            @Override
            public final void run() {
                final int n = 0;
                if (this.this$0.trySelect()) {
                    CancellableKt.startCoroutineCancellable((Function1<? super Continuation<? super Object>, ?>)this.$block$inlined, this.this$0.getCompletion());
                }
            }
        };
        this.disposeOnSelect(DelayKt.getDelay(this.getContext()).invokeOnTimeout(timeMillis, action, this.getContext()));
    }
    
    public SelectBuilderImpl(@NotNull final Continuation<? super R> uCont) {
        this.uCont = (Continuation<R>)uCont;
        this._state = SelectKt.getNOT_SELECTED();
        this._result = SelectKt.access$getUNDECIDED$p();
        this._parentHandle = null;
    }
    
    @Override
    public <P, Q> void invoke(@NotNull final SelectClause2<? super P, ? extends Q> $this$invoke, @NotNull final Function2<? super Q, ? super Continuation<? super R>, ?> block) {
        DefaultImpls.invoke((SelectBuilder<? super Object>)this, (SelectClause2<? super Object, ?>)$this$invoke, (Function2<? super Object, ? super Continuation<? super Object>, ?>)block);
    }
    
    static {
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(SelectBuilderImpl.class, Object.class, "_state");
        _result$FU = AtomicReferenceFieldUpdater.newUpdater(SelectBuilderImpl.class, Object.class, "_result");
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl$SelectOnCancelling;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobCancellingNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "job", "(Lkotlinx/coroutines/selects/SelectBuilderImpl;Lkotlinx/coroutines/Job;)V", "invoke", "", "cause", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private final class SelectOnCancelling extends JobCancellingNode<Job>
    {
        @Override
        public void invoke(@Nullable final Throwable cause) {
            if (SelectBuilderImpl.this.trySelect()) {
                SelectBuilderImpl.this.resumeSelectWithException(this.job.getCancellationException());
            }
        }
        
        public SelectOnCancelling(final Job job) {
            super(job);
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl$PairSelectOp;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;", "otherOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)V", "atomicOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicOp;", "getAtomicOp", "()Lkotlinx/coroutines/internal/AtomicOp;", "perform", "", "affected", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class PairSelectOp extends OpDescriptor
    {
        @JvmField
        @NotNull
        public final PrepareOp otherOp;
        
        @Nullable
        @Override
        public Object perform(@Nullable final Object affected) {
            if (affected == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.selects.SelectBuilderImpl<*>");
            }
            final SelectBuilderImpl impl = (SelectBuilderImpl)affected;
            this.otherOp.finishPrepare();
            final Object decision = this.otherOp.getAtomicOp().decide(null);
            final Object update = (decision == null) ? this.otherOp.desc : SelectKt.getNOT_SELECTED();
            SelectBuilderImpl._state$FU.compareAndSet(impl, this, update);
            return decision;
        }
        
        @Nullable
        @Override
        public AtomicOp<?> getAtomicOp() {
            return this.otherOp.getAtomicOp();
        }
        
        public PairSelectOp(@NotNull final PrepareOp otherOp) {
            this.otherOp = otherOp;
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0019\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001c\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0010\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0002R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl$AtomicSelectOp;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicOp;", "", "impl", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl;", "desc", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicDesc;", "(Lkotlinx/coroutines/selects/SelectBuilderImpl;Lkotlinx/coroutines/internal/AtomicDesc;)V", "opSequence", "", "getOpSequence", "()J", "complete", "", "affected", "failure", "completeSelect", "prepare", "prepareSelectOp", "toString", "", "undoPrepare", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class AtomicSelectOp extends AtomicOp<Object>
    {
        private final long opSequence;
        @JvmField
        @NotNull
        public final SelectBuilderImpl<?> impl;
        @JvmField
        @NotNull
        public final AtomicDesc desc;
        
        @Override
        public long getOpSequence() {
            return this.opSequence;
        }
        
        @Nullable
        @Override
        public Object prepare(@Nullable final Object affected) {
            if (affected == null) {
                final Object prepareSelectOp = this.prepareSelectOp();
                if (prepareSelectOp != null) {
                    final Object it = prepareSelectOp;
                    final int n = 0;
                    return it;
                }
            }
            try {
                return this.desc.prepare(this);
            }
            catch (final Throwable e) {
                if (affected == null) {
                    this.undoPrepare();
                }
                throw e;
            }
        }
        
        @Override
        public void complete(@Nullable final Object affected, @Nullable final Object failure) {
            this.completeSelect(failure);
            this.desc.complete(this, failure);
        }
        
        private final Object prepareSelectOp() {
            final SelectBuilderImpl $this$loop$iv = this.impl;
            final int $i$f$loop = 0;
            while (true) {
                final Object state = $this$loop$iv._state;
                final int n = 0;
                if (state == this) {
                    return null;
                }
                if (state instanceof OpDescriptor) {
                    ((OpDescriptor)state).perform(this.impl);
                }
                else {
                    if (state != SelectKt.getNOT_SELECTED()) {
                        return SelectKt.getALREADY_SELECTED();
                    }
                    if (SelectBuilderImpl._state$FU.compareAndSet(this.impl, SelectKt.getNOT_SELECTED(), this)) {
                        return null;
                    }
                    continue;
                }
            }
        }
        
        private final void undoPrepare() {
            SelectBuilderImpl._state$FU.compareAndSet(this.impl, this, SelectKt.getNOT_SELECTED());
        }
        
        private final void completeSelect(final Object failure) {
            final boolean selectSuccess = failure == null;
            final Object update = selectSuccess ? null : SelectKt.getNOT_SELECTED();
            if (SelectBuilderImpl._state$FU.compareAndSet(this.impl, this, update) && selectSuccess) {
                ((SelectBuilderImpl<Object>)this.impl).doAfterSelect();
            }
        }
        
        @NotNull
        @Override
        public String toString() {
            return "AtomicSelectOp(sequence=" + this.getOpSequence() + ')';
        }
        
        public AtomicSelectOp(@NotNull final SelectBuilderImpl<?> impl, @NotNull final AtomicDesc desc) {
            this.impl = impl;
            this.desc = desc;
            this.opSequence = SelectKt.access$getSelectOpSequenceNumber$p().next();
            this.desc.setAtomicOp(this);
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectBuilderImpl$DisposeNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "handle", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "(Lkotlinx/coroutines/DisposableHandle;)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class DisposeNode extends LockFreeLinkedListNode
    {
        @JvmField
        @NotNull
        public final DisposableHandle handle;
        
        public DisposeNode(@NotNull final DisposableHandle handle) {
            this.handle = handle;
        }
    }
}
