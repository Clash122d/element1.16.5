// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.metadata.EntityProperties;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.NullWorld;
import com.sk89q.worldedit.extent.Extent;
import com.google.common.base.Preconditions;
import org.bukkit.entity.EntityType;
import java.lang.ref.WeakReference;
import com.sk89q.worldedit.entity.Entity;

public class BukkitEntity implements Entity
{
    private final WeakReference<org.bukkit.entity.Entity> entityRef;
    private final EntityType type;
    
    public BukkitEntity(final org.bukkit.entity.Entity entity) {
        Preconditions.checkNotNull((Object)entity);
        this.type = entity.getType();
        this.entityRef = new WeakReference<org.bukkit.entity.Entity>(entity);
    }
    
    @Override
    public Extent getExtent() {
        final org.bukkit.entity.Entity entity = this.entityRef.get();
        if (entity != null) {
            return BukkitAdapter.adapt(entity.getWorld());
        }
        return NullWorld.getInstance();
    }
    
    @Override
    public Location getLocation() {
        final org.bukkit.entity.Entity entity = this.entityRef.get();
        if (entity != null) {
            return BukkitAdapter.adapt(entity.getLocation());
        }
        return new Location(NullWorld.getInstance());
    }
    
    @Override
    public boolean setLocation(final Location location) {
        final org.bukkit.entity.Entity entity = this.entityRef.get();
        return entity != null && entity.teleport(BukkitAdapter.adapt(location));
    }
    
    @Override
    public BaseEntity getState() {
        final org.bukkit.entity.Entity entity = this.entityRef.get();
        if (entity == null) {
            return null;
        }
        if (entity instanceof Player) {
            return null;
        }
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        if (adapter != null) {
            return adapter.getEntity(entity);
        }
        return null;
    }
    
    @Override
    public boolean remove() {
        final org.bukkit.entity.Entity entity = this.entityRef.get();
        if (entity != null) {
            try {
                entity.remove();
            }
            catch (final UnsupportedOperationException e) {
                return false;
            }
            return entity.isDead();
        }
        return true;
    }
    
    @Nullable
    @Override
    public <T> T getFacet(final Class<? extends T> cls) {
        final org.bukkit.entity.Entity entity = this.entityRef.get();
        if (entity != null && EntityProperties.class.isAssignableFrom(cls)) {
            return (T)new BukkitEntityProperties(entity);
        }
        return null;
    }
}
