// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import java.util.UUID;

public class UUIDUtils
{
    public static UUID fromIntArray(final int[] array) {
        if (array.length != 4) {
            throw new IllegalArgumentException("array length is not 4");
        }
        return new UUID((long)array[0] << 32 | ((long)array[1] & 0xFFFFFFFFL), (long)array[2] << 32 | ((long)array[3] & 0xFFFFFFFFL));
    }
    
    public static int[] toIntArray(final UUID uuid) {
        final long high = uuid.getMostSignificantBits();
        final long low = uuid.getLeastSignificantBits();
        return new int[] { (int)(high >>> 32), (int)high, (int)(high >>> (int)low), (int)low };
    }
}
