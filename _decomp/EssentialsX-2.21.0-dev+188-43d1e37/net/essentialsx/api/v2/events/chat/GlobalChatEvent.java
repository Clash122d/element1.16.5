// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events.chat;

import java.util.Set;
import org.bukkit.entity.Player;
import net.essentialsx.api.v2.ChatType;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class GlobalChatEvent extends ChatEvent implements Cancellable
{
    private static final HandlerList handlers;
    
    public GlobalChatEvent(final boolean async, final ChatType chatType, final Player player, final String format, final String message, final Set<Player> recipients) {
        super(async, chatType, player, format, message, recipients);
    }
    
    public static HandlerList getHandlerList() {
        return GlobalChatEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return GlobalChatEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
