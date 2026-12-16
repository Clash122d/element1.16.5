// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

public final class DoubleIterables
{
    private DoubleIterables() {
    }
    
    public static long size(final DoubleIterable iterable) {
        long c = 0L;
        for (final double dummy : iterable) {
            ++c;
        }
        return c;
    }
}
