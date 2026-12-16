// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.listeners;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import me.jet315.antiafkpro.manager.PlayerController;
import org.bukkit.event.Listener;

public class ChatListener implements Listener
{
    private PlayerController playerController;
    
    public ChatListener(final PlayerController playerController) {
        this.playerController = playerController;
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onChat(final AsyncPlayerChatEvent asyncPlayerChatEvent) {
        final AFKPlayer afkPlayer = this.playerController.getAFKPlayer(asyncPlayerChatEvent.getPlayer());
        if (afkPlayer != null) {
            afkPlayer.setSecondsAFK(0);
        }
    }
}
