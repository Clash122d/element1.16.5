// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugStringsKt;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CompletedWithCancellation;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImpl;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineDispatcher;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DispatchedTask;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000O2\u00060>j\u0002`?2\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000f\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020!2\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\u0013¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b$\u0010%JH\u0010,\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2%\b\b\u0010+\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010(H\u0086\b\u00f8\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020!2\b\u0010.\u001a\u0004\u0018\u00010\bH\u0086\b¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0086\b\u00f8\u0001\u0000¢\u0006\u0004\b1\u00102J \u00103\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0016\u00f8\u0001\u0000¢\u0006\u0004\b3\u00102J\u0011\u00106\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b4\u00105J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109R\u001e\u0010:\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b:\u0010;\u0012\u0004\b<\u0010=R$\u0010@\u001a\n\u0018\u00010>j\u0004\u0018\u0001`?8\u0016@\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0016\u0010\u0017\u001a\u00020\u00168\u0016@\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0016\u0010G\u001a\u00020\b8\u0000@\u0001X\u0081\u0004¢\u0006\u0006\n\u0004\bG\u0010;R\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048P@\u0010X\u0090\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010KR\u0019\u0010M\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00138F@\u0006¢\u0006\u0006\u001a\u0004\bL\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006N" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "continuation", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/coroutines/Continuation;)V", "", "takenState", "", "cause", "", "cancelCompletedResult$kotlinx_coroutines_core", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancelCompletedResult", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "checkPostponedCancellation", "(Lkotlinx/coroutines/CancellableContinuation;)Ljava/lang/Throwable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl;", "claimReusableCancellableContinuation", "()Lkotlinx/coroutines/CancellableContinuationImpl;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "context", "value", "dispatchYield$kotlinx_coroutines_core", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "dispatchYield", "Ljava/lang/StackTraceElement;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "requester", "", "isReusable", "(Lkotlinx/coroutines/CancellableContinuationImpl;)Z", "postponeCancellation", "(Ljava/lang/Throwable;)Z", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "result", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "onCancellation", "resumeCancellableWith", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "state", "resumeCancelled", "(Ljava/lang/Object;)Z", "resumeUndispatchedWith", "(Ljava/lang/Object;)V", "resumeWith", "takeState$kotlinx_coroutines_core", "()Ljava/lang/Object;", "takeState", "", "toString", "()Ljava/lang/String;", "_state", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "()V", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/CoroutineStackFrame;", "callerFrame", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "countOrElement", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "delegate", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;", "getReusableCancellableContinuation", "reusableCancellableContinuation", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;" })
public final class DispatchedContinuation<T> extends DispatchedTask<T> implements CoroutineStackFrame, Continuation<T>
{
    @JvmField
    @Nullable
    public Object _state;
    @Nullable
    private final CoroutineStackFrame callerFrame;
    @JvmField
    @NotNull
    public final Object countOrElement;
    private volatile Object _reusableCancellableContinuation;
    private static final AtomicReferenceFieldUpdater _reusableCancellableContinuation$FU;
    @JvmField
    @NotNull
    public final CoroutineDispatcher dispatcher;
    @JvmField
    @NotNull
    public final Continuation<T> continuation;
    
    @Nullable
    @Override
    public CoroutineStackFrame getCallerFrame() {
        return this.callerFrame;
    }
    
    @Nullable
    @Override
    public StackTraceElement getStackTraceElement() {
        return null;
    }
    
    @Nullable
    public final CancellableContinuationImpl<?> getReusableCancellableContinuation() {
        Object reusableCancellableContinuation;
        if (!((reusableCancellableContinuation = this._reusableCancellableContinuation) instanceof CancellableContinuationImpl)) {
            reusableCancellableContinuation = null;
        }
        return (CancellableContinuationImpl<?>)reusableCancellableContinuation;
    }
    
    public final boolean isReusable(@NotNull final CancellableContinuationImpl<?> requester) {
        final Object reusableCancellableContinuation = this._reusableCancellableContinuation;
        if (reusableCancellableContinuation != null) {
            final Object value = reusableCancellableContinuation;
            return !(value instanceof CancellableContinuationImpl) || value == requester;
        }
        return false;
    }
    
