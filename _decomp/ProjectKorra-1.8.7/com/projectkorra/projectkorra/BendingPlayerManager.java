// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import java.util.UUID;
import java.util.Map;

public final class BendingPlayerManager
{
    private static final Map<UUID, StoredBendingPlayer> STORED_PLAYERS;
    
    public static StoredBendingPlayer getStoredBendingPlayer(final UUID uuid) {
        return BendingPlayerManager.STORED_PLAYERS.computeIfAbsent(uuid, uuid1 -> new StoredBendingPlayer());
    }
    
    @Generated
    private BendingPlayerManager() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        STORED_PLAYERS = new ConcurrentHashMap<UUID, StoredBendingPlayer>();
    }
}
