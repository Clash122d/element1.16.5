// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.Cancellable;

public class PlayerCloneNPCEvent extends PlayerCreateNPCEvent implements Cancellable
{
    private final NPC npc;
    private static final HandlerList handlers;
    
    public PlayerCloneNPCEvent(final Player player, final NPC npc, final NPC copy) {
        super(player, copy);
        this.npc = npc;
    }
    
    @Override
    public Player getCreator() {
        return super.getCreator();
    }
    
    @Override
    public HandlerList getHandlers() {
        return PlayerCloneNPCEvent.handlers;
    }
    
    public NPC getOriginal() {
        return this.npc;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerCloneNPCEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
