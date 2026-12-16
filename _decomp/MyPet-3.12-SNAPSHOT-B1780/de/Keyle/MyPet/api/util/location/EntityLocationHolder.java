// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.location;

import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class EntityLocationHolder extends LocationHolder<Entity>
{
    private Entity entity;
    
    public EntityLocationHolder(final Entity entity) {
        this.entity = entity;
    }
    
    @Override
    public Location getLocation() {
        return this.entity.getLocation();
    }
    
    @Override
    public Entity getHolder() {
        return this.entity;
    }
    
    @Override
    public boolean isValid() {
        return this.entity != null && !this.entity.isDead();
    }
}
