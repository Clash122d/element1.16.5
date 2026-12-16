// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.DispatchedContinuationKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ScopeCoroutine;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0015B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedCoroutine;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "", "state", "", "afterCompletion", "(Ljava/lang/Object;)V", "afterResume", "getResult", "()Ljava/lang/Object;", "", "tryResume", "()Z", "trySuspend", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine;" })
final class DispatchedCoroutine<T> extends ScopeCoroutine<T>
{
    private volatile int _decision;
    private static final AtomicIntegerFieldUpdater _decision$FU;
    
    private final boolean trySuspend() {
        final DispatchedCoroutine $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int decision = $this$loop$iv._decision;
            final int n = 0;
            switch (decision) {
                case 0: {
                    if (DispatchedCoroutine._decision$FU.compareAndSet(this, 0, 1)) {
                        return true;
                    }
                    continue;
                }
                case 2: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already suspended".toString());
                }
            }
        }
    }
    
    private final boolean tryResume() {
        final DispatchedCoroutine $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int decision = $this$loop$iv._decision;
            final int n = 0;
            switch (decision) {
                case 0: {
                    if (DispatchedCoroutine._decision$FU.compareAndSet(this, 0, 2)) {
                        return true;
                    }
                    continue;
                }
                case 1: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already resumed".toString());
                }
            }
        }
    }
    
    @Override
    protected void afterCompletion(@Nullable final Object state) {
        this.afterResume(state);
    }
    
    @Override
    protected void afterResume(@Nullable final Object state) {
        if (this.tryResume()) {
            return;
        }
        DispatchedContinuationKt.resumeCancellableWith$default(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super Object>)this.uCont), CompletionStateKt.recoverResult(state, (Continuation<? super Object>)this.uCont), null, 2, null);
    }
    
    @Nullable
    public final Object getResult() {
        if (this.trySuspend()) {
            return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        final Object state = JobSupportKt.unboxState(this.getState$kotlinx_coroutines_core());
        if (state instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally)state).cause;
        }
        return state;
    }
    
    public DispatchedCoroutine(@NotNull final CoroutineContext context, @NotNull final Continuation<? super T> uCont) {
        super(context, uCont);
        this._decision = 0;
    }
    
    static {
        _decision$FU = AtomicIntegerFieldUpdater.newUpdater(DispatchedCoroutine.class, "_decision");
    }
}
