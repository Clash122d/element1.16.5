// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.confirmable;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import net.kyori.adventure.text.TextComponent;
import io.papermc.paper.event.player.AsyncChatEvent;
import org.bukkit.event.Listener;

public class ChatOutListener implements Listener
{
    public static boolean IS_REGISTERED;
    
    @EventHandler(priority = EventPriority.LOWEST)
    void onChatOut(final AsyncChatEvent event) {
        if (ConfirmAPI.senderAffected(event.getPlayer()) && ConfirmAPI.getString(event.getPlayer()).equals(((TextComponent)event.message()).content())) {
            ConfirmAPI.onSuccess(event.getPlayer());
            event.setCancelled(true);
        }
    }
    
    static {
        ChatOutListener.IS_REGISTERED = false;
    }
}
