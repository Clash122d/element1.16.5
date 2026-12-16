// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.redis;

import java.util.Locale;
import net.william278.husksync.libraries.annotations.NotNull;

public enum RedisKeyType
{
    LATEST_SNAPSHOT, 
    SERVER_SWITCH, 
    DATA_CHECKOUT;
    
    public static final int TTL_1_YEAR = 31449600;
    public static final int TTL_10_SECONDS = 10;
    
    @NotNull
    public String getKeyPrefix(@NotNull final String clusterId) {
        return String.format("%s:%s:%s", "husksync:".toLowerCase(Locale.ENGLISH), clusterId.toLowerCase(Locale.ENGLISH), this.name().toLowerCase(Locale.ENGLISH));
    }
}
