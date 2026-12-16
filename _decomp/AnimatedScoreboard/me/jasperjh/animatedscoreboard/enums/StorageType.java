// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.enums;

import me.jasperjh.animatedscoreboard.storage.FileStorage;
import me.jasperjh.animatedscoreboard.storage.SQLiteStorage;
import me.jasperjh.animatedscoreboard.storage.PlayerStorage;

public enum StorageType
{
    SQLITE((PlayerStorage)new SQLiteStorage()), 
    YAML((PlayerStorage)new FileStorage());
    
    private final PlayerStorage playerStorage;
    
    public static StorageType getStorage(final String name) {
        for (final StorageType type : values()) {
            if (type.name().equalsIgnoreCase(name)) {
                return type;
            }
        }
        return null;
    }
    
    private StorageType(final PlayerStorage playerStorage) {
        this.playerStorage = playerStorage;
    }
    
    public PlayerStorage getPlayerStorage() {
        return this.playerStorage;
    }
}
