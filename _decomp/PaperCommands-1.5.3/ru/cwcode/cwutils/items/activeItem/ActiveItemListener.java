// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items.activeItem;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.EventHandler;
import java.util.Optional;
import org.bukkit.event.Cancellable;
import ru.cwcode.cwutils.collections.EnumUtils;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.UUID;
import java.util.HashSet;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.Listener;

public class ActiveItemListener implements Listener
{
    JavaPlugin plugin;
    HashSet<UUID> dropsToCancelInteractEventOMGwhyImDoingThat;
    
    public ActiveItemListener(final JavaPlugin plugin) {
        this.dropsToCancelInteractEventOMGwhyImDoingThat = new HashSet<UUID>();
        this.plugin = plugin;
    }
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    @EventHandler
    void onInteract(final PlayerInteractEvent event) {
        if (this.dropsToCancelInteractEventOMGwhyImDoingThat.remove(event.getPlayer().getUniqueId())) {
            return;
        }
        if (event.getItem() == null || event.getItem().getType().isAir()) {
            return;
        }
        final Optional<ItemAction> action = EnumUtils.getEnumInstance(ItemAction.values(), event.getAction().name());
        if (action.isEmpty()) {
            return;
        }
        ActiveItemRegistry.perform(this.plugin, new ItemActionEvent(event.getPlayer(), event.getItem(), action.get(), (Cancellable)event, event.getHand()));
    }
    
    @EventHandler
    void onDropItem(final PlayerDropItemEvent event) {
        this.dropsToCancelInteractEventOMGwhyImDoingThat.add(event.getPlayer().getUniqueId());
        ActiveItemRegistry.perform(this.plugin, new ItemActionEvent(event.getPlayer(), event.getItemDrop().getItemStack(), ItemAction.DROP_ITEM_EVENT, (Cancellable)event));
    }
    
    @EventHandler
    void onInventoryClick(final InventoryClickEvent event) {
        if (event.getCurrentItem() == null || event.getCurrentItem().getType().isAir()) {
            return;
        }
        Optional<ItemAction> action = EnumUtils.getEnumInstance(ItemAction.values(), event.getAction().name());
        if (action.isEmpty()) {
            return;
        }
        ActiveItemRegistry.perform(this.plugin, new ItemActionEvent((Player)event.getWhoClicked(), event.getCurrentItem(), action.get(), (Cancellable)event));
        action = EnumUtils.getEnumInstance(ItemAction.values(), event.getClick().name());
        if (action.isEmpty()) {
            return;
        }
        ActiveItemRegistry.perform(this.plugin, new ItemActionEvent((Player)event.getWhoClicked(), event.getCurrentItem(), action.get(), (Cancellable)event));
    }
}
