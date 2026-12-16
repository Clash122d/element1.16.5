// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002R\u0014\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ChildContinuation;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobCancellingNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "parent", "child", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl;", "(Lkotlinx/coroutines/Job;Lkotlinx/coroutines/CancellableContinuationImpl;)V", "invoke", "", "cause", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ChildContinuation extends JobCancellingNode<Job>
{
    @JvmField
    @NotNull
    public final CancellableContinuationImpl<?> child;
    
    @Override
    public void invoke(@Nullable final Throwable cause) {
        this.child.parentCancelled$kotlinx_coroutines_core(this.child.getContinuationCancellationCause(this.job));
    }
    
    public ChildContinuation(@NotNull final Job parent, @NotNull final CancellableContinuationImpl<?> child) {
        super(parent);
        this.child = child;
    }
}
