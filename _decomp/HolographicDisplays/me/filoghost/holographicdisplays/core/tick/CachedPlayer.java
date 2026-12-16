// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.tick;

import org.jetbrains.annotations.Nullable;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class CachedPlayer
{
    private final Player player;
    private Location location;
    private boolean movedLastTick;
    
    public CachedPlayer(final Player player) {
        this.player = player;
    }
    
    void onTick() {
        final Location newLocation = this.player.getLocation();
        this.movedLastTick = this.isDifferentPosition(this.location, newLocation);
        this.location = newLocation;
    }
    
    private boolean isDifferentPosition(final Location oldLocation, final Location newLocation) {
        return oldLocation == null || newLocation.getWorld() != oldLocation.getWorld() || newLocation.getX() != oldLocation.getX() || newLocation.getY() != oldLocation.getY() || newLocation.getZ() != oldLocation.getZ();
    }
    
    public Player getBukkitPlayer() {
        return this.player;
    }
    
    @Nullable
    public Location getLocation() {
        return this.location;
    }
    
    public boolean isMovedLastTick() {
        return this.movedLastTick;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final CachedPlayer other = (CachedPlayer)obj;
        return this.player.equals(other.player);
    }
    
    @Override
    public int hashCode() {
        return this.player.hashCode();
    }
}
