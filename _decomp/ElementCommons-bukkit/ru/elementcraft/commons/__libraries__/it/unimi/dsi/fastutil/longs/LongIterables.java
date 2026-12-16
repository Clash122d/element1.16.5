// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

public final class LongIterables
{
    private LongIterables() {
    }
    
    public static long size(final LongIterable iterable) {
        long c = 0L;
        for (final long dummy : iterable) {
            ++c;
        }
        return c;
    }
}
