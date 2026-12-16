// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J'\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\r2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0002\u0010\u000eR\u001a\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowSlot;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;", "()V", "cont", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "index", "", "allocateLocked", "", "flow", "freeLocked", "", "(Lkotlinx/coroutines/flow/SharedFlowImpl;)[Lkotlin/coroutines/Continuation;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class SharedFlowSlot extends AbstractSharedFlowSlot<SharedFlowImpl<?>>
{
    @JvmField
    public long index;
    @JvmField
    @Nullable
    public Continuation<? super Unit> cont;
    
    @Override
    public boolean allocateLocked(@NotNull final SharedFlowImpl<?> flow) {
        if (this.index >= 0L) {
            return false;
        }
        this.index = flow.updateNewCollectorIndexLocked$kotlinx_coroutines_core();
        return true;
    }
    
    @NotNull
    @Override
    public Continuation<Unit>[] freeLocked(@NotNull final SharedFlowImpl<?> flow) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.index < 0L) {
                throw new AssertionError();
            }
        }
        final long oldIndex = this.index;
        this.index = -1L;
        this.cont = null;
        return flow.updateCollectorIndexLocked$kotlinx_coroutines_core(oldIndex);
    }
    
    public SharedFlowSlot() {
        this.index = -1L;
    }
}
