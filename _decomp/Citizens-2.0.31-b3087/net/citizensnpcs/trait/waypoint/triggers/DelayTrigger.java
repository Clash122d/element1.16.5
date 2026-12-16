// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import net.citizensnpcs.trait.waypoint.WaypointProvider;
import net.citizensnpcs.trait.waypoint.Waypoints;
import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.persistence.Persist;

public class DelayTrigger implements WaypointTrigger
{
    @Persist
    private int delay;
    
    public DelayTrigger() {
        this.delay = 0;
    }
    
    public DelayTrigger(final int delay) {
        this.delay = 0;
        this.delay = delay;
    }
    
    @Override
    public String description() {
        return String.format("[[Delay]] for [[%d]] ticks", this.delay);
    }
    
    public int getDelay() {
        return this.delay;
    }
    
    @Override
    public void onWaypointReached(final NPC npc, final Location waypoint) {
        if (this.delay > 0) {
            this.delay(npc.getOrAddTrait(Waypoints.class).getCurrentProvider());
        }
    }
    
    private void delay(final WaypointProvider provider) {
        provider.setPaused(true);
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
            @Override
            public void run() {
                provider.setPaused(false);
            }
        }, (long)this.delay);
    }
}
