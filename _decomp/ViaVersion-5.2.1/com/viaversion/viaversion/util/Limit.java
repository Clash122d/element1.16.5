// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

public final class Limit
{
    public static int max(final int value, final int max) {
        if (value > max) {
            throw new IllegalArgumentException("Value " + value + " is higher than the maximum " + max);
        }
        return value;
    }
}
