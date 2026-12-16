// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import java.util.UUID;
import java.util.Optional;

public class UUIDUtils
{
    public static Optional<UUID> tryParseUniqueId(final String str) {
        try {
            return Optional.of(UUID.fromString(str));
        }
        catch (final IllegalArgumentException ignored) {
            if (str.length() == 32) {
                try {
                    return Optional.of(convertToDashed(str));
                }
                catch (final IllegalArgumentException ignored2) {
                    return Optional.empty();
                }
            }
            return Optional.empty();
        }
    }
    
    public static UUID convertToDashed(final String noDashes) {
        final StringBuilder idBuff = new StringBuilder(noDashes);
        idBuff.insert(20, '-');
        idBuff.insert(16, '-');
        idBuff.insert(12, '-');
        idBuff.insert(8, '-');
        return UUID.fromString(idBuff.toString());
    }
    
    public static String convertToNoDashes(final UUID uuid) {
        return uuid.toString().replace("-", "");
    }
}
