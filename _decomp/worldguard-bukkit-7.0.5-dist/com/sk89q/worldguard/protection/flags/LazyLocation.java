// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import com.sk89q.worldedit.world.NullWorld;
import java.util.Optional;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.Vector3;
import javax.annotation.Nullable;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.util.Location;

class LazyLocation extends Location
{
    private final String worldName;
    
    @Nullable
    private static World findWorld(final String worldName) {
        return WorldGuard.getInstance().getPlatform().getMatcher().getWorldByName(worldName);
    }
    
    LazyLocation(final String worldName, final Vector3 position, final float yaw, final float pitch) {
        super((Extent)Optional.ofNullable(findWorld(worldName)).orElse((World)NullWorld.getInstance()), position, yaw, pitch);
        this.worldName = worldName;
    }
    
    LazyLocation(final String worldName, final Vector3 position) {
        super((Extent)Optional.ofNullable(findWorld(worldName)).orElse((World)NullWorld.getInstance()), position);
        this.worldName = worldName;
    }
    
    public Extent getExtent() {
        if (super.getExtent() != NullWorld.getInstance()) {
            return super.getExtent();
        }
        return (Extent)Optional.ofNullable(findWorld(this.getWorldName())).orElse((World)new NullWorld() {
            public String getName() {
                return LazyLocation.this.worldName;
            }
        });
    }
    
    public String getWorldName() {
        return this.worldName;
    }
    
    public LazyLocation setAngles(final float yaw, final float pitch) {
        return new LazyLocation(this.worldName, this.toVector(), yaw, pitch);
    }
    
    public LazyLocation setPosition(final Vector3 position) {
        return new LazyLocation(this.worldName, position, this.getYaw(), this.getPitch());
    }
    
    public LazyLocation add(final Vector3 other) {
        return this.setPosition(this.toVector().add(other));
    }
    
    public LazyLocation add(final double x, final double y, final double z) {
        return this.setPosition(this.toVector().add(x, y, z));
    }
    
    public String toString() {
        if (this.getPitch() == 0.0f && this.getYaw() == 0.0f) {
            return String.join(", ", this.worldName, String.valueOf((int)this.getX()), String.valueOf((int)this.getY()), String.valueOf((int)this.getZ()));
        }
        return String.join(", ", this.worldName, String.valueOf((int)this.getX()), String.valueOf((int)this.getY()), String.valueOf((int)this.getZ()), String.valueOf((int)this.getPitch()), String.valueOf((int)this.getYaw()));
    }
}
