// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.entity;

import lombok.Generated;
import org.bukkit.entity.EntityType;

public class HologramEntity
{
    private final String content;
    private EntityType type;
    
    public HologramEntity(final String string) {
        this.content = string;
        this.type = DecentEntityType.parseEntityType(this.content.trim());
        if (this.type == null) {
            this.type = EntityType.PIG;
        }
    }
    
    @Generated
    public String getContent() {
        return this.content;
    }
    
    @Generated
    public EntityType getType() {
        return this.type;
    }
    
    @Generated
    public HologramEntity(final String content, final EntityType type) {
        this.content = content;
        this.type = type;
    }
}
