// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.repository.entity;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import org.bukkit.entity.EntityType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Embeddable;

@Embeddable
public class EntityKill
{
    @Column(name = "type")
    private EntityType type;
    @Column(name = "kills")
    private Integer kills;
    
    public void increment() {
        final Integer kills = this.kills;
        ++this.kills;
    }
    
    @Generated
    public EntityType getType() {
        return this.type;
    }
    
    @Generated
    public Integer getKills() {
        return this.kills;
    }
    
    @Generated
    public void setType(final EntityType type) {
        this.type = type;
    }
    
    @Generated
    public void setKills(final Integer kills) {
        this.kills = kills;
    }
    
    @Generated
    public EntityKill() {
    }
    
    @Generated
    public EntityKill(final EntityType type, final Integer kills) {
        this.type = type;
        this.kills = kills;
    }
    
    @Generated
    @Override
    public String toString() {
        return "EntityKill(type=" + String.valueOf(this.getType()) + ", kills=" + this.getKills();
    }
}
