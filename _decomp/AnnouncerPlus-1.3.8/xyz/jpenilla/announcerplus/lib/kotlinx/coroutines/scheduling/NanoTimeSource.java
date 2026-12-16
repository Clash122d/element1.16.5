// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.scheduling;

import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/NanoTimeSource;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/scheduling/TimeSource;", "()V", "nanoTime", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class NanoTimeSource extends TimeSource
{
    public static final NanoTimeSource INSTANCE;
    
    @Override
    public long nanoTime() {
        return System.nanoTime();
    }
    
    private NanoTimeSource() {
    }
    
    static {
        INSTANCE = new NanoTimeSource();
    }
}
