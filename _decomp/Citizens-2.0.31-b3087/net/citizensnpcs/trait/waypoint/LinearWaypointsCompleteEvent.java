// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint;

import org.bukkit.event.HandlerList;
import java.util.Iterator;
import net.citizensnpcs.api.event.CitizensEvent;

public class LinearWaypointsCompleteEvent extends CitizensEvent
{
    private Iterator<Waypoint> next;
    private final WaypointProvider provider;
    private static final HandlerList handlers;
    
    public LinearWaypointsCompleteEvent(final WaypointProvider provider, final Iterator<Waypoint> next) {
        this.next = next;
        this.provider = provider;
    }
    
    public HandlerList getHandlers() {
        return LinearWaypointsCompleteEvent.handlers;
    }
    
    public Iterator<Waypoint> getNextWaypoints() {
        return this.next;
    }
    
    public WaypointProvider getWaypointProvider() {
        return this.provider;
    }
    
    public void setNextWaypoints(final Iterator<Waypoint> waypoints) {
        this.next = waypoints;
    }
    
    public static HandlerList getHandlerList() {
        return LinearWaypointsCompleteEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
