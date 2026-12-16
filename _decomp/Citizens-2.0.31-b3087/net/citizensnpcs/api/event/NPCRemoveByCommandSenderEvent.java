// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.command.CommandSender;

public class NPCRemoveByCommandSenderEvent extends NPCRemoveEvent
{
    private final CommandSender source;
    private static final HandlerList handlers;
    
    public NPCRemoveByCommandSenderEvent(final NPC npc, final CommandSender source) {
        super(npc);
        this.source = source;
    }
    
    @Override
    public HandlerList getHandlers() {
        return NPCRemoveByCommandSenderEvent.handlers;
    }
    
    public CommandSender getSource() {
        return this.source;
    }
    
    public static HandlerList getHandlerList() {
        return NPCRemoveByCommandSenderEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
