// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.event.Cancellable;

public class NPCCombustEvent extends NPCEvent implements Cancellable
{
    private boolean cancelled;
    private final EntityCombustEvent event;
    private static final HandlerList handlers;
    
    public NPCCombustEvent(final EntityCombustEvent event, final NPC npc) {
        super(npc);
        this.event = event;
    }
    
    public int getDuration() {
        return this.event.getDuration();
    }
    
    public HandlerList getHandlers() {
        return NPCCombustEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    public void setDuration(final int duration) {
        this.event.setDuration(duration);
    }
    
    public static HandlerList getHandlerList() {
        return NPCCombustEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
