// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00020\u0005B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u0015\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dJ\r\u0010\u001e\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u001fJ\r\u0010 \u001a\u00020\u0019H\u0010¢\u0006\u0002\b!J\u0018\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\tH\u0014J\u0015\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010'J\u0012\u0010(\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0004J\b\u0010)\u001a\u00020\u0015H\u0014J\r\u0010*\u001a\u00020\u0015H\u0000¢\u0006\u0002\b+J\u001c\u0010,\u001a\u00020\u00152\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000.\u00f8\u0001\u0000¢\u0006\u0002\u0010'JM\u0010/\u001a\u00020\u0015\"\u0004\b\u0001\u001002\u0006\u0010/\u001a\u0002012\u0006\u00102\u001a\u0002H02'\u00103\u001a#\b\u0001\u0012\u0004\u0012\u0002H0\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001704¢\u0006\u0002\b5\u00f8\u0001\u0000¢\u0006\u0002\u00106J4\u0010/\u001a\u00020\u00152\u0006\u0010/\u001a\u0002012\u001c\u00103\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001707\u00f8\u0001\u0000¢\u0006\u0002\u00108R\u0017\u0010\u000b\u001a\u00020\u0007¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0006\u001a\u00020\u00078\u0004X\u0085\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/AbstractCoroutine;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;", "parentContext", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "active", "", "(Lkotlin/coroutines/CoroutineContext;Z)V", "context", "getContext$annotations", "()V", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "getCoroutineContext", "isActive", "()Z", "afterResume", "", "state", "", "cancellationExceptionMessage", "", "handleOnCompletionException", "exception", "", "handleOnCompletionException$kotlinx_coroutines_core", "initParentJob", "initParentJob$kotlinx_coroutines_core", "nameString", "nameString$kotlinx_coroutines_core", "onCancelled", "cause", "handled", "onCompleted", "value", "(Ljava/lang/Object;)V", "onCompletionInternal", "onStart", "onStartInternal", "onStartInternal$kotlinx_coroutines_core", "resumeWith", "result", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "start", "R", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineStart;", "receiver", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineStart;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "(Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function1;)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
@InternalCoroutinesApi
public abstract class AbstractCoroutine<T> extends JobSupport implements Job, Continuation<T>, CoroutineScope
{
    @NotNull
    private final CoroutineContext context;
    @JvmField
    @NotNull
    protected final CoroutineContext parentContext;
    
    @NotNull
    @Override
    public final CoroutineContext getContext() {
        return this.context;
    }
    
    @NotNull
    @Override
    public CoroutineContext getCoroutineContext() {
        return this.context;
    }
    
    @Override
    public boolean isActive() {
        return super.isActive();
    }
    
    public final void initParentJob$kotlinx_coroutines_core() {
        this.initParentJobInternal$kotlinx_coroutines_core(this.parentContext.get((CoroutineContext.Key<Job>)Job.Key));
    }
    
    protected void onStart() {
    }
    
    @Override
    public final void onStartInternal$kotlinx_coroutines_core() {
        this.onStart();
    }
    
    protected void onCompleted(final T value) {
    }
    
    protected void onCancelled(@NotNull final Throwable cause, final boolean handled) {
    }
    
    @NotNull
    @Override
    protected String cancellationExceptionMessage() {
        return DebugStringsKt.getClassSimpleName(this) + " was cancelled";
    }
    
    @Override
    protected final void onCompletionInternal(@Nullable final Object state) {
        if (state instanceof CompletedExceptionally) {
            this.onCancelled(((CompletedExceptionally)state).cause, ((CompletedExceptionally)state).getHandled());
        }
        else {
            this.onCompleted(state);
        }
    }
    
    @Override
    public final void resumeWith(@NotNull final Object result) {
        final Object state = this.makeCompletingOnce$kotlinx_coroutines_core(CompletionStateKt.toState$default(result, null, 1, null));
        if (state == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return;
        }
        this.afterResume(state);
    }
    
    protected void afterResume(@Nullable final Object state) {
        this.afterCompletion(state);
    }
    
    @Override
    public final void handleOnCompletionException$kotlinx_coroutines_core(@NotNull final Throwable exception) {
        CoroutineExceptionHandlerKt.handleCoroutineException(this.context, exception);
    }
    
    @NotNull
    @Override
    public String nameString$kotlinx_coroutines_core() {
        final String coroutineName2 = CoroutineContextKt.getCoroutineName(this.context);
        if (coroutineName2 != null) {
            final String coroutineName = coroutineName2;
            return '\"' + coroutineName + "\":" + super.nameString$kotlinx_coroutines_core();
        }
        return super.nameString$kotlinx_coroutines_core();
    }
    
    public final void start(@NotNull final CoroutineStart start, @NotNull final Function1<? super Continuation<? super T>, ?> block) {
        this.initParentJob$kotlinx_coroutines_core();
        start.invoke((Function1<? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)this);
    }
    
    public final <R> void start(@NotNull final CoroutineStart start, final R receiver, @NotNull final Function2<? super R, ? super Continuation<? super T>, ?> block) {
        this.initParentJob$kotlinx_coroutines_core();
        start.invoke((Function2<? super R, ? super Continuation<? super Object>, ?>)block, receiver, (Continuation<? super Object>)this);
    }
    
    public AbstractCoroutine(@NotNull final CoroutineContext parentContext, final boolean active) {
        super(active);
        this.parentContext = parentContext;
        this.context = this.parentContext.plus(this);
    }
}
