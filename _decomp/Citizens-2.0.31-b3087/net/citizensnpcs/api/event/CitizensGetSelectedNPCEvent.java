// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.event.HandlerList;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.npc.NPC;

public class CitizensGetSelectedNPCEvent extends CitizensEvent
{
    private NPC selected;
    private final CommandSender sender;
    private static final HandlerList handlers;
    
    public CitizensGetSelectedNPCEvent(final CommandSender sender) {
        this.sender = sender;
    }
    
    public HandlerList getHandlers() {
        return CitizensGetSelectedNPCEvent.handlers;
    }
    
    public NPC getSelected() {
        return this.selected;
    }
    
    public CommandSender getSender() {
        return this.sender;
    }
    
    public void setSelected(final NPC npc) {
        this.selected = npc;
    }
    
    public static HandlerList getHandlerList() {
        return CitizensGetSelectedNPCEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
