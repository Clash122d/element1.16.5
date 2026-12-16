// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u000e\u0010\fR\u001a\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00008V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u00058F@\u0006¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0016\u001a\u00020\u00158F@\u0006¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/AtomicOp;", "T", "<init>", "()V", "affected", "", "failure", "", "complete", "(Ljava/lang/Object;Ljava/lang/Object;)V", "decision", "decide", "(Ljava/lang/Object;)Ljava/lang/Object;", "perform", "prepare", "getAtomicOp", "()Lkotlinx/coroutines/internal/AtomicOp;", "atomicOp", "getConsensus", "()Ljava/lang/Object;", "consensus", "", "isDecided", "()Z", "", "getOpSequence", "()J", "opSequence", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OpDescriptor;" })
@InternalCoroutinesApi
public abstract class AtomicOp<T> extends OpDescriptor
{
    private volatile Object _consensus;
    private static final AtomicReferenceFieldUpdater _consensus$FU;
    
    @Nullable
    public final Object getConsensus() {
        return this._consensus;
    }
    
    public final boolean isDecided() {
        return this._consensus != AtomicKt.NO_DECISION;
    }
    
    public long getOpSequence() {
        return 0L;
    }
    
    @NotNull
    @Override
    public AtomicOp<?> getAtomicOp() {
        return this;
    }
    
    @Nullable
    public final Object decide(@Nullable final Object decision) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (decision == AtomicKt.NO_DECISION) {
                throw new AssertionError();
            }
        }
        final Object current = this._consensus;
        if (current != AtomicKt.NO_DECISION) {
            return current;
        }
        if (AtomicOp._consensus$FU.compareAndSet(this, AtomicKt.NO_DECISION, decision)) {
            return decision;
        }
        return this._consensus;
    }
    
    @Nullable
    public abstract Object prepare(final T p0);
    
    public abstract void complete(final T p0, @Nullable final Object p1);
    
    @Nullable
    @Override
    public final Object perform(@Nullable final Object affected) {
        Object decision = this._consensus;
        if (decision == AtomicKt.NO_DECISION) {
            decision = this.decide(this.prepare(affected));
        }
        this.complete(affected, decision);
        return decision;
    }
    
    public AtomicOp() {
        this._consensus = AtomicKt.NO_DECISION;
    }
    
    static {
        _consensus$FU = AtomicReferenceFieldUpdater.newUpdater(AtomicOp.class, Object.class, "_consensus");
    }
}
