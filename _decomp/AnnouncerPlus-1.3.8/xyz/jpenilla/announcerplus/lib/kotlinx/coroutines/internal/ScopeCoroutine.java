// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CompletionStateKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.AbstractCoroutine;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u0004B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\u0010\tJ\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u000e\u0010\u0019\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001bR\u0019\u0010\n\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AbstractCoroutine;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/CoroutineStackFrame;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "uCont", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "isScopedCoroutine", "", "()Z", "parent", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "getParent$kotlinx_coroutines_core", "()Lkotlinx/coroutines/Job;", "afterCompletion", "", "state", "", "afterResume", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceElement;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public class ScopeCoroutine<T> extends AbstractCoroutine<T> implements CoroutineStackFrame
{
    @JvmField
    @NotNull
    public final Continuation<T> uCont;
    
    @Nullable
    @Override
    public final CoroutineStackFrame getCallerFrame() {
        Continuation<T> uCont;
        if (!((uCont = this.uCont) instanceof CoroutineStackFrame)) {
            uCont = null;
        }
        return (CoroutineStackFrame)uCont;
    }
    
    @Nullable
    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }
    
    @Override
    protected final boolean isScopedCoroutine() {
        return true;
    }
    
    @Nullable
    public final Job getParent$kotlinx_coroutines_core() {
        return this.parentContext.get((CoroutineContext.Key<Job>)Job.Key);
    }
    
    @Override
    protected void afterCompletion(@Nullable final Object state) {
        DispatchedContinuationKt.resumeCancellableWith$default(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super Object>)this.uCont), CompletionStateKt.recoverResult(state, (Continuation<? super Object>)this.uCont), null, 2, null);
    }
    
    @Override
    protected void afterResume(@Nullable final Object state) {
        this.uCont.resumeWith(CompletionStateKt.recoverResult(state, (Continuation<? super Object>)this.uCont));
    }
    
    public ScopeCoroutine(@NotNull final CoroutineContext context, @NotNull final Continuation<? super T> uCont) {
        super(context, true);
        this.uCont = (Continuation<T>)uCont;
    }
}
