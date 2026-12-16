// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling.TaskContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ThreadContextKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.DispatchedContinuation;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling.Task;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000f\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0010¢\u0006\u0002\b\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0002\b\u0014J\u001f\u0010\u0015\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u001bJ\u0006\u0010\u001c\u001a\u00020\fJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u000eH ¢\u0006\u0002\b\u001eR\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX \u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/Task;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/SchedulerTask;", "resumeMode", "", "(I)V", "delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "cancelCompletedResult", "", "takenState", "", "cause", "", "cancelCompletedResult$kotlinx_coroutines_core", "getExceptionalResult", "state", "getExceptionalResult$kotlinx_coroutines_core", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "handleFatalException", "exception", "finallyException", "handleFatalException$kotlinx_coroutines_core", "run", "takeState", "takeState$kotlinx_coroutines_core", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class DispatchedTask<T> extends Task
{
    @JvmField
    public int resumeMode;
    
    @NotNull
    public abstract Continuation<T> getDelegate$kotlinx_coroutines_core();
    
    @Nullable
    public abstract Object takeState$kotlinx_coroutines_core();
    
    public void cancelCompletedResult$kotlinx_coroutines_core(@Nullable final Object takenState, @NotNull final Throwable cause) {
    }
    
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable final Object state) {
        return (T)state;
    }
    
    @Nullable
    public Throwable getExceptionalResult$kotlinx_coroutines_core(@Nullable final Object state) {
        Object o = state;
        if (!(state instanceof CompletedExceptionally)) {
            o = null;
        }
        final CompletedExceptionally completedExceptionally = (CompletedExceptionally)o;
        return (completedExceptionally != null) ? completedExceptionally.cause : null;
    }
    
    @Override
    public final void run() {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.resumeMode == -1) {
                throw new AssertionError();
            }
        }
        final TaskContext taskContext = this.taskContext;
        Throwable fatalException = null;
        try {
            final Continuation<T> delegate$kotlinx_coroutines_core = this.getDelegate$kotlinx_coroutines_core();
            if (delegate$kotlinx_coroutines_core == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T>");
            }
            final DispatchedContinuation delegate = (DispatchedContinuation)delegate$kotlinx_coroutines_core;
            final Continuation continuation = delegate.continuation;
            final CoroutineContext context = continuation.getContext();
            final Object state = this.takeState$kotlinx_coroutines_core();
            final Object countOrElement$iv = delegate.countOrElement;
            final int $i$f$withCoroutineContext = 0;
            final Object oldValue$iv = ThreadContextKt.updateThreadContext(context, countOrElement$iv);
            try {
                final int n2 = 0;
                final Throwable exception = this.getExceptionalResult$kotlinx_coroutines_core(state);
                final Job job = (exception == null && DispatchedTaskKt.isCancellableMode(this.resumeMode)) ? context.get((CoroutineContext.Key<Job>)Job.Key) : null;
                if (job != null && !job.isActive()) {
                    final CancellationException cause = job.getCancellationException();
                    this.cancelCompletedResult$kotlinx_coroutines_core(state, cause);
                    final Continuation $this$resumeWithStackTrace$iv = continuation;
                    final int $i$f$resumeWithStackTrace = 0;
                    final Continuation continuation2 = $this$resumeWithStackTrace$iv;
                    final Result.Companion companion = Result.Companion;
                    final int $i$f$recoverStackTrace = 0;
                    continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure((!DebugKt.getRECOVER_STACK_TRACES() || !($this$resumeWithStackTrace$iv instanceof CoroutineStackFrame)) ? ((Throwable)cause) : StackTraceRecoveryKt.access$recoverFromStackFrame(cause, (CoroutineStackFrame)$this$resumeWithStackTrace$iv))));
                }
                else if (exception != null) {
                    final Continuation continuation3 = continuation;
                    final Result.Companion companion2 = Result.Companion;
                    continuation3.resumeWith(Result.constructor-impl(ResultKt.createFailure(exception)));
                }
                else {
                    final Continuation continuation4 = continuation;
                    final Object successfulResult$kotlinx_coroutines_core = this.getSuccessfulResult$kotlinx_coroutines_core(state);
                    final Continuation continuation5 = continuation4;
                    final Result.Companion companion3 = Result.Companion;
                    continuation5.resumeWith(Result.constructor-impl(successfulResult$kotlinx_coroutines_core));
                }
                final Unit instance = Unit.INSTANCE;
            }
            finally {
                ThreadContextKt.restoreThreadContext(context, oldValue$iv);
            }
        }
        catch (final Throwable e) {
            fatalException = e;
        }
        finally {
            Object o;
            try {
                final Result.Companion companion4 = Result.Companion;
                final DispatchedTask $this$runCatching = this;
                final int n3 = 0;
                taskContext.afterTask();
                o = Result.constructor-impl(Unit.INSTANCE);
            }
            catch (final Throwable exception2) {
                final Result.Companion companion5 = Result.Companion;
                o = Result.constructor-impl(ResultKt.createFailure(exception2));
            }
            final Object result = o;
            this.handleFatalException$kotlinx_coroutines_core(fatalException, Result.exceptionOrNull-impl(result));
        }
    }
    
    public final void handleFatalException$kotlinx_coroutines_core(@Nullable final Throwable exception, @Nullable final Throwable finallyException) {
        if (exception == null && finallyException == null) {
            return;
        }
        if (exception != null && finallyException != null) {
            final Throwable $this$addSuppressedThrowable$iv = exception;
            final int $i$f$addSuppressedThrowable = 0;
            ExceptionsKt__ExceptionsKt.addSuppressed($this$addSuppressedThrowable$iv, finallyException);
        }
        Throwable t;
        if ((t = exception) == null) {
            t = finallyException;
        }
        final Throwable cause = t;
        final String string = "Fatal exception in coroutines machinery for " + this + ". " + "Please read KDoc to 'handleFatalException' method and report this incident to maintainers";
        final Throwable t2 = cause;
        Intrinsics.checkNotNull(t2);
        final CoroutinesInternalError reason = new CoroutinesInternalError(string, t2);
        CoroutineExceptionHandlerKt.handleCoroutineException(this.getDelegate$kotlinx_coroutines_core().getContext(), reason);
    }
    
    public DispatchedTask(final int resumeMode) {
        this.resumeMode = resumeMode;
    }
}
