// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.events.chat;

import net.essentialsx.api.v2.ChatType;
import java.util.Set;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;

public class LocalChatEvent extends ChatEvent implements Cancellable
{
    private static final HandlerList handlers;
    private final long radius;
    
    public LocalChatEvent(final boolean async, final Player player, final String format, final String message, final Set<Player> recipients, final long radius) {
        super(async, ChatType.LOCAL, player, format, message, recipients);
        this.radius = radius;
    }
    
    public long getRadius() {
        return this.radius;
    }
    
    public static HandlerList getHandlerList() {
        return LocalChatEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return LocalChatEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
