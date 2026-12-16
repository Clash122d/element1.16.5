// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ResumeAwaitOnCompletion;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport;", "job", "continuation", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl;", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/CancellableContinuationImpl;)V", "invoke", "", "cause", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class ResumeAwaitOnCompletion<T> extends JobNode<JobSupport>
{
    private final CancellableContinuationImpl<T> continuation;
    
    @Override
    public void invoke(@Nullable final Throwable cause) {
        final Object state = ((JobSupport)this.job).getState$kotlinx_coroutines_core();
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (state instanceof Incomplete) {
                throw new AssertionError();
            }
        }
        if (state instanceof CompletedExceptionally) {
            final Continuation continuation = this.continuation;
            final Throwable cause2 = ((CompletedExceptionally)state).cause;
            final Continuation continuation2 = continuation;
            final Result.Companion companion = Result.Companion;
            continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(cause2)));
        }
        else {
            final Continuation continuation3 = this.continuation;
            final Object unboxState = JobSupportKt.unboxState(state);
            final Continuation continuation4 = continuation3;
            final Result.Companion companion2 = Result.Companion;
            continuation4.resumeWith(Result.constructor-impl(unboxState));
        }
    }
    
    public ResumeAwaitOnCompletion(@NotNull final JobSupport job, @NotNull final CancellableContinuationImpl<? super T> continuation) {
        super(job);
        this.continuation = (CancellableContinuationImpl<T>)continuation;
    }
}
