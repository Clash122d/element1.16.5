// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.concurrency;

import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicInteger;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\b
                                                   \u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003R\u0012\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R$\u0010\b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b	\u0010
                                                   "\u0004\b\u000b\u0010\u0004¨\u0006\u0012""" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/AtomicBoolean;", "", "value_", "", "(Z)V", "atom", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/AtomicInt;", "value", "getValue", "()Z", "setValue", "boolToInt", "", "b", "compareAndSet", "expected", "new", "stately-concurrency" })
public final class AtomicBoolean
{
    @NotNull
    private final AtomicInteger atom;
    
    public AtomicBoolean(final boolean value_) {
        this.atom = new AtomicInteger(this.boolToInt(value_));
    }
    
    public final boolean getValue() {
        return AtomicIntKt.getValue(this.atom) != 0;
    }
    
    public final void setValue(final boolean value) {
        AtomicIntKt.setValue(this.atom, this.boolToInt(value));
    }
    
    public final boolean compareAndSet(final boolean expected, final boolean new) {
        return this.atom.compareAndSet(this.boolToInt(expected), this.boolToInt(new));
    }
    
    private final int boolToInt(final boolean b) {
        return b ? 1 : 0;
    }
}
