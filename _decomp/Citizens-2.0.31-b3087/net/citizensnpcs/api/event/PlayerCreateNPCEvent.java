// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.event;

import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class PlayerCreateNPCEvent extends CommandSenderCreateNPCEvent implements Cancellable
{
    private static final HandlerList handlers;
    
    public PlayerCreateNPCEvent(final Player player, final NPC npc) {
        super((CommandSender)player, npc);
    }
    
    public Player getCreator() {
        return (Player)super.getCreator();
    }
    
    @Override
    public HandlerList getHandlers() {
        return PlayerCreateNPCEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerCreateNPCEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
