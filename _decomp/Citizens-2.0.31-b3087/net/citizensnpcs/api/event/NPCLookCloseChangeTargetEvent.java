// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Player;

public class NPCLookCloseChangeTargetEvent extends NPCEvent
{
    private Player next;
    private final Player old;
    private static final HandlerList handlers;
    
    public NPCLookCloseChangeTargetEvent(final NPC npc, final Player old, final Player next) {
        super(npc);
        this.old = old;
        this.next = next;
    }
    
    public HandlerList getHandlers() {
        return NPCLookCloseChangeTargetEvent.handlers;
    }
    
    public Player getNewTarget() {
        return this.next;
    }
    
    public Player getPreviousTarget() {
        return this.old;
    }
    
    public void setNewTarget(final Player target) {
        this.next = target;
    }
    
    public static HandlerList getHandlerList() {
        return NPCLookCloseChangeTargetEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
