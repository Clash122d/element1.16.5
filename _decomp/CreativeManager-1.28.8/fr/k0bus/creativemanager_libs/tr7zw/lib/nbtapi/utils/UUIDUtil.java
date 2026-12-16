// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils;

import java.util.UUID;

public class UUIDUtil
{
    public static UUID uuidFromIntArray(final int[] is) {
        return new UUID((long)is[0] << 32 | ((long)is[1] & 0xFFFFFFFFL), (long)is[2] << 32 | ((long)is[3] & 0xFFFFFFFFL));
    }
    
    public static int[] uuidToIntArray(final UUID uUID) {
        final long l = uUID.getMostSignificantBits();
        final long m = uUID.getLeastSignificantBits();
        return leastMostToIntArray(l, m);
    }
    
    private static int[] leastMostToIntArray(final long l, final long m) {
        return new int[] { (int)(l >> 32), (int)l, (int)(m >> 32), (int)m };
    }
}
