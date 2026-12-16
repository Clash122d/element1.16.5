// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.displays.armorstands;

import java.util.UUID;
import org.bukkit.entity.ArmorStand;

public class ArmorStandCache
{
    private final ArmorStand entity;
    private UUID id;
    
    public ArmorStandCache(final ArmorStand entity) {
        this.entity = entity;
        this.id = null;
    }
    
    public ArmorStand getEntity() {
        return this.entity;
    }
    
    public UUID getId() {
        return this.id;
    }
    
    public void setId(final UUID id) {
        this.id = id;
    }
}
