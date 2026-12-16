// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ChildHandleNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobCancellingNode;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupport;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ChildHandle;", "parent", "childJob", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ChildJob;", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/ChildJob;)V", "childCancelled", "", "cause", "", "invoke", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ChildHandleNode extends JobCancellingNode<JobSupport> implements ChildHandle
{
    @JvmField
    @NotNull
    public final ChildJob childJob;
    
    @Override
    public void invoke(@Nullable final Throwable cause) {
        this.childJob.parentCancelled((ParentJob)this.job);
    }
    
    @Override
    public boolean childCancelled(@NotNull final Throwable cause) {
        return ((JobSupport)this.job).childCancelled(cause);
    }
    
    public ChildHandleNode(@NotNull final JobSupport parent, @NotNull final ChildJob childJob) {
        super(parent);
        this.childJob = childJob;
    }
}
