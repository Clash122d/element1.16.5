// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.ExperimentalStdlibApi;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.AbstractCoroutineContextKey;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.DispatchedContinuation;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.ContinuationInterceptor;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.AbstractCoroutineContextElement;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nH&J\u001c\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0017J \u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\r\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\rJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0011\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000H\u0087\u0002J\u0014\u0010\u0014\u001a\u00020\u00052\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\rH\u0017J\b\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0018" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/AbstractCoroutineContextElement;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/ContinuationInterceptor;", "()V", "dispatch", "", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Runnable;", "dispatchYield", "interceptContinuation", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "T", "continuation", "isDispatchNeeded", "", "plus", "other", "releaseInterceptedContinuation", "toString", "", "Key", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class CoroutineDispatcher extends AbstractCoroutineContextElement implements ContinuationInterceptor
{
    public static final Key Key;
    
    public boolean isDispatchNeeded(@NotNull final CoroutineContext context) {
        return true;
    }
    
    public abstract void dispatch(@NotNull final CoroutineContext p0, @NotNull final Runnable p1);
    
    @InternalCoroutinesApi
    public void dispatchYield(@NotNull final CoroutineContext context, @NotNull final Runnable block) {
        this.dispatch(context, block);
    }
    
    @NotNull
    @Override
    public final <T> Continuation<T> interceptContinuation(@NotNull final Continuation<? super T> continuation) {
        return new DispatchedContinuation<T>(this, continuation);
    }
    
    @InternalCoroutinesApi
    @Override
    public void releaseInterceptedContinuation(@NotNull final Continuation<?> continuation) {
        if (continuation == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        }
        final CancellableContinuationImpl reusableCancellableContinuation = ((DispatchedContinuation)continuation).getReusableCancellableContinuation();
        if (reusableCancellableContinuation != null) {
            reusableCancellableContinuation.detachChild$kotlinx_coroutines_core();
        }
    }
    
    @Deprecated(message = "Operator '+' on two CoroutineDispatcher objects is meaningless. CoroutineDispatcher is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The dispatcher to the right of `+` just replaces the dispatcher to the left.", level = DeprecationLevel.ERROR)
    @NotNull
    @java.lang.Deprecated
    public final CoroutineDispatcher plus(@NotNull final CoroutineDispatcher other) {
        return other;
    }
    
    @NotNull
    @Override
    public String toString() {
        return DebugStringsKt.getClassSimpleName(this) + '@' + DebugStringsKt.getHexAddress(this);
    }
    
    public CoroutineDispatcher() {
        super(ContinuationInterceptor.Key);
    }
    
    static {
        Key = new Key(null);
    }
    
    @Nullable
    @Override
    public <E extends Element> E get(@NotNull final CoroutineContext.Key<E> key) {
        return ContinuationInterceptor.DefaultImpls.get(this, key);
    }
    
    @NotNull
    @Override
    public CoroutineContext minusKey(@NotNull final CoroutineContext.Key<?> key) {
        return ContinuationInterceptor.DefaultImpls.minusKey(this, key);
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher$Key;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/AbstractCoroutineContextKey;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/ContinuationInterceptor;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;", "()V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    @ExperimentalStdlibApi
    public static final class Key extends AbstractCoroutineContextKey<ContinuationInterceptor, CoroutineDispatcher>
    {
        private Key() {
            super(ContinuationInterceptor.Key, CoroutineDispatcher$Key$1.INSTANCE);
        }
    }
}
