// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.secondhotbar;

import org.bukkit.inventory.ItemStack;
import java.util.List;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.config.GeneralConfig;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.Listener;

public class SecondHotbarListener implements Listener
{
    private final SecondHotbarService secondHotbarService;
    
    public SecondHotbarListener(final SecondHotbarService secondHotbarService) {
        this.secondHotbarService = secondHotbarService;
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    void onSwap(final PlayerSwapHandItemsEvent event) {
        final boolean isEnabled = GeneralConfig.getInstance().isSecondHotbarSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        final Player player = event.getPlayer();
        if (!player.isSneaking()) {
            return;
        }
        event.setCancelled(true);
        this.secondHotbarService.swap(player);
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onPlayerDeath(final PlayerDeathEvent event) {
        final boolean isEnabled = GeneralConfig.getInstance().isSecondHotbarSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        final Player player = event.getEntity();
        final List<ItemStack> itemsToKeep = event.getItemsToKeep();
        final List<ItemStack> drops = event.getDrops();
        this.secondHotbarService.onDeath(player, itemsToKeep, drops);
    }
}
