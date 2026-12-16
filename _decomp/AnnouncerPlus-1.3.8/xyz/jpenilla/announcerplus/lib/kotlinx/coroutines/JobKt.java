// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import java.util.concurrent.Future;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 4, d1 = { "xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobKt__FutureKt", "xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobKt__JobKt" })
public final class JobKt
{
    public static final boolean isActive(@NotNull final CoroutineContext $this$isActive) {
        return JobKt__JobKt.isActive($this$isActive);
    }
    
    @NotNull
    public static final Job getJob(@NotNull final CoroutineContext $this$job) {
        return JobKt__JobKt.getJob($this$job);
    }
    
    @InternalCoroutinesApi
    @NotNull
    public static final DisposableHandle DisposableHandle(@NotNull final Function0<Unit> block) {
        return JobKt__JobKt.DisposableHandle(block);
    }
    
    @NotNull
    public static final CompletableJob Job(@Nullable final Job parent) {
        return JobKt__JobKt.Job(parent);
    }
    
    public static final void cancel(@NotNull final CoroutineContext $this$cancel, @Nullable final CancellationException cause) {
        JobKt__JobKt.cancel($this$cancel, cause);
    }
    
    public static final void cancel(@NotNull final Job $this$cancel, @NotNull final String message, @Nullable final Throwable cause) {
        JobKt__JobKt.cancel($this$cancel, message, cause);
    }
    
    @Nullable
    public static final Object cancelAndJoin(@NotNull final Job $this$cancelAndJoin, @NotNull final Continuation<? super Unit> $completion) {
        return JobKt__JobKt.cancelAndJoin($this$cancelAndJoin, $completion);
    }
    
    public static final void cancelChildren(@NotNull final CoroutineContext $this$cancelChildren, @Nullable final CancellationException cause) {
        JobKt__JobKt.cancelChildren($this$cancelChildren, cause);
    }
    
    public static final void cancelChildren(@NotNull final Job $this$cancelChildren, @Nullable final CancellationException cause) {
        JobKt__JobKt.cancelChildren($this$cancelChildren, cause);
    }
    
    public static final void cancelFutureOnCancellation(@NotNull final CancellableContinuation<?> $this$cancelFutureOnCancellation, @NotNull final Future<?> future) {
        JobKt__FutureKt.cancelFutureOnCancellation($this$cancelFutureOnCancellation, future);
    }
    
    @InternalCoroutinesApi
    @NotNull
    public static final DisposableHandle cancelFutureOnCompletion(@NotNull final Job $this$cancelFutureOnCompletion, @NotNull final Future<?> future) {
        return JobKt__FutureKt.cancelFutureOnCompletion($this$cancelFutureOnCompletion, future);
    }
    
    @NotNull
    public static final DisposableHandle disposeOnCompletion(@NotNull final Job $this$disposeOnCompletion, @NotNull final DisposableHandle handle) {
        return JobKt__JobKt.disposeOnCompletion($this$disposeOnCompletion, handle);
    }
    
    public static final void ensureActive(@NotNull final CoroutineContext $this$ensureActive) {
        JobKt__JobKt.ensureActive($this$ensureActive);
    }
    
    public static final void ensureActive(@NotNull final Job $this$ensureActive) {
        JobKt__JobKt.ensureActive($this$ensureActive);
    }
}
