// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.model.skin;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.UUID;

public class PlayerSkinData
{
    private final UUID uniqueId;
    private final String lastKnownName;
    private final SkinProperty property;
    private final long timestamp;
    
    public UUID getUniqueId() {
        return this.uniqueId;
    }
    
    public String getLastKnownName() {
        return this.lastKnownName;
    }
    
    public SkinProperty getProperty() {
        return this.property;
    }
    
    public long getTimestamp() {
        return this.timestamp;
    }
    
    private PlayerSkinData(final UUID uniqueId, final String lastKnownName, final SkinProperty property, final long timestamp) {
        this.uniqueId = uniqueId;
        this.lastKnownName = lastKnownName;
        this.property = property;
        this.timestamp = timestamp;
    }
    
    @NotNull
    public static PlayerSkinData of(final UUID uniqueId, final String lastKnownName, final SkinProperty property, final long timestamp) {
        return new PlayerSkinData(uniqueId, lastKnownName, property, timestamp);
    }
}
