// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.connector.container;

import com.sekwah.advancedportals.core.serializeddata.Vector;
import com.sekwah.advancedportals.core.connector.containers.WorldContainer;
import org.bukkit.Bukkit;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import org.bukkit.Location;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;
import org.bukkit.entity.Entity;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import com.sekwah.advancedportals.core.connector.containers.EntityContainer;

public class SpigotEntityContainer implements EntityContainer
{
    @Inject
    private AdvancedPortalsCore portalsCore;
    private final Entity entity;
    
    public SpigotEntityContainer(final Entity entity) {
        this.entity = entity;
    }
    
    @Override
    public PlayerLocation getLoc() {
        final Location loc = this.entity.getLocation();
        return new PlayerLocation(loc.getWorld().getName(), loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
    }
    
    @Override
    public BlockLocation getBlockLoc() {
        final Location loc = this.entity.getLocation();
        return new BlockLocation(loc.getWorld().getName(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
    }
    
    @Override
    public double getHeight() {
        return this.entity.getHeight();
    }
    
    @Override
    public boolean teleport(final PlayerLocation location) {
        return this.entity.teleport(new Location(Bukkit.getWorld(location.getWorldName()), location.getPosX(), location.getPosY(), location.getPosZ()));
    }
    
    @Override
    public WorldContainer getWorld() {
        return new SpigotWorldContainer(this.entity.getWorld());
    }
    
    @Override
    public String getName() {
        return this.entity.getName();
    }
    
    @Override
    public String getWorldName() {
        return this.entity.getWorld().getName();
    }
    
    @Override
    public void setVelocity(final Vector vector) {
        this.entity.setVelocity(new org.bukkit.util.Vector(vector.getX(), vector.getY(), vector.getZ()));
    }
}
