// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ResumeOnCompletion;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "job", "continuation", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)V", "invoke", "cause", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class ResumeOnCompletion extends JobNode<Job>
{
    private final Continuation<Unit> continuation;
    
    @Override
    public void invoke(@Nullable final Throwable cause) {
        final Continuation<Unit> continuation = this.continuation;
        final Unit instance = Unit.INSTANCE;
        final Continuation<Unit> continuation2 = continuation;
        final Result.Companion companion = Result.Companion;
        continuation2.resumeWith(Result.constructor-impl(instance));
    }
    
    public ResumeOnCompletion(@NotNull final Job job, @NotNull final Continuation<? super Unit> continuation) {
        super(job);
        this.continuation = (Continuation<Unit>)continuation;
    }
}
