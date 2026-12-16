// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.profiles;

import java.util.UUID;

public final class OfflineModeProfiles
{
    public static UUID getUniqueId(final String username) {
        return UUID.nameUUIDFromBytes(("OfflinePlayer:" + username).getBytes());
    }
    
    private OfflineModeProfiles() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
