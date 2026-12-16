// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

public final class FloatIterables
{
    private FloatIterables() {
    }
    
    public static long size(final FloatIterable iterable) {
        long c = 0L;
        for (final float dummy : iterable) {
            ++c;
        }
        return c;
    }
}
