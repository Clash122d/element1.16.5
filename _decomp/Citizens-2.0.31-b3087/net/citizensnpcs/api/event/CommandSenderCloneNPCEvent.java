// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;
import net.citizensnpcs.api.npc.NPC;

public class CommandSenderCloneNPCEvent extends CommandSenderCreateNPCEvent
{
    private final NPC npc;
    private static final HandlerList handlers;
    
    public CommandSenderCloneNPCEvent(final CommandSender sender, final NPC npc, final NPC copy) {
        super(sender, copy);
        this.npc = npc;
    }
    
    @Override
    public HandlerList getHandlers() {
        return CommandSenderCloneNPCEvent.handlers;
    }
    
    public NPC getOriginal() {
        return this.npc;
    }
    
    public static HandlerList getHandlerList() {
        return CommandSenderCloneNPCEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
