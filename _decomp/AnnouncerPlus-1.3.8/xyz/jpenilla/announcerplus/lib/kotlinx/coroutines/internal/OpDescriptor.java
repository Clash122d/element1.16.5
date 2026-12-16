// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugStringsKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0000J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H&J\b\u0010\f\u001a\u00020\rH\u0016R\u0018\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;", "", "()V", "atomicOp", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicOp;", "getAtomicOp", "()Lkotlinx/coroutines/internal/AtomicOp;", "isEarlierThan", "", "that", "perform", "affected", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class OpDescriptor
{
    @Nullable
    public abstract Object perform(@Nullable final Object p0);
    
    @Nullable
    public abstract AtomicOp<?> getAtomicOp();
    
    @NotNull
    @Override
    public String toString() {
        return DebugStringsKt.getClassSimpleName(this) + '@' + DebugStringsKt.getHexAddress(this);
    }
    
    public final boolean isEarlierThan(@NotNull final OpDescriptor that) {
        final AtomicOp<?> atomicOp = this.getAtomicOp();
        if (atomicOp == null) {
            return false;
        }
        final AtomicOp thisOp = atomicOp;
        final AtomicOp<?> atomicOp2 = that.getAtomicOp();
        if (atomicOp2 != null) {
            final AtomicOp thatOp = atomicOp2;
            return thisOp.getOpSequence() < thatOp.getOpSequence();
        }
        return false;
    }
}
