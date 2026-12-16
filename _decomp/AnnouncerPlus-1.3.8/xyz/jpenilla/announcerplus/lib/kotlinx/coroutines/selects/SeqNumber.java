// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\b\u0000\u0018\u00002\u00020\u0007B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\r\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SeqNumber;", "<init>", "()V", "", "next", "()J", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "" })
public final class SeqNumber
{
    private volatile long number;
    private static final AtomicLongFieldUpdater number$FU;
    
    public final long next() {
        return SeqNumber.number$FU.incrementAndGet(this);
    }
    
    public SeqNumber() {
        this.number = 1L;
    }
    
    static {
        number$FU = AtomicLongFieldUpdater.newUpdater(SeqNumber.class, "number");
    }
}
