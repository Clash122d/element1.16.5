// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.event;

import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class InternalHologramChangeEvent extends Event
{
    private static final HandlerList handlers;
    private final InternalHologram hologram;
    private final ChangeType changeType;
    
    public InternalHologramChangeEvent(final InternalHologram hologram, final ChangeType changeType) {
        this.hologram = hologram;
        this.changeType = changeType;
    }
    
    public InternalHologram getHologram() {
        return this.hologram;
    }
    
    public ChangeType getChangeType() {
        return this.changeType;
    }
    
    public HandlerList getHandlers() {
        return InternalHologramChangeEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return InternalHologramChangeEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
    
    public enum ChangeType
    {
        CREATE, 
        EDIT_LINES, 
        EDIT_POSITION, 
        DELETE;
    }
}
