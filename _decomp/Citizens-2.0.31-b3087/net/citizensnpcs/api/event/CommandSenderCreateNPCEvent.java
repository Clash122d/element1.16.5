// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Cancellable;

public class CommandSenderCreateNPCEvent extends NPCCreateEvent implements Cancellable
{
    private boolean cancelled;
    private final CommandSender creator;
    private String reason;
    private static final HandlerList handlers;
    
    public CommandSenderCreateNPCEvent(final CommandSender sender, final NPC npc) {
        super(npc);
        this.creator = sender;
    }
    
    public String getCancelReason() {
        return this.reason;
    }
    
    public CommandSender getCreator() {
        return this.creator;
    }
    
    @Override
    public HandlerList getHandlers() {
        return CommandSenderCreateNPCEvent.handlers;
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    public void setCancelled(final boolean cancel) {
        this.cancelled = cancel;
    }
    
    public void setCancelReason(final String reason) {
        this.reason = reason;
    }
    
    public static HandlerList getHandlerList() {
        return CommandSenderCreateNPCEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
