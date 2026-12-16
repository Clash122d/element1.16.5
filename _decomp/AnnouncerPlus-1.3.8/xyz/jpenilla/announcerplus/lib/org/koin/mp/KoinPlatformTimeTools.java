// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.mp;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/mp/KoinPlatformTimeTools;", "", "()V", "getTimeInNanoSeconds", "", "koin-core" })
public final class KoinPlatformTimeTools
{
    @NotNull
    public static final KoinPlatformTimeTools INSTANCE;
    
    private KoinPlatformTimeTools() {
    }
    
    public final long getTimeInNanoSeconds() {
        return System.nanoTime();
    }
    
    static {
        INSTANCE = new KoinPlatformTimeTools();
    }
}
