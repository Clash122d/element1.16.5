// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint;

import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.command.CommandContext;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.persistence.Persistable;

public interface WaypointProvider extends Persistable
{
    WaypointEditor createEditor(final CommandSender p0, final CommandContext p1);
    
    boolean isPaused();
    
    void onRemove();
    
    void onSpawn(final NPC p0);
    
    void setPaused(final boolean p0);
    
    public interface EnumerableWaypointProvider extends WaypointProvider
    {
        Iterable<Waypoint> waypoints();
    }
}
