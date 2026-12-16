// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity;

import java.util.Iterator;
import java.util.HashMap;
import com.froobworld.saml.utils.EntityUtils;
import java.util.Collection;
import org.bukkit.entity.LivingEntity;
import java.util.Map;
import org.bukkit.Location;
import java.util.Set;
import org.bukkit.entity.EntityType;

public class SnapshotEntity
{
    private EntityType type;
    private Set<String> typeIdentifiers;
    private Location location;
    private Map<EntityGroupPropertyKey, Object> properties;
    
    public SnapshotEntity(final LivingEntity entity, final Collection<EntityGroup> groups) {
        this.type = entity.getType();
        this.typeIdentifiers = EntityUtils.getTypeIdentifiers(entity);
        this.location = entity.getLocation();
        this.properties = new HashMap<EntityGroupPropertyKey, Object>();
        for (final EntityGroup group : groups) {
            final Map<EntityGroupPropertyKey, Object> groupProperties = group.getSnapshotProperties(entity);
            if (groupProperties != null) {
                this.properties.putAll(groupProperties);
            }
        }
    }
    
    public EntityType getType() {
        return this.type;
    }
    
    public Set<String> getTypeIdentifiers() {
        return this.typeIdentifiers;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public Object getProperty(final EntityGroupPropertyKey key) {
        return this.properties.get(key);
    }
}
