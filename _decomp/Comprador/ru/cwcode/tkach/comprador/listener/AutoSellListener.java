// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.listener;

import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.EventHandler;
import ru.cwcode.tkach.comprador.data.player.SellItemData;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.comprador.data.player.PlayerData;
import org.bukkit.event.block.BlockDropItemEvent;
import ru.cwcode.tkach.comprador.config.Properties;
import ru.cwcode.tkach.comprador.service.SellService;
import ru.cwcode.tkach.comprador.service.AutoSellAreaService;
import ru.cwcode.tkach.comprador.service.PlayerDataService;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class AutoSellListener implements Listener
{
    private PlayerDataService playerDataService;
    private AutoSellAreaService autoSellAreaService;
    private SellService sellService;
    private Properties properties;
    
    @EventHandler(ignoreCancelled = true)
    void onBlockDrops(final BlockDropItemEvent event) {
        if (!this.properties.isAutoSellOnBlockBreak()) {
            return;
        }
        final PlayerData playerData = this.playerDataService.getPlayerData(event.getPlayer());
        if (!this.autoSellAreaService.isInAutoSellArea(event.getPlayer())) {
            return;
        }
        event.getItems().removeIf(item -> {
            final ItemStack itemStack = item.getItemStack();
            final SellItemData sellItemData = playerData.getSellItemData(itemStack.getType());
            return sellItemData.isAutoSellEnabled() && this.sellService.autoSell(event.getPlayer(), itemStack);
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onDropPickup(final EntityPickupItemEvent event) {
        final LivingEntity entity = event.getEntity();
        if (!(entity instanceof Player)) {
            return;
        }
        final Player player = (Player)entity;
        final PlayerData playerData = this.playerDataService.getPlayerData(player);
        if (!this.autoSellAreaService.isInAutoSellArea(player)) {
            return;
        }
        final ItemStack itemStack = event.getItem().getItemStack();
        final SellItemData sellItemData = playerData.getSellItemData(itemStack.getType());
        if (sellItemData.isAutoSellEnabled() && this.sellService.autoSell(player, itemStack)) {
            event.getItem().remove();
            event.setCancelled(true);
        }
    }
}
