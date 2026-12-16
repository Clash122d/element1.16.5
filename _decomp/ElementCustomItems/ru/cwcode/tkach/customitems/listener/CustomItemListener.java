// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.listener;

import ru.cwcode.tkach.customitems.data.items.CustomItem;
import org.bukkit.entity.Player;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import ru.cwcode.cwutils.block.BlockUtils;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import java.util.Collection;
import java.util.List;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.block.Block;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEvent;
import dev.lone.itemsadder.api.Events.CustomBlockInteractEvent;
import org.bukkit.event.block.BlockRedstoneEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.plugin.java.JavaPlugin;
import ru.cwcode.tkach.customitems.service.CustomItemService;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class CustomItemListener implements Listener
{
    CustomItemService customItemService;
    JavaPlugin plugin;
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onBlockPlace(final BlockPlaceEvent event) {
        this.handleRedstoneChange(event.getBlock());
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onRedstoneActivate(final BlockRedstoneEvent event) {
        if (event.getNewCurrent() > 0) {
            this.handleRedstoneChange(event.getBlock());
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onCustomBlockInteract(final CustomBlockInteractEvent event) {
        this.customItemService.findCustomBlock(event.getBlockClicked()).ifPresent(customItem -> customItem.handleCustomBlockInteract(event));
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    void onInteract(final PlayerInteractEvent event) {
        if (event.hasBlock() && event.useInteractedBlock() != Event.Result.DENY) {
            this.customItemService.findCustomBlock(event.getClickedBlock()).ifPresent(customItem -> customItem.handleEventOnBlock(event));
        }
        if (event.hasItem() && event.useItemInHand() != Event.Result.DENY) {
            final ItemStack item = event.getItem();
            if (this.hasCooldown(item, event.getPlayer())) {
                return;
            }
            this.customItemService.findCustomItem(item).ifPresent(customItem -> customItem.handleEvent(event));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onProjectileHit(final ProjectileHitEvent event) {
        final Block hitBlock = event.getHitBlock();
        if (hitBlock != null) {
            this.customItemService.findCustomBlock(hitBlock).ifPresent(customItem -> customItem.handleEventOnBlock(event));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onBlockExplode(final EntityExplodeEvent event) {
        List.copyOf((Collection<?>)event.blockList()).forEach(block -> this.customItemService.findCustomBlock(block).ifPresent(customItem -> customItem.handleExplodeOnBlock(event, block)));
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onBlockExplode(final BlockExplodeEvent event) {
        List.copyOf((Collection<?>)event.blockList()).forEach(block -> this.customItemService.findCustomBlock(block).ifPresent(customItem -> customItem.handleExplodeOnBlock(event, block)));
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onInteract(final PlayerInteractAtEntityEvent event) {
        final ItemStack item = event.getPlayer().getInventory().getItem(event.getHand());
        if (this.hasCooldown(item, event.getPlayer())) {
            return;
        }
        this.customItemService.findCustomItem(item).ifPresent(customItem -> customItem.handleEvent(event));
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    void onInteract(final BlockPlaceEvent event) {
        final ItemStack item = event.getItemInHand();
        if (this.hasCooldown(item, event.getPlayer())) {
            return;
        }
        this.customItemService.findCustomItem(item).ifPresent(customItem -> customItem.handleEvent(event));
    }
    
    private void handleRedstoneChange(final Block block) {
        for (final Block neighboringBlock : BlockUtils.neighboringBlocks(block)) {
            this.customItemService.findCustomBlock(neighboringBlock).ifPresent(customItem -> Bukkit.getScheduler().runTaskLater((Plugin)this.plugin, () -> {
                if (neighboringBlock.isBlockIndirectlyPowered()) {
                    customItem.handleRedstonePower(neighboringBlock);
                }
            }, 1L));
        }
    }
    
    private boolean hasCooldown(final ItemStack item, final Player player) {
        return item != null && player != null && player.hasCooldown(item.getType());
    }
}
