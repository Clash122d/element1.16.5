// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.Future;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ConcurrentKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b \u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u0007H\u0016J\u001c\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u0010H\u0016J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\r\u0010\u0016\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0017J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\b\u001a\u00020\tH\u0016J*\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070 H\u0016J\b\u0010!\u001a\u00020\"H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ExecutorCoroutineDispatcherBase;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Delay;", "()V", "removesFutureOnCancellation", "", "cancelJobOnRejection", "", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "exception", "Ljava/util/concurrent/RejectedExecutionException;", "close", "dispatch", "block", "Ljava/lang/Runnable;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Runnable;", "equals", "other", "", "hashCode", "", "initFutureCancellation", "initFutureCancellation$kotlinx_coroutines_core", "invokeOnTimeout", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "timeMillis", "", "scheduleBlock", "Ljava/util/concurrent/ScheduledFuture;", "scheduleResumeAfterDelay", "continuation", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class ExecutorCoroutineDispatcherBase extends ExecutorCoroutineDispatcher implements Delay
{
    private boolean removesFutureOnCancellation;
    
    public final void initFutureCancellation$kotlinx_coroutines_core() {
        this.removesFutureOnCancellation = ConcurrentKt.removeFutureOnCancel(this.getExecutor());
    }
    
    @Override
    public void dispatch(@NotNull final CoroutineContext context, @NotNull final Runnable block) {
        try {
            final Executor executor = this.getExecutor();
            final TimeSource timeSource = TimeSourceKt.getTimeSource();
            Runnable wrapTask;
            if (timeSource == null || (wrapTask = timeSource.wrapTask(block)) == null) {
                wrapTask = block;
            }
            executor.execute(wrapTask);
        }
        catch (final RejectedExecutionException e) {
            final TimeSource timeSource2 = TimeSourceKt.getTimeSource();
            if (timeSource2 != null) {
                timeSource2.unTrackTask();
            }
            this.cancelJobOnRejection(context, e);
            Dispatchers.getIO().dispatch(context, block);
        }
    }
    
    @Override
    public void scheduleResumeAfterDelay(final long timeMillis, @NotNull final CancellableContinuation<? super Unit> continuation) {
        final ScheduledFuture future = this.removesFutureOnCancellation ? this.scheduleBlock(new ResumeUndispatchedRunnable(this, continuation), continuation.getContext(), timeMillis) : null;
        if (future != null) {
            JobKt.cancelFutureOnCancellation(continuation, future);
            return;
        }
        DefaultExecutor.INSTANCE.scheduleResumeAfterDelay(timeMillis, continuation);
    }
    
    @NotNull
    @Override
    public DisposableHandle invokeOnTimeout(final long timeMillis, @NotNull final Runnable block, @NotNull final CoroutineContext context) {
        final ScheduledFuture future = this.removesFutureOnCancellation ? this.scheduleBlock(block, context, timeMillis) : null;
        return (future != null) ? new DisposableFutureHandle(future) : DefaultExecutor.INSTANCE.invokeOnTimeout(timeMillis, block, context);
    }
    
    private final ScheduledFuture<?> scheduleBlock(final Runnable block, final CoroutineContext context, final long timeMillis) {
        ScheduledFuture<?> scheduledFuture;
        try {
            Executor executor;
            if (!((executor = this.getExecutor()) instanceof ScheduledExecutorService)) {
                executor = null;
            }
            final ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService)executor;
            scheduledFuture = ((scheduledExecutorService != null) ? scheduledExecutorService.schedule(block, timeMillis, TimeUnit.MILLISECONDS) : null);
        }
        catch (final RejectedExecutionException e) {
            this.cancelJobOnRejection(context, e);
            scheduledFuture = null;
        }
        return scheduledFuture;
    }
    
    private final void cancelJobOnRejection(final CoroutineContext context, final RejectedExecutionException exception) {
        JobKt.cancel(context, ExceptionsKt.CancellationException("The task was rejected", exception));
    }
    
    @Override
    public void close() {
        Executor executor;
        if (!((executor = this.getExecutor()) instanceof ExecutorService)) {
            executor = null;
        }
        final ExecutorService executorService = (ExecutorService)executor;
        if (executorService != null) {
            executorService.shutdown();
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getExecutor().toString();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ExecutorCoroutineDispatcherBase && ((ExecutorCoroutineDispatcherBase)other).getExecutor() == this.getExecutor();
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.getExecutor());
    }
    
    @Nullable
    @Override
    public Object delay(final long time, @NotNull final Continuation<? super Unit> $completion) {
        return Delay.DefaultImpls.delay(this, time, $completion);
    }
}
