// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.upgrade.joinreward;

import lombok.Generated;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.Listener;

public class JoinRewardUpgradeListener implements Listener
{
    private final JoinRewardUpgradeService joinRewardUpgradeService;
    
    @EventHandler
    void onWorldChange(final PlayerChangedWorldEvent event) {
        final Player player = event.getPlayer();
        final World world = player.getWorld();
        this.joinRewardUpgradeService.onWorldChange(player, world);
    }
    
    @EventHandler
    void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.joinRewardUpgradeService.onQuit(player);
    }
    
    @Generated
    public JoinRewardUpgradeListener(final JoinRewardUpgradeService joinRewardUpgradeService) {
        this.joinRewardUpgradeService = joinRewardUpgradeService;
    }
}
