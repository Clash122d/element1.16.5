// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtasks.model;

import lombok.Generated;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import java.util.UUID;

public class PlayerDistance
{
    private final UUID uuid;
    private final Player player;
    private Location prevLocation;
    
    @Generated
    public PlayerDistance(final UUID uuid, final Player player) {
        this.prevLocation = null;
        this.uuid = uuid;
        this.player = player;
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public Location getPrevLocation() {
        return this.prevLocation;
    }
    
    @Generated
    public void setPrevLocation(final Location prevLocation) {
        this.prevLocation = prevLocation;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerDistance)) {
            return false;
        }
        final PlayerDistance other = (PlayerDistance)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$uuid = this.getUuid();
        final Object other$uuid = other.getUuid();
        Label_0065: {
            if (this$uuid == null) {
                if (other$uuid == null) {
                    break Label_0065;
                }
            }
            else if (this$uuid.equals(other$uuid)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$player = this.getPlayer();
        final Object other$player = other.getPlayer();
        Label_0102: {
            if (this$player == null) {
                if (other$player == null) {
                    break Label_0102;
                }
            }
            else if (this$player.equals(other$player)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$prevLocation = this.getPrevLocation();
        final Object other$prevLocation = other.getPrevLocation();
        if (this$prevLocation == null) {
            if (other$prevLocation == null) {
                return true;
            }
        }
        else if (this$prevLocation.equals(other$prevLocation)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerDistance;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $uuid = this.getUuid();
        result = result * 59 + (($uuid == null) ? 43 : $uuid.hashCode());
        final Object $player = this.getPlayer();
        result = result * 59 + (($player == null) ? 43 : $player.hashCode());
        final Object $prevLocation = this.getPrevLocation();
        result = result * 59 + (($prevLocation == null) ? 43 : $prevLocation.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerDistance(uuid=" + String.valueOf(this.getUuid()) + ", player=" + String.valueOf(this.getPlayer()) + ", prevLocation=" + String.valueOf(this.getPrevLocation());
    }
}
