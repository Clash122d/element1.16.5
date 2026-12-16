// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b \u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0002\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0012\u0010\u0006\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobNode;", "J", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandlerBase;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Incomplete;", "job", "(Lkotlinx/coroutines/Job;)V", "isActive", "", "()Z", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "list", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/NodeList;", "getList", "()Lkotlinx/coroutines/NodeList;", "dispose", "", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class JobNode<J extends Job> extends CompletionHandlerBase implements DisposableHandle, Incomplete
{
    @JvmField
    @NotNull
    public final J job;
    
    @Override
    public boolean isActive() {
        return true;
    }
    
    @Nullable
    @Override
    public NodeList getList() {
        return null;
    }
    
    @Override
    public void dispose() {
        final Job job = this.job;
        if (job == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobSupport");
        }
        ((JobSupport)job).removeNode$kotlinx_coroutines_core(this);
    }
    
    @NotNull
    @Override
    public String toString() {
        return DebugStringsKt.getClassSimpleName(this) + '@' + DebugStringsKt.getHexAddress(this) + "[job@" + DebugStringsKt.getHexAddress(this.job) + ']';
    }
    
    public JobNode(@NotNull final J job) {
        this.job = job;
    }
}
