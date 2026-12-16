// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

public final class CharIterables
{
    private CharIterables() {
    }
    
    public static long size(final CharIterable iterable) {
        long c = 0L;
        for (final char dummy : iterable) {
            ++c;
        }
        return c;
    }
}