    @Nullable
    public final CancellableContinuationImpl<T> claimReusableCancellableContinuation() {
        final DispatchedContinuation $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._reusableCancellableContinuation;
            final int n = 0;
            if (state == null) {
                this._reusableCancellableContinuation = DispatchedContinuationKt.REUSABLE_CLAIMED;
                return null;
            }
            if (!(state instanceof CancellableContinuationImpl)) {
                throw new IllegalStateException(("Inconsistent state " + state).toString());
            }
            if (DispatchedContinuation._reusableCancellableContinuation$FU.compareAndSet(this, state, DispatchedContinuationKt.REUSABLE_CLAIMED)) {
                return (CancellableContinuationImpl)state;
            }
        }
    }
    
    @Nullable
    public final Throwable checkPostponedCancellation(@NotNull final CancellableContinuation<?> continuation) {
        final DispatchedContinuation $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._reusableCancellableContinuation;
            final int n = 0;
            if (state == DispatchedContinuationKt.REUSABLE_CLAIMED) {
                if (DispatchedContinuation._reusableCancellableContinuation$FU.compareAndSet(this, DispatchedContinuationKt.REUSABLE_CLAIMED, continuation)) {
                    return null;
                }
                continue;
            }
            else {
                if (state == null) {
                    return null;
                }
                if (!(state instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + state).toString());
                }
                if (!DispatchedContinuation._reusableCancellableContinuation$FU.compareAndSet(this, state, null)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                return (Throwable)state;
            }
        }
    }
    
    public final boolean postponeCancellation(@NotNull final Throwable cause) {
        final DispatchedContinuation $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._reusableCancellableContinuation;
            final int n = 0;
            final Object first = state;
            if (Intrinsics.areEqual(first, DispatchedContinuationKt.REUSABLE_CLAIMED)) {
                if (DispatchedContinuation._reusableCancellableContinuation$FU.compareAndSet(this, DispatchedContinuationKt.REUSABLE_CLAIMED, cause)) {
                    return true;
                }
                continue;
            }
            else {
                if (first instanceof Throwable) {
                    return true;
                }
                if (DispatchedContinuation._reusableCancellableContinuation$FU.compareAndSet(this, state, null)) {
                    return false;
                }
                continue;
            }
        }
    }
    
    @Nullable
    @Override
    public Object takeState$kotlinx_coroutines_core() {
        final Object state = this._state;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (state == DispatchedContinuationKt.access$getUNDEFINED$p()) {
                throw new AssertionError();
            }
        }
        this._state = DispatchedContinuationKt.access$getUNDEFINED$p();
        return state;
    }
    
    @NotNull
    @Override
    public Continuation<T> getDelegate$kotlinx_coroutines_core() {
        return this;
    }
    
    @Override
    public void resumeWith(@NotNull final Object result) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.continuation:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //     4: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //     9: astore_2        /* context */
        //    10: aload_1         /* result */
        //    11: aconst_null    
        //    12: iconst_1       
        //    13: aconst_null    
        //    14: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionStateKt.toState$default:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Object;
        //    17: astore_3        /* state */
        //    18: aload_0         /* this */
        //    19: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.dispatcher:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;
        //    22: aload_2         /* context */
        //    23: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher.isDispatchNeeded:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;)Z
        //    26: ifeq            54
        //    29: aload_0         /* this */
        //    30: aload_3         /* state */
        //    31: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation._state:Ljava/lang/Object;
        //    34: aload_0         /* this */
        //    35: iconst_0       
        //    36: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.resumeMode:I
        //    39: aload_0         /* this */
        //    40: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.dispatcher:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;
        //    43: aload_2         /* context */
        //    44: aload_0         /* this */
        //    45: checkcast       Ljava/lang/Runnable;
        //    48: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher.dispatch:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
        //    51: goto            279
        //    54: aload_0         /* this */
        //    55: astore          4
        //    57: iconst_0       
        //    58: istore          mode$iv
        //    60: iconst_0       
        //    61: istore          doYield$iv
        //    63: iconst_0       
        //    64: istore          $i$f$executeUnconfined
        //    66: iconst_0       
        //    67: istore          8
        //    69: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    72: ifeq            93
        //    75: iconst_0       
        //    76: istore          $i$a$-assert-DispatchedContinuationKt$executeUnconfined$1$iv
        //    78: iconst_1       
        //    79: ifne            93
        //    82: new             Ljava/lang/AssertionError;
        //    85: dup            
        //    86: invokespecial   java/lang/AssertionError.<init>:()V
        //    89: checkcast       Ljava/lang/Throwable;
        //    92: athrow         
        //    93: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop;
        //    96: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop;
        //    99: astore          eventLoop$iv
        //   101: nop            
        //   102: aload           eventLoop$iv
        //   104: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.isUnconfinedLoopActive:()Z
        //   107: ifeq            136
        //   110: aload           $this$executeUnconfined$iv
        //   112: aload_3         /* state */
        //   113: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation._state:Ljava/lang/Object;
        //   116: aload           $this$executeUnconfined$iv
        //   118: iload           mode$iv
        //   120: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.resumeMode:I
        //   123: aload           eventLoop$iv
        //   125: aload           $this$executeUnconfined$iv
        //   127: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;
        //   130: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.dispatchUnconfined:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;)V
        //   133: goto            279
        //   136: aload           $this$executeUnconfined$iv
        //   138: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;
        //   141: astore          $this$runUnconfinedEventLoop$iv$iv
        //   143: iconst_0       
        //   144: istore          $i$f$runUnconfinedEventLoop
        //   146: aload           eventLoop$iv
        //   148: iconst_1       
        //   149: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.incrementUseCount:(Z)V
        //   152: nop            
        //   153: iconst_0       
        //   154: istore          $i$a$-executeUnconfined-DispatchedContinuation$resumeWith$1
        //   156: aload_0         /* this */
        //   157: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //   160: astore          12
        //   162: aload_0         /* this */
        //   163: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //   166: astore          countOrElement$iv
        //   168: iconst_0       
        //   169: istore          $i$f$withCoroutineContext
        //   171: aload           context$iv
        //   173: aload           countOrElement$iv
        //   175: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   178: astore          oldValue$iv
        //   180: nop            
        //   181: iconst_0       
        //   182: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeWith$1$1
        //   184: aload_0         /* this */
        //   185: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.continuation:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   188: aload_1         /* result */
        //   189: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   194: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   197: astore          16
        //   199: aload           context$iv
        //   201: aload           oldValue$iv
        //   203: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   206: goto            221
        //   209: astore          16
        //   211: aload           context$iv
        //   213: aload           oldValue$iv
        //   215: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   218: aload           16
        //   220: athrow         
        //   221: nop            
        //   222: nop            
        //   223: aload           eventLoop$iv
        //   225: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.processUnconfinedEvent:()Z
        //   228: ifne            234
        //   231: goto            237
        //   234: goto            222
        //   237: aload           eventLoop$iv
        //   239: iconst_1       
        //   240: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   243: goto            276
        //   246: astore          e$iv$iv
        //   248: aload           $this$runUnconfinedEventLoop$iv$iv
        //   250: aload           e$iv$iv
        //   252: aconst_null    
        //   253: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask.handleFatalException$kotlinx_coroutines_core:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   256: aload           eventLoop$iv
        //   258: iconst_1       
        //   259: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   262: goto            276
        //   265: astore          17
        //   267: aload           eventLoop$iv
        //   269: iconst_1       
        //   270: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   273: aload           17
        //   275: athrow         
        //   276: nop            
        //   277: nop            
        //   278: nop            
        //   279: return         
        //    StackMapTable: 00 0C FD 00 36 07 00 DF 07 00 71 FF 00 26 00 09 07 00 02 07 00 71 07 00 DF 07 00 71 07 00 02 01 01 01 01 00 00 FF 00 2A 00 09 07 00 02 07 00 71 07 00 DF 07 00 71 07 00 02 01 01 01 07 00 EB 00 00 FF 00 48 00 10 07 00 02 07 00 71 07 00 DF 07 00 71 07 00 02 01 01 01 07 00 EB 07 00 05 01 01 07 00 DF 07 00 71 01 07 00 71 00 01 07 00 99 FC 00 0B 07 01 03 00 0B 02 FF 00 08 00 0B 07 00 02 07 00 71 07 00 DF 07 00 71 07 00 02 01 01 01 07 00 EB 07 00 05 01 00 01 07 00 99 52 07 00 99 0A FF 00 02 00 04 07 00 02 07 00 71 07 00 DF 07 00 71 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  180    199    209    221    Any
        //  209    211    209    221    Any
        //  152    237    246    265    Ljava/lang/Throwable;
        //  152    237    265    276    Any
        //  246    256    265    276    Any
        //  265    267    265    276    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void resumeCancellableWith(@NotNull final Object result, @Nullable final Function1<? super Throwable, Unit> onCancellation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_3        /* $i$f$resumeCancellableWith */
        //     3: aload_1         /* result */
        //     4: aload_2         /* onCancellation */
        //     5: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionStateKt.toState:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //     8: astore          state
        //    10: aload_0         /* this */
        //    11: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.dispatcher:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;
        //    14: aload_0         /* this */
        //    15: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher.isDispatchNeeded:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;)Z
        //    21: ifeq            53
        //    24: aload_0         /* this */
        //    25: aload           state
        //    27: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation._state:Ljava/lang/Object;
        //    30: aload_0         /* this */
        //    31: iconst_1       
        //    32: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.resumeMode:I
        //    35: aload_0         /* this */
        //    36: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.dispatcher:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;
        //    39: aload_0         /* this */
        //    40: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //    43: aload_0         /* this */
        //    44: checkcast       Ljava/lang/Runnable;
        //    47: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher.dispatch:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
        //    50: goto            441
        //    53: aload_0         /* this */
        //    54: astore          5
        //    56: iconst_1       
        //    57: istore          mode$iv
        //    59: iconst_0       
        //    60: istore          doYield$iv
        //    62: iconst_0       
        //    63: istore          $i$f$executeUnconfined
        //    65: iconst_0       
        //    66: istore          9
        //    68: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    71: ifeq            92
        //    74: iconst_0       
        //    75: istore          $i$a$-assert-DispatchedContinuationKt$executeUnconfined$1$iv
        //    77: iconst_1       
        //    78: ifne            92
        //    81: new             Ljava/lang/AssertionError;
        //    84: dup            
        //    85: invokespecial   java/lang/AssertionError.<init>:()V
        //    88: checkcast       Ljava/lang/Throwable;
        //    91: athrow         
        //    92: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop;
        //    95: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop;
        //    98: astore          eventLoop$iv
        //   100: nop            
        //   101: aload           eventLoop$iv
        //   103: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.isUnconfinedLoopActive:()Z
        //   106: ifeq            136
        //   109: aload           $this$executeUnconfined$iv
        //   111: aload           state
        //   113: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation._state:Ljava/lang/Object;
        //   116: aload           $this$executeUnconfined$iv
        //   118: iload           mode$iv
        //   120: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.resumeMode:I
        //   123: aload           eventLoop$iv
        //   125: aload           $this$executeUnconfined$iv
        //   127: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;
        //   130: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.dispatchUnconfined:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;)V
        //   133: goto            441
        //   136: aload           $this$executeUnconfined$iv
        //   138: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;
        //   141: astore          $this$runUnconfinedEventLoop$iv$iv
        //   143: iconst_0       
        //   144: istore          $i$f$runUnconfinedEventLoop
        //   146: aload           eventLoop$iv
        //   148: iconst_1       
        //   149: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.incrementUseCount:(Z)V
        //   152: nop            
        //   153: iconst_0       
        //   154: istore          $i$a$-executeUnconfined-DispatchedContinuation$resumeCancellableWith$1
        //   156: aload_0         /* this */
        //   157: astore          13
        //   159: aload           state
        //   161: astore          state$iv
        //   163: iconst_0       
        //   164: istore          $i$f$resumeCancelled
        //   166: aload           this_$iv
        //   168: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //   171: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job.Key:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job$Key;
        //   174: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;
        //   177: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Element;
        //   182: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;
        //   185: astore          job$iv
        //   187: aload           job$iv
        //   189: ifnull          260
        //   192: aload           job$iv
        //   194: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job.isActive:()Z
        //   199: ifne            260
        //   202: aload           job$iv
        //   204: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job.getCancellationException:()Ljava/util/concurrent/CancellationException;
        //   209: astore          cause$iv
        //   211: aload           this_$iv
        //   213: aload           state$iv
        //   215: aload           cause$iv
        //   217: checkcast       Ljava/lang/Throwable;
        //   220: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.cancelCompletedResult$kotlinx_coroutines_core:(Ljava/lang/Object;Ljava/lang/Throwable;)V
        //   223: aload           this_$iv
        //   225: astore          18
        //   227: iconst_0       
        //   228: istore          19
        //   230: aload           18
        //   232: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   235: astore          20
        //   237: iconst_0       
        //   238: istore          21
        //   240: aload           cause$iv
        //   242: checkcast       Ljava/lang/Throwable;
        //   245: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   248: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   251: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   256: iconst_1       
        //   257: goto            261
        //   260: iconst_0       
        //   261: ifne            359
        //   264: aload_0         /* this */
        //   265: astore          13
        //   267: aload_1         /* result */
        //   268: astore          result$iv
        //   270: iconst_0       
        //   271: istore          $i$f$resumeUndispatchedWith
        //   273: aload           this_$iv
        //   275: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //   278: astore          16
        //   280: aload           this_$iv
        //   282: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //   285: astore          countOrElement$iv$iv
        //   287: iconst_0       
        //   288: istore          $i$f$withCoroutineContext
        //   290: aload           context$iv$iv
        //   292: aload           countOrElement$iv$iv
        //   294: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   297: astore          oldValue$iv$iv
        //   299: nop            
        //   300: iconst_0       
        //   301: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatchedWith$1$iv
        //   303: aload           this_$iv
        //   305: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.continuation:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   308: aload           result$iv
        //   310: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   315: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   318: astore          21
        //   320: iconst_1       
        //   321: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   324: aload           context$iv$iv
        //   326: aload           oldValue$iv$iv
        //   328: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   331: iconst_1       
        //   332: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   335: goto            358
        //   338: astore          21
        //   340: iconst_1       
        //   341: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   344: aload           context$iv$iv
        //   346: aload           oldValue$iv$iv
        //   348: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   351: iconst_1       
        //   352: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   355: aload           21
        //   357: athrow         
        //   358: nop            
        //   359: nop            
        //   360: nop            
        //   361: aload           eventLoop$iv
        //   363: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.processUnconfinedEvent:()Z
        //   366: ifne            372
        //   369: goto            375
        //   372: goto            360
        //   375: iconst_1       
        //   376: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   379: aload           eventLoop$iv
        //   381: iconst_1       
        //   382: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   385: iconst_1       
        //   386: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   389: goto            438
        //   392: astore          e$iv$iv
        //   394: aload           $this$runUnconfinedEventLoop$iv$iv
        //   396: aload           e$iv$iv
        //   398: aconst_null    
        //   399: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask.handleFatalException$kotlinx_coroutines_core:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   402: iconst_1       
        //   403: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   406: aload           eventLoop$iv
        //   408: iconst_1       
        //   409: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   412: iconst_1       
        //   413: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   416: goto            438
        //   419: astore          22
        //   421: iconst_1       
        //   422: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   425: aload           eventLoop$iv
        //   427: iconst_1       
        //   428: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   431: iconst_1       
        //   432: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   435: aload           22
        //   437: athrow         
        //   438: nop            
        //   439: nop            
        //   440: nop            
        //   441: return         
        //    Signature:
        //  (Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;>;)V
        //    StackMapTable: 00 0F FD 00 35 01 07 00 71 FF 00 26 00 0A 07 00 02 07 00 71 07 01 2D 01 07 00 71 07 00 02 01 01 01 01 00 00 FF 00 2B 00 0A 07 00 02 07 00 71 07 01 2D 01 07 00 71 07 00 02 01 01 01 07 00 EB 00 00 FF 00 7B 00 11 07 00 02 07 00 71 07 01 2D 01 07 00 71 07 00 02 01 01 01 07 00 EB 07 00 05 01 01 07 00 02 07 00 71 01 07 01 2F 00 00 40 01 FF 00 4C 00 14 07 00 02 07 00 71 07 01 2D 01 07 00 71 07 00 02 01 01 01 07 00 EB 07 00 05 01 01 07 00 02 07 00 71 01 07 00 DF 07 00 71 01 07 00 71 00 01 07 00 99 FD 00 13 01 07 01 03 FF 00 00 00 11 07 00 02 07 00 71 07 01 2D 01 07 00 71 07 00 02 01 01 01 07 00 EB 07 00 05 01 01 07 00 02 07 00 71 01 07 00 DF 00 00 00 0B 02 FF 00 10 00 0C 07 00 02 07 00 71 07 01 2D 01 07 00 71 07 00 02 01 01 01 07 00 EB 07 00 05 01 00 01 07 00 99 5A 07 00 99 12 FF 00 02 00 05 07 00 02 07 00 71 07 01 2D 01 07 00 71 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  299    320    338    358    Any
        //  338    340    338    358    Any
        //  152    375    392    419    Ljava/lang/Throwable;
        //  152    375    419    438    Any
        //  392    402    419    438    Any
        //  419    421    419    438    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void cancelCompletedResult$kotlinx_coroutines_core(@Nullable final Object takenState, @NotNull final Throwable cause) {
        if (takenState instanceof CompletedWithCancellation) {
            ((CompletedWithCancellation)takenState).onCancellation.invoke(cause);
        }
    }
    
    public final boolean resumeCancelled(@Nullable final Object state) {
        final int $i$f$resumeCancelled = 0;
        final Job job = this.getContext().get((CoroutineContext.Key<Job>)Job.Key);
        if (job != null && !job.isActive()) {
            final CancellationException cause = job.getCancellationException();
            this.cancelCompletedResult$kotlinx_coroutines_core(state, cause);
            final Result.Companion companion = Result.Companion;
            this.resumeWith(Result.constructor-impl(ResultKt.createFailure(cause)));
            return true;
        }
        return false;
    }
    
    public final void resumeUndispatchedWith(@NotNull final Object result) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$resumeUndispatchedWith */
        //     3: aload_0         /* this */
        //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //     7: astore_3       
        //     8: aload_0         /* this */
        //     9: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //    12: astore          countOrElement$iv
        //    14: iconst_0       
        //    15: istore          $i$f$withCoroutineContext
        //    17: aload_3         /* context$iv */
        //    18: aload           countOrElement$iv
        //    20: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //    23: astore          oldValue$iv
        //    25: nop            
        //    26: iconst_0       
        //    27: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatchedWith$1
        //    29: aload_0         /* this */
        //    30: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.continuation:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    33: aload_1         /* result */
        //    34: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //    39: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //    42: astore          8
        //    44: iconst_1       
        //    45: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    48: aload_3         /* context$iv */
        //    49: aload           oldValue$iv
        //    51: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //    54: iconst_1       
        //    55: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    58: goto            80
        //    61: astore          8
        //    63: iconst_1       
        //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    67: aload_3         /* context$iv */
        //    68: aload           oldValue$iv
        //    70: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //    73: iconst_1       
        //    74: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    77: aload           8
        //    79: athrow         
        //    80: return         
        //    StackMapTable: 00 02 FF 00 3D 00 07 07 00 02 07 00 71 01 07 00 DF 07 00 71 01 07 00 71 00 01 07 00 99 FD 00 12 01 07 01 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  25     44     61     80     Any
        //  61     63     61     80     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void dispatchYield$kotlinx_coroutines_core(@NotNull final CoroutineContext context, final T value) {
        this._state = value;
        this.resumeMode = 1;
        this.dispatcher.dispatchYield(context, this);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + DebugStringsKt.toDebugString(this.continuation) + ']';
    }
    
    public DispatchedContinuation(@NotNull final CoroutineDispatcher dispatcher, @NotNull final Continuation<? super T> continuation) {
        super(-1);
        this.dispatcher = dispatcher;
        this.continuation = (Continuation<T>)continuation;
        this._state = DispatchedContinuationKt.access$getUNDEFINED$p();
        Continuation<T> continuation2;
        if (!((continuation2 = this.continuation) instanceof CoroutineStackFrame)) {
            continuation2 = null;
        }
        this.callerFrame = (CoroutineStackFrame)continuation2;
        this.countOrElement = ThreadContextKt.threadContextElements(this.getContext());
        this._reusableCancellableContinuation = null;
    }
    
    @NotNull
    @Override
    public CoroutineContext getContext() {
        return this.continuation.getContext();
    }
    
    static {
        _reusableCancellableContinuation$FU = AtomicReferenceFieldUpdater.newUpdater(DispatchedContinuation.class, Object.class, "_reusableCancellableContinuation");
    }
}
