// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.command.CommandSender;

public class NPCSelectEvent extends NPCEvent
{
    private final CommandSender sender;
    private static final HandlerList handlers;
    
    public NPCSelectEvent(final NPC npc, final CommandSender sender) {
        super(npc);
        this.sender = sender;
    }
    
    public HandlerList getHandlers() {
        return NPCSelectEvent.handlers;
    }
    
    public CommandSender getSelector() {
        return this.sender;
    }
    
    public static HandlerList getHandlerList() {
        return NPCSelectEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
