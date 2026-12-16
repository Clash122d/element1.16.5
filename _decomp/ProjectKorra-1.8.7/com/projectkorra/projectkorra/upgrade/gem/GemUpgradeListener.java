// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.upgrade.gem;

import lombok.Generated;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.Listener;

public class GemUpgradeListener implements Listener
{
    private final GemUpgradeService gemUpgradeService;
    
    @EventHandler
    void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.gemUpgradeService.onQuit(player);
    }
    
    @Generated
    public GemUpgradeListener(final GemUpgradeService gemUpgradeService) {
        this.gemUpgradeService = gemUpgradeService;
    }
}
