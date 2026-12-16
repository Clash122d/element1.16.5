// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("hometrait")
public class HomeTrait extends Trait
{
    @Persist
    private int delay;
    @Persist
    private double distance;
    @Persist
    private Location location;
    @Persist
    private ReturnStrategy strategy;
    private int t;
    
    public HomeTrait() {
        super("hometrait");
        this.delay = -1;
        this.distance = -1.0;
        this.strategy = ReturnStrategy.TELEPORT;
    }
    
    public int getDelayTicks() {
        return this.delay;
    }
    
    public double getDistanceBlocks() {
        return this.distance;
    }
    
    public Location getHomeLocation() {
        return this.location.clone();
    }
    
    public ReturnStrategy getReturnStrategy() {
        return this.strategy;
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned() || this.location == null || this.npc.getStoredLocation().distance(this.location) < 0.1 || this.npc.getNavigator().isNavigating()) {
            this.t = 0;
            return;
        }
        ++this.t;
        if ((this.t > this.delay || this.delay == -1) && (this.distance == -1.0 || this.npc.getStoredLocation().distance(this.location) >= this.distance)) {
            if (this.strategy == ReturnStrategy.TELEPORT) {
                this.npc.teleport(this.location, PlayerTeleportEvent.TeleportCause.PLUGIN);
            }
            else if (this.strategy == ReturnStrategy.PATHFIND) {
                this.npc.getNavigator().setTarget(this.location);
                this.npc.getNavigator().getLocalParameters().distanceMargin(0.9).pathDistanceMargin(0.0).destinationTeleportMargin(1.0);
            }
        }
    }
    
    public void setDelayTicks(final int delay) {
        this.delay = delay;
    }
    
    public void setDistanceBlocks(final double distance) {
        this.distance = distance;
    }
    
    public void setHomeLocation(final Location location) {
        this.location = location.clone();
    }
    
    public void setReturnStrategy(final ReturnStrategy strategy) {
        this.strategy = strategy;
    }
    
    public enum ReturnStrategy
    {
        PATHFIND, 
        TELEPORT;
    }
}
