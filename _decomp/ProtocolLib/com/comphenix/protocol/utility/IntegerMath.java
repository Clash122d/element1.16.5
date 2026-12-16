// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

public final class IntegerMath
{
    public static final int MAX_SIGNED_POWER_OF_TWO = 1073741824;
    
    private IntegerMath() {
    }
    
    public static int nextPowerOfTwo(final int x) {
        if (x > 1073741824) {
            return Integer.MAX_VALUE;
        }
        return 1 << -Integer.numberOfLeadingZeros(x - 1);
    }
}
