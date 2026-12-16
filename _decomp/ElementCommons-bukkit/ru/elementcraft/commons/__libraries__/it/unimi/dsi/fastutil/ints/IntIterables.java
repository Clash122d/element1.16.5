// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

public final class IntIterables
{
    private IntIterables() {
    }
    
    public static long size(final IntIterable iterable) {
        long c = 0L;
        for (final int dummy : iterable) {
            ++c;
        }
        return c;
    }
}
