// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.object;

import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import org.bukkit.block.Block;

public class GSeat
{
    protected Block block;
    protected Location location;
    protected final LivingEntity entity;
    protected final Entity seatEntity;
    protected Location returnLocation;
    private final long spawnTime;
    
    public GSeat(@NotNull final Block block, @NotNull final Location location, @NotNull final LivingEntity entity, @NotNull final Entity seatEntity, @NotNull final Location returnLocation) {
        this.spawnTime = System.nanoTime();
        this.block = block;
        this.location = location;
        this.entity = entity;
        this.seatEntity = seatEntity;
        this.returnLocation = returnLocation;
    }
    
    @NotNull
    public Block getBlock() {
        return this.block;
    }
    
    @NotNull
    public GSeat setBlock(@NotNull final Block Block) {
        this.block = Block;
        return this;
    }
    
    @NotNull
    public Location getLocation() {
        return this.location.clone();
    }
    
    @NotNull
    public GSeat setLocation(@NotNull final Location Location) {
        this.location = Location;
        return this;
    }
    
    @NotNull
    public LivingEntity getEntity() {
        return this.entity;
    }
    
    @NotNull
    public Entity getSeatEntity() {
        return this.seatEntity;
    }
    
    @NotNull
    public Location getReturnLocation() {
        return this.returnLocation.clone();
    }
    
    @NotNull
    public GSeat setReturnLocation(@NotNull final Location ReturnLocation) {
        this.returnLocation = ReturnLocation;
        return this;
    }
    
    public long getLifetimeInNanoSeconds() {
        return System.nanoTime() - this.spawnTime;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.seatEntity.getUniqueId().toString();
    }
}
