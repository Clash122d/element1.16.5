// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.Boxing;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImpl;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.AbstractSharedFlowKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0013B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0086@\u00f8\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\u000b2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0002J\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowSlot;", "<init>", "()V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlowImpl;", "flow", "", "allocateLocked", "(Lkotlinx/coroutines/flow/StateFlowImpl;)Z", "", "awaitPending", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "freeLocked", "(Lkotlinx/coroutines/flow/StateFlowImpl;)[Lkotlin/coroutines/Continuation;", "makePending", "takePending", "()Z", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;" })
final class StateFlowSlot extends AbstractSharedFlowSlot<StateFlowImpl<?>>
{
    volatile Object _state;
    static final AtomicReferenceFieldUpdater _state$FU;
    
    @Override
    public boolean allocateLocked(@NotNull final StateFlowImpl<?> flow) {
        if (this._state != null) {
            return false;
        }
        this._state = StateFlowKt.access$getNONE$p();
        return true;
    }
    
    @NotNull
    @Override
    public Continuation<Unit>[] freeLocked(@NotNull final StateFlowImpl<?> flow) {
        this._state = null;
        return AbstractSharedFlowKt.EMPTY_RESUMES;
    }
    
    public final void makePending() {
        final StateFlowSlot $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            if (state == null) {
                return;
            }
            if (state == StateFlowKt.access$getPENDING$p()) {
                return;
            }
            if (state == StateFlowKt.access$getNONE$p()) {
                if (StateFlowSlot._state$FU.compareAndSet(this, state, StateFlowKt.access$getPENDING$p())) {
                    return;
                }
                continue;
            }
            else {
                if (StateFlowSlot._state$FU.compareAndSet(this, state, StateFlowKt.access$getNONE$p())) {
                    final Continuation continuation = (Continuation)state;
                    final Unit instance = Unit.INSTANCE;
                    final Continuation continuation2 = continuation;
                    final Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.constructor-impl(instance));
                    return;
                }
                continue;
            }
        }
    }
    
    public final boolean takePending() {
        final Symbol andSet = StateFlowSlot._state$FU.getAndSet(this, StateFlowKt.access$getNONE$p());
        Intrinsics.checkNotNull(andSet);
        final Object state = andSet;
        final int n = 0;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (state instanceof CancellableContinuationImpl) {
                throw new AssertionError();
            }
        }
        return state == StateFlowKt.access$getPENDING$p();
    }
    
    @Nullable
    public final Object awaitPending(@NotNull final Continuation<? super Unit> $completion) {
        final int $i$f$suspendCancellableCoroutine = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n3 = 0;
            if (!Boxing.boxBoolean(!(this._state instanceof CancellableContinuationImpl))) {
                throw new AssertionError();
            }
        }
        if (!StateFlowSlot._state$FU.compareAndSet(this, StateFlowKt.access$getNONE$p(), cont)) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n4 = 0;
                if (!Boxing.boxBoolean(this._state == StateFlowKt.access$getPENDING$p())) {
                    throw new AssertionError();
                }
            }
            final Continuation continuation = cont;
            final Unit instance = Unit.INSTANCE;
            final Continuation continuation2 = continuation;
            final Result.Companion companion = Result.Companion;
            continuation2.resumeWith(Result.constructor-impl(instance));
        }
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    public StateFlowSlot() {
        this._state = null;
    }
    
    static {
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(StateFlowSlot.class, Object.class, "_state");
    }
}
