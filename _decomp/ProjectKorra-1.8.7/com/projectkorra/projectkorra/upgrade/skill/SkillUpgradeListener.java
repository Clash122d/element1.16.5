// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.upgrade.skill;

import lombok.Generated;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;

public class SkillUpgradeListener implements Listener
{
    private final SkillUpgradeService skillUpgradeService;
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        this.skillUpgradeService.onJoin(player);
    }
    
    @EventHandler
    void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        this.skillUpgradeService.onQuit(player);
    }
    
    @Generated
    public SkillUpgradeListener(final SkillUpgradeService skillUpgradeService) {
        this.skillUpgradeService = skillUpgradeService;
    }
}
