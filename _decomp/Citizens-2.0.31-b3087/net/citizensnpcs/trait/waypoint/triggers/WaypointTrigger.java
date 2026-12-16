// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPC;

public interface WaypointTrigger
{
    String description();
    
    void onWaypointReached(final NPC p0, final Location p1);
}
