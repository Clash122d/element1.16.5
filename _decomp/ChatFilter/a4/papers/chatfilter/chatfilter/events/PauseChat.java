// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.events;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import org.bukkit.event.EventException;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.Event;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

public class PauseChat implements EventExecutor, Listener
{
    ChatFilter chatFilter;
    
    public PauseChat(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public void execute(final Listener listener, final Event event) throws EventException {
        this.onPlayerChatPause((AsyncPlayerChatEvent)event);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerChatPause(final AsyncPlayerChatEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (this.chatFilter.chatPause && !event.getPlayer().hasPermission("chatfilter.bypass") && !event.getPlayer().hasPermission("chatfilter.pause")) {
            if (!event.getPlayer().hasPermission("chatfilter.bypass.pause")) {
                event.setCancelled(true);
                event.getPlayer().sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.denyMessagePause.s)));
                this.chatFilter.logMsg("[Chat filter] (Paused chat) " + event.getPlayer().getDisplayName() + ": " + event.getMessage());
            }
        }
    }
}
