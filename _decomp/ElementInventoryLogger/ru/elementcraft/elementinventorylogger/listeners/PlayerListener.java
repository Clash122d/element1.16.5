// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementinventorylogger.listeners;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.block.DoubleChest;
import org.bukkit.block.Container;
import ru.elementcraft.clans.controller.ClanChestInventoryHolder;
import java.util.List;
import java.util.Iterator;
import org.bukkit.inventory.InventoryView;
import java.util.ArrayList;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.HumanEntity;
import ru.elementcraft.elementpklogger.LogEntry;
import ru.elementcraft.elementinventorylogger.EILLogEntry;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.elementcraft.elementpklogger.SimpleLogger;
import ru.elementcraft.elementinventorylogger.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private static final int OUTSIDE = -999;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final SimpleLogger simpleLogger;
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onInventoryClickEvent(final InventoryClickEvent e) {
        if (!((Configuration)this.configurationProvider.get()).isEnabled()) {
            return;
        }
        final HumanEntity whoClicked = e.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        final InventoryAction inventoryAction = e.getAction();
        if (inventoryAction == InventoryAction.NOTHING) {
            return;
        }
        if (inventoryAction != InventoryAction.MOVE_TO_OTHER_INVENTORY && inventoryAction != InventoryAction.COLLECT_TO_CURSOR && inventoryAction != InventoryAction.UNKNOWN) {
            Inventory inventory;
            try {
                inventory = getInventory(e.getView(), e.getRawSlot());
            }
            catch (final Exception ex) {
                return;
            }
            if (!isCorrectContainer(e.getWhoClicked(), inventory)) {
                return;
            }
        }
        else {
            final Inventory inventory = e.getInventory();
            if (!isCorrectContainer(e.getWhoClicked(), inventory)) {
                return;
            }
        }
        Inventory inventory = e.getInventory();
        if (inventory == null) {
            return;
        }
        ItemStack item = e.getCursor();
        if (item == null || item.getType() == Material.AIR) {
            item = e.getCurrentItem();
            if (item == null || item.getType() == Material.AIR) {
                final Inventory tmp = getInventory(e.getView(), e.getRawSlot());
                if (tmp != null) {
                    item = tmp.getItem(e.getSlot());
                }
            }
        }
        final EILLogEntry logEntry = new EILLogEntry(System.currentTimeMillis(), player.getName(), inventory.getType(), inventory.getHolder(), e.getAction().toString() + ":" + e.getClick().toString(), itemStackToString(item), player.getLocation());
        this.simpleLogger.writeLog((LogEntry)logEntry);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onInventoryDragEvent(final InventoryDragEvent e) {
        if (!((Configuration)this.configurationProvider.get()).isEnabled()) {
            return;
        }
        final HumanEntity whoClicked = e.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        boolean movedItem = false;
        final InventoryView inventoryView = e.getView();
        for (final Integer slot : e.getRawSlots()) {
            final Inventory inventory = getInventory(inventoryView, slot);
            if (inventory == null) {
                continue;
            }
            if (isCorrectContainer(e.getWhoClicked(), inventory)) {
                movedItem = true;
                break;
            }
        }
        if (!movedItem) {
            return;
        }
        final Inventory inventory2 = e.getInventory();
        if (inventory2 == null) {
            return;
        }
        final List<ItemStack> items = new ArrayList<ItemStack>();
        final ItemStack cursor = e.getCursor();
        if (cursor != null && cursor.getType() != Material.AIR) {
            items.add(cursor);
        }
        items.addAll(e.getNewItems().values());
        for (final ItemStack item : items) {
            final EILLogEntry logEntry = new EILLogEntry(System.currentTimeMillis(), player.getName(), inventory2.getType(), inventory2.getHolder(), e.getType().toString(), itemStackToString(item), player.getLocation());
            this.simpleLogger.writeLog((LogEntry)logEntry);
        }
    }
    
    private static boolean isCorrectContainer(final HumanEntity humanEntity, final Inventory inventory) {
        if (inventory == null) {
            return false;
        }
        final InventoryHolder inventoryHolder = inventory.getHolder();
        return inventoryHolder != null && (inventoryHolder instanceof ClanChestInventoryHolder || inventoryHolder instanceof Container || inventoryHolder instanceof DoubleChest || inventory.equals(humanEntity.getEnderChest()));
    }
    
    private static Inventory getInventory(final InventoryView view, final int rawSlot) {
        if (rawSlot == -999 || rawSlot == -1) {
            return null;
        }
        Preconditions.checkArgument(rawSlot >= 0, "Negative, non outside slot %s", rawSlot);
        Preconditions.checkArgument(rawSlot < view.countSlots(), "Slot %s greater than inventory slot count", rawSlot);
        if (rawSlot < view.getTopInventory().getSize()) {
            return view.getTopInventory();
        }
        return view.getBottomInventory();
    }
    
    private static String itemStackToString(final ItemStack itemStack) {
        if (itemStack == null) {
            return "AIR";
        }
        return String.valueOf(itemStack.getType()) + ":" + itemStack.getDurability() + " x" + itemStack.getAmount();
    }
    
    @Generated
    public PlayerListener(final ConfigurationProvider<Configuration> configurationProvider, final SimpleLogger simpleLogger) {
        this.configurationProvider = configurationProvider;
        this.simpleLogger = simpleLogger;
    }
}
