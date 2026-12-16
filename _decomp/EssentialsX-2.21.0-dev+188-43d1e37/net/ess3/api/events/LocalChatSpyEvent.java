// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api.events;

import com.earth2me.essentials.I18n;
import net.essentialsx.api.v2.ChatType;
import java.util.Set;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import net.essentialsx.api.v2.events.chat.ChatEvent;

public class LocalChatSpyEvent extends ChatEvent
{
    private static final HandlerList handlers;
    
    public LocalChatSpyEvent(final boolean async, final Player player, final String format, final String message, final Set<Player> recipients) {
        super(async, ChatType.SPY, player, I18n.tlLiteral("chatTypeLocal", new Object[0]).concat(I18n.tlLiteral("chatTypeSpy", new Object[0])).concat(format), message, recipients);
    }
    
    public static HandlerList getHandlerList() {
        return LocalChatSpyEvent.handlers;
    }
    
    public HandlerList getHandlers() {
        return LocalChatSpyEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
