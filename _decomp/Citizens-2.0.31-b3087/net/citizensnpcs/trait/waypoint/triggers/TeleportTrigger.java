// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import org.bukkit.event.player.PlayerTeleportEvent;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.persistence.Persist;
import org.bukkit.Location;

public class TeleportTrigger implements WaypointTrigger
{
    @Persist(required = true)
    private Location location;
    
    public TeleportTrigger() {
    }
    
    public TeleportTrigger(final Location location) {
        this.location = location;
    }
    
    @Override
    public String description() {
        return String.format("[[Teleport]] to [%s, %d, %d, %d]", this.location.getWorld().getName(), this.location.getBlockX(), this.location.getBlockY(), this.location.getBlockZ());
    }
    
    @Override
    public void onWaypointReached(final NPC npc, final Location waypoint) {
        if (this.location != null) {
            npc.teleport(this.location, PlayerTeleportEvent.TeleportCause.PLUGIN);
        }
    }
}
