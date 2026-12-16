// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math;

public final class BitMath
{
    public static int mask(final int bits) {
        return ~(-1 << bits);
    }
    
    public static int unpackX(final long packed) {
        return extractSigned(packed, 0, 26);
    }
    
    public static int unpackZ(final long packed) {
        return extractSigned(packed, 26, 26);
    }
    
    public static int unpackY(final long packed) {
        return extractSigned(packed, 52, 12);
    }
    
    public static int extractSigned(final long i, final int shift, final int bits) {
        return fixSign((int)(i >> shift) & mask(bits), bits);
    }
    
    public static int fixSign(final int i, final int bits) {
        return i << 32 - bits >> 32 - bits;
    }
    
    private BitMath() {
    }
}
