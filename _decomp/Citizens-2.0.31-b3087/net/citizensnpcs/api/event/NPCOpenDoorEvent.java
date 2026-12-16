// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;

public class NPCOpenDoorEvent extends NPCEvent implements Cancellable
{
    private final Block block;
    private boolean cancelled;
    private static final HandlerList handlers;
    
    public NPCOpenDoorEvent(final NPC npc, final Block block) {
        super(npc);
        this.block = block;
    }
    
    public Block getDoor() {
        return this.block;
    }
    
    public HandlerList getHandlers() {
        return NPCOpenDoorEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean arg0) {
        this.cancelled = arg0;
    }
    
    public static HandlerList getHandlerList() {
        return NPCOpenDoorEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
