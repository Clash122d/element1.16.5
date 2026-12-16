// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.util;

public final class ByteArrayComparator
{
    private ByteArrayComparator() {
        throw new InstantiationError("Must not instantiate this class");
    }
    
    public static int compare(final byte[] val1, final byte[] val2) {
        final int len1 = val1.length;
        final int len2 = val2.length;
        for (int lmin = Math.min(len1, len2), i = 0; i < lmin; ++i) {
            final byte b1 = val1[i];
            final byte b2 = val2[i];
            if (b1 < b2) {
                return -1;
            }
            if (b1 > b2) {
                return 1;
            }
        }
        if (len1 < len2) {
            return -1;
        }
        if (len1 > len2) {
            return 1;
        }
        return 0;
    }
}
