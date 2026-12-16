// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.listeners;

import java.util.Iterator;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.objectholders.Scheduler;
import com.loohp.imageframe.utils.ModernEventsUtils;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.entity.Item;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemFrame;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import com.loohp.imageframe.nms.NMS;
import java.util.Collection;
import java.util.function.IntFunction;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.Inventory;
import org.bukkit.map.MapView;
import org.bukkit.event.Event;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import com.loohp.imageframe.ImageFrame;
import com.loohp.imageframe.utils.MapUtils;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.Listener;

public class Events implements Listener
{
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onClick(final InventoryClickEvent event) {
        final ItemStack currentItem = event.getCurrentItem();
        final MapView currentMapView = MapUtils.getItemMapView(currentItem);
        if (currentMapView != null && ImageFrame.imageMapManager.isMapDeleted(currentMapView) && !ImageFrame.exemptMapIdsFromDeletion.satisfies(currentMapView.getId())) {
            event.setCurrentItem(new ItemStack(Material.MAP, currentItem.getAmount()));
        }
        final boolean isClickingTop = event.getView().getTopInventory().equals((Object)event.getClickedInventory());
        final boolean isClickingBottom = event.getView().getBottomInventory().equals((Object)event.getClickedInventory());
        final Inventory inventory = event.getView().getTopInventory();
        switch (inventory.getType()) {
            case CRAFTING: {
                final int i;
                if (event.getClickedInventory() != null && InventoryType.CRAFTING.equals((Object)event.getClickedInventory().getType()) && (this.isCombinedMaps(event.getCursor()) || (isClickingBottom && event.isShiftClick() && this.isCombinedMaps(event.getCurrentItem())) || (isClickingTop && event.getHotbarButton() != -1 && this.isCombinedMaps(event.getWhoClicked().getInventory().getItem(event.getHotbarButton()))) || (isClickingTop && event.getClick().equals((Object)ClickType.SWAP_OFFHAND) && this.isCombinedMaps(event.getWhoClicked().getEquipment().getItemInOffHand())) || this.containsCombinedMaps(i -> event.getView().getItem(i), 5))) {
                    event.setResult(Event.Result.DENY);
                    break;
                }
                break;
            }
            case WORKBENCH: {
                int i = 0;
                if ((isClickingTop && this.isCombinedMaps(event.getCursor())) || (isClickingBottom && event.isShiftClick() && this.isCombinedMaps(event.getCurrentItem())) || (isClickingTop && event.getHotbarButton() != -1 && this.isCombinedMaps(event.getWhoClicked().getInventory().getItem(event.getHotbarButton()))) || (isClickingTop && event.getClick().equals((Object)ClickType.SWAP_OFFHAND) && this.isCombinedMaps(event.getWhoClicked().getEquipment().getItemInOffHand())) || this.containsCombinedMaps(i -> event.getView().getItem(i), 10)) {
                    event.setResult(Event.Result.DENY);
                    break;
                }
                if (event.getRawSlot() != 0) {
                    break;
                }
                final ItemStack map = event.getView().getItem(5);
                final MapView mapView = MapUtils.getItemMapView(map);
                if (mapView == null) {
                    return;
                }
                if (ImageFrame.imageMapManager.getFromMapView(mapView) == null) {
                    return;
                }
                int count = 0;
                for (i = 1; i <= 9; ++i) {
                    if (i != 5) {
                        final ItemStack itemStack = event.getView().getItem(i);
                        if (itemStack != null && itemStack.getType().equals((Object)Material.PAPER)) {
                            ++count;
                        }
                    }
                }
                if (count >= 8) {
                    event.setResult(Event.Result.DENY);
                }
                break;
            }
            case CRAFTER: {
                final int i;
                if ((isClickingTop && this.isCombinedMaps(event.getCursor())) || (isClickingBottom && event.isShiftClick() && this.isCombinedMaps(event.getCurrentItem())) || (isClickingTop && event.getHotbarButton() != -1 && this.isCombinedMaps(event.getWhoClicked().getInventory().getItem(event.getHotbarButton()))) || (isClickingTop && event.getClick().equals((Object)ClickType.SWAP_OFFHAND) && this.isCombinedMaps(event.getWhoClicked().getEquipment().getItemInOffHand())) || this.containsCombinedMaps(i -> event.getView().getItem(i), 9)) {
                    event.setResult(Event.Result.DENY);
                    break;
                }
                break;
            }
            case CARTOGRAPHY: {
                final int i;
                if ((isClickingTop && this.isCombinedMaps(event.getCursor())) || (isClickingBottom && event.isShiftClick() && this.isCombinedMaps(event.getCurrentItem())) || (isClickingTop && event.getHotbarButton() != -1 && this.isCombinedMaps(event.getWhoClicked().getInventory().getItem(event.getHotbarButton()))) || (isClickingTop && event.getClick().equals((Object)ClickType.SWAP_OFFHAND) && this.isCombinedMaps(event.getWhoClicked().getEquipment().getItemInOffHand())) || this.containsCombinedMaps(i -> event.getView().getItem(i), 3)) {
                    event.setResult(Event.Result.DENY);
                    break;
                }
                if (event.getRawSlot() != 2) {
                    break;
                }
                final ItemStack map = event.getView().getItem(0);
                final MapView mapView = MapUtils.getItemMapView(map);
                if (mapView == null) {
                    return;
                }
                if (ImageFrame.imageMapManager.getFromMapView(mapView) == null) {
                    return;
                }
                final ItemStack item = event.getView().getItem(1);
                if (item == null) {
                    return;
                }
                if (item.getType().equals((Object)Material.PAPER) || item.getType().equals((Object)Material.GLASS_PANE)) {
                    event.setResult(Event.Result.DENY);
                    break;
                }
                break;
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDrag(final InventoryDragEvent event) {
        final Inventory inventory = event.getView().getTopInventory();
        final int size = inventory.getSize();
        if ((inventory.getType().equals((Object)InventoryType.WORKBENCH) || inventory.getType().equals((Object)InventoryType.CARTOGRAPHY)) && this.containsCombinedMaps(event.getNewItems().values()) && event.getNewItems().keySet().stream().anyMatch(i -> i < size)) {
            event.setResult(Event.Result.DENY);
        }
    }
    
    public boolean containsCombinedMaps(final IntFunction<ItemStack> slotAccess, final int size) {
        return this.containsCombinedMaps(slotAccess, 0, size);
    }
    
    public boolean containsCombinedMaps(final IntFunction<ItemStack> slotAccess, final int begin, final int size) {
        for (int i = begin; i < size; ++i) {
            final ItemStack itemStack = slotAccess.apply(i);
            if (this.isCombinedMaps(itemStack)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean containsCombinedMaps(final Collection<ItemStack> itemStacks) {
        return itemStacks.stream().anyMatch(itemStack -> this.isCombinedMaps(itemStack));
    }
    
    public boolean isCombinedMaps(final ItemStack itemStack) {
        return itemStack != null && itemStack.getType().equals((Object)Material.PAPER) && NMS.getInstance().getCombinedMapItemInfo(itemStack) != null;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerSwitchSlot(final PlayerItemHeldEvent event) {
        final Inventory inventory = (Inventory)event.getPlayer().getInventory();
        final int slot = event.getNewSlot();
        final ItemStack currentItem = inventory.getItem(slot);
        final MapView currentMapView = MapUtils.getItemMapView(currentItem);
        if (currentMapView != null && ImageFrame.imageMapManager.isMapDeleted(currentMapView) && !ImageFrame.exemptMapIdsFromDeletion.satisfies(currentMapView.getId())) {
            inventory.setItem(slot, new ItemStack(Material.MAP, currentItem.getAmount()));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerInteract(final PlayerInteractEvent event) {
        if (event.getAction().equals((Object)Action.PHYSICAL)) {
            return;
        }
        final EntityEquipment equipment = event.getPlayer().getEquipment();
        final EquipmentSlot hand = event.getHand();
        if (hand == null) {
            return;
        }
        final ItemStack currentItem = equipment.getItem(hand);
        final MapView currentMapView = MapUtils.getItemMapView(currentItem);
        if (currentMapView != null && ImageFrame.imageMapManager.isMapDeleted(currentMapView) && !ImageFrame.exemptMapIdsFromDeletion.satisfies(currentMapView.getId())) {
            equipment.setItem(hand, new ItemStack(Material.MAP, currentItem.getAmount()));
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerInteractEntity(final PlayerInteractEntityEvent event) {
        final EntityEquipment equipment = event.getPlayer().getEquipment();
        final EquipmentSlot hand = event.getHand();
        final ItemStack currentItem = equipment.getItem(hand);
        final MapView currentMapView = MapUtils.getItemMapView(currentItem);
        if (currentMapView != null && ImageFrame.imageMapManager.isMapDeleted(currentMapView) && !ImageFrame.exemptMapIdsFromDeletion.satisfies(currentMapView.getId())) {
            equipment.setItem(hand, new ItemStack(Material.MAP, currentItem.getAmount()));
        }
        final Entity entity = event.getRightClicked();
        if (entity instanceof ItemFrame) {
            final ItemFrame itemFrame = (ItemFrame)entity;
            final ItemStack itemStack = itemFrame.getItem();
            final MapView mapView = MapUtils.getItemMapView(itemStack);
            if (mapView != null && ImageFrame.imageMapManager.isMapDeleted(mapView) && !ImageFrame.exemptMapIdsFromDeletion.satisfies(mapView.getId())) {
                itemFrame.setItem(new ItemStack(Material.MAP, itemStack.getAmount()), false);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityDamage(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof ItemFrame) {
            final ItemFrame itemFrame = (ItemFrame)entity;
            final ItemStack itemStack = itemFrame.getItem();
            final MapView mapView = MapUtils.getItemMapView(itemStack);
            if (mapView != null && ImageFrame.imageMapManager.isMapDeleted(mapView) && !ImageFrame.exemptMapIdsFromDeletion.satisfies(mapView.getId())) {
                itemFrame.setItem(new ItemStack(Material.MAP, itemStack.getAmount()), false);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityPickupItem(final EntityPickupItemEvent event) {
        final Item item = event.getItem();
        final ItemStack currentItem = item.getItemStack();
        final MapView currentMapView = MapUtils.getItemMapView(currentItem);
        if (currentMapView != null && ImageFrame.imageMapManager.isMapDeleted(currentMapView) && !ImageFrame.exemptMapIdsFromDeletion.satisfies(currentMapView.getId())) {
            item.setItemStack(new ItemStack(Material.MAP, currentItem.getAmount()));
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onChunkLoad(final ChunkLoadEvent event) {
        if (ModernEventsUtils.modernEventsExists()) {
            return;
        }
        for (final Entity entity : event.getChunk().getEntities()) {
            if (entity instanceof ItemFrame) {
                final ItemFrame itemFrame = (ItemFrame)entity;
                final ItemStack itemStack = itemFrame.getItem();
                final MapView mapView = MapUtils.getItemMapView(itemStack);
                if (mapView != null && ImageFrame.imageMapManager.isMapDeleted(mapView) && !ImageFrame.exemptMapIdsFromDeletion.satisfies(mapView.getId())) {
                    Scheduler.runTask((Plugin)ImageFrame.plugin, () -> itemFrame.setItem(new ItemStack(Material.MAP, itemStack.getAmount()), false), (Entity)itemFrame);
                }
            }
        }
    }
    
    public static class ModernEvents implements Listener
    {
        @EventHandler(priority = EventPriority.NORMAL)
        public void onEntityLoad(final EntitiesLoadEvent event) {
            for (final Entity entity : event.getEntities()) {
                if (entity instanceof ItemFrame) {
                    final ItemFrame itemFrame = (ItemFrame)entity;
                    final ItemStack itemStack = itemFrame.getItem();
                    final MapView mapView = MapUtils.getItemMapView(itemStack);
                    if (mapView == null || !ImageFrame.imageMapManager.isMapDeleted(mapView) || ImageFrame.exemptMapIdsFromDeletion.satisfies(mapView.getId())) {
                        continue;
                    }
                    Scheduler.runTask((Plugin)ImageFrame.plugin, () -> itemFrame.setItem(new ItemStack(Material.MAP, itemStack.getAmount()), false), (Entity)itemFrame);
                }
            }
        }
    }
}
