// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import net.Zrips.CMILib.CMILib;
import org.bukkit.event.Listener;

public class ChatEditorListener implements Listener
{
    private CMILib plugin;
    
    public ChatEditorListener(final CMILib plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void AsyncPlayerChatEvent(final AsyncPlayerChatEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (ChatEditorManager.map.isEmpty()) {
            return;
        }
        final Player player = event.getPlayer();
        if (!ChatEditorManager.map.containsKey(player.getUniqueId())) {
            return;
        }
        CMIScheduler.get().runTask(new Runnable() {
            @Override
            public void run() {
                ChatEditorManager.perform((CommandSender)player, event.getMessage());
            }
        });
        event.setCancelled(true);
        event.getRecipients().clear();
    }
}
