// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import java.util.ArrayList;
import lombok.Generated;
import java.util.List;
import org.bukkit.entity.EntityType;

public class EntityProperties
{
    private final EntityType entityType;
    private final String entityName;
    private final List<WorldProperties> worldProperties;
    
    @Generated
    public EntityType getEntityType() {
        return this.entityType;
    }
    
    @Generated
    public String getEntityName() {
        return this.entityName;
    }
    
    @Generated
    public List<WorldProperties> getWorldProperties() {
        return this.worldProperties;
    }
    
    @Generated
    public EntityProperties(final EntityType entityType, final String entityName) {
        this.worldProperties = new ArrayList<WorldProperties>();
        this.entityType = entityType;
        this.entityName = entityName;
    }
}
