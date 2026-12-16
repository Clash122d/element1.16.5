// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.util.UUID;

public final class UUIDUtil
{
    public static UUID fromIntArray(final int[] parts) {
        if (parts.length != 4) {
            return new UUID(0L, 0L);
        }
        return new UUID((long)parts[0] << 32 | ((long)parts[1] & 0xFFFFFFFFL), (long)parts[2] << 32 | ((long)parts[3] & 0xFFFFFFFFL));
    }
    
    public static int[] toIntArray(final UUID uuid) {
        return toIntArray(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits());
    }
    
    public static int[] toIntArray(final long msb, final long lsb) {
        return new int[] { (int)(msb >> 32), (int)msb, (int)(lsb >> 32), (int)lsb };
    }
    
    public static UUID parseUUID(final String uuidString) {
        try {
            return UUID.fromString(uuidString);
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
}
