// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.listeners;

import lombok.Generated;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerResourcePackStatusEvent;
import ru.elementcraft.elementgift.managers.GiftManager;
import org.bukkit.event.Listener;

public class GiftListener implements Listener
{
    private final GiftManager giftManager;
    
    @EventHandler
    void onResourcePackStatusChange(final PlayerResourcePackStatusEvent event) {
        final Player player = event.getPlayer();
        final PlayerResourcePackStatusEvent.Status status = event.getStatus();
        this.giftManager.onResourcePackStatusChange(player, status);
    }
    
    @EventHandler
    void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.giftManager.onQuit(player);
    }
    
    @Generated
    public GiftListener(final GiftManager giftManager) {
        this.giftManager = giftManager;
    }
}
