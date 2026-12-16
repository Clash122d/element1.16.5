// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

public final class BooleanIterables
{
    private BooleanIterables() {
    }
    
    public static long size(final BooleanIterable iterable) {
        long c = 0L;
        for (final boolean dummy : iterable) {
            ++c;
        }
        return c;
    }
}
