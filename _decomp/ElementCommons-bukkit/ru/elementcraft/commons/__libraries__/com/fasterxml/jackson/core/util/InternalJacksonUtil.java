// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util;

public abstract class InternalJacksonUtil
{
    public static int addOverflowSafe(final int base, final int length) {
        final int result = base + length;
        if (result < 0) {
            return Integer.MAX_VALUE;
        }
        return result;
    }
}
