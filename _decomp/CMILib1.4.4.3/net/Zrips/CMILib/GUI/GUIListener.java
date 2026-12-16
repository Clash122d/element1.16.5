// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.GUI;

import org.bukkit.event.player.PlayerPickupItemEvent;
import java.util.Collection;
import java.util.Set;
import java.util.Map;
import org.bukkit.event.inventory.InventoryDragEvent;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.event.inventory.ClickType;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import net.Zrips.CMILib.NBT.CMINBT;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryCloseEvent;
import java.util.UUID;
import java.util.HashMap;
import net.Zrips.CMILib.CMILib;
import org.bukkit.event.Listener;

public class GUIListener implements Listener
{
    CMILib plugin;
    private HashMap<UUID, Long> LastClick;
    
    public GUIListener(final CMILib plugin) {
        this.LastClick = new HashMap<UUID, Long>();
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onNormalInventoryClose(final InventoryCloseEvent event) {
        final Player player = (Player)event.getPlayer();
        if (this.plugin.getGUIManager().isOpenedGui(player) && this.plugin.getGUIManager().removePlayer(player)) {
            player.updateInventory();
            clearIconItems(player);
        }
    }
    
    private static void clearIconItems(final Player player) {
        for (final ItemStack one : player.getInventory().getContents()) {
            final CMINBT nbt = new CMINBT(one);
            final String res = nbt.getString("CMIGUIIcon");
            if (res != null) {
                if (res.equalsIgnoreCase("LIProtection")) {
                    player.getInventory().remove(one);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onPlayerDeathEvent(final PlayerDeathEvent event) {
        if (event.getEntity() == null) {
            return;
        }
        clearIconItems(event.getEntity());
    }
    
    private boolean canClickByTimer(final UUID uuid) {
        final Long time = this.LastClick.get(uuid);
        if (time == null) {
            this.LastClick.put(uuid, System.currentTimeMillis());
            return true;
        }
        if (time + 51L > System.currentTimeMillis()) {
            this.LastClick.put(uuid, System.currentTimeMillis());
            return false;
        }
        this.LastClick.put(uuid, System.currentTimeMillis());
        return true;
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onInventoryClickLog(final InventoryClickEvent event) {
        final Player player = (Player)event.getWhoClicked();
        if (!this.plugin.getGUIManager().isOpenedGui(player)) {
            return;
        }
        final CMIGui gui = this.plugin.getGUIManager().getGui(player);
        if (!gui.isClickLogging()) {
            return;
        }
        if (gui.isAllowShift() && event.getAction().equals((Object)InventoryAction.MOVE_TO_OTHER_INVENTORY) && (event.getClickedInventory() == null || event.getClickedInventory().getType().equals((Object)InventoryType.PLAYER))) {
            return;
        }
        try {
            gui.addClickLog((event.getClickedInventory() == null) ? null : event.getClickedInventory().getType(), event.isCancelled(), event.getClick(), event.getAction(), event.getCurrentItem(), event.getCursor(), event.getSlot());
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onInventoryOpenEvent(final InventoryOpenEvent event) {
        if (!(event.getPlayer() instanceof Player)) {
            return;
        }
        clearIconItems((Player)event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onItemDrop(final PlayerDropItemEvent event) {
        final Player player = event.getPlayer();
        if (this.plugin.getGUIManager().isOpenedGui(player)) {
            event.setCancelled(true);
        }
        final ItemStack one = event.getItemDrop().getItemStack();
        final CMINBT nbt = new CMINBT(one);
        final String res = nbt.getString("CMIGUIIcon");
        if (res == null || !res.equalsIgnoreCase("LIProtection")) {
            return;
        }
        event.setCancelled(true);
        clearIconItems(player);
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onInventoryClick(final InventoryClickEvent event) {
        if (event.isCancelled() && !event.getWhoClicked().getGameMode().toString().equalsIgnoreCase("Spectator")) {
            return;
        }
        final Player player = (Player)event.getWhoClicked();
        if (!this.plugin.getGUIManager().isOpenedGui(player)) {
            return;
        }
        final CMIGui gui = this.plugin.getGUIManager().getGui(player);
        if (player.isSleeping()) {
            player.closeInventory();
            event.setCancelled(true);
            return;
        }
        if (event.getAction().toString().equalsIgnoreCase("HOTBAR_SWAP") || event.getAction().toString().equalsIgnoreCase("HOTBAR_MOVE_AND_READD")) {
            final ItemStack iioh = CMILib.getInstance().getReflectionManager().getItemInOffHand(player);
            event.setCancelled(true);
            CMIScheduler.get().runTaskLater(() -> {
                try {
                    player.getInventory().setItemInOffHand(iioh);
                    player.updateInventory();
                }
                catch (final Throwable t) {}
                return;
            }, 1L);
        }
        if (event.getClick() == ClickType.DOUBLE_CLICK || event.getHotbarButton() != -1) {
            event.setCancelled(true);
            return;
        }
        if (!gui.isAllowShift() && event.isShiftClick()) {
            event.setCancelled(true);
        }
        if (event.isShiftClick() && gui.isNoItemPlacement(GUIManager.InvType.Gui) && !event.getClickedInventory().equals(gui.getInv())) {
            event.setCancelled(true);
        }
        if (!event.getAction().equals((Object)InventoryAction.PICKUP_ALL) && !event.getAction().equals((Object)InventoryAction.PICKUP_ONE) && !event.getAction().equals((Object)InventoryAction.PICKUP_HALF) && !event.getAction().equals((Object)InventoryAction.PICKUP_SOME) && !event.getAction().equals((Object)InventoryAction.PLACE_ALL) && !event.getAction().equals((Object)InventoryAction.PLACE_ONE) && !event.getAction().equals((Object)InventoryAction.PLACE_SOME) && !gui.isAllowShift() && !event.getAction().equals((Object)InventoryAction.MOVE_TO_OTHER_INVENTORY)) {
            event.setCancelled(true);
        }
        if (!gui.isAllowPickUpAll() && !this.canClickByTimer(player.getUniqueId())) {
            event.setCancelled(true);
            return;
        }
        final List<Integer> buttons = new ArrayList<Integer>();
        buttons.add(event.getRawSlot());
        if (!this.plugin.getGUIManager().canClick(player, buttons, event.getCursor())) {
            event.setCancelled(true);
            if (GUIManager.usePackets) {
                CMIScheduler.get().runTaskLater(() -> player.setItemOnCursor(player.getItemOnCursor()), 1L);
            }
            gui.updateButtons();
        }
        if (this.plugin.getGUIManager().isLockedPart(player, buttons)) {
            event.setCancelled(true);
            if (GUIManager.usePackets) {
                CMIScheduler.get().runTaskLater(() -> player.setItemOnCursor(player.getItemOnCursor()), 1L);
            }
        }
        if (this.plugin.getGUIManager().isLockedPart(player, buttons, event.getCursor())) {
            event.setCancelled(true);
            if (GUIManager.usePackets) {
                CMIScheduler.get().runTaskLater(() -> player.setItemOnCursor(player.getItemOnCursor()), 1L);
            }
        }
        final InventoryAction action = event.getAction();
        if (!gui.isAllowMoveAll() && action.equals((Object)InventoryAction.MOVE_TO_OTHER_INVENTORY)) {
            GUIManager.limit.remove(player.getUniqueId());
        }
        final boolean click = this.plugin.getGUIManager().processClick(player, event.getCurrentItem(), buttons, this.plugin.getGUIManager().getClickType(event.isLeftClick(), event.isShiftClick(), action, event.getClick()));
        if (!click) {
            event.setCancelled(true);
            return;
        }
        if (!event.isCancelled() && gui.isAllowShift() && event.getAction().equals((Object)InventoryAction.MOVE_TO_OTHER_INVENTORY) && event.getClickedInventory().getType().equals((Object)InventoryType.PLAYER)) {
            event.setCancelled(true);
            final ItemStack item = event.getCurrentItem().clone();
            for (int i = 0; i < gui.getInvSize().getFields(); ++i) {
                final CMIGuiButton b = gui.getButtons().get(i);
                if ((b == null || (!b.isLocked() && b.getItem() == null)) && gui.getInv().getItem(i) == null && i < gui.getInv().getSize()) {
                    if (gui.isClickLogging()) {
                        try {
                            gui.addClickLog((event.getClickedInventory() == null) ? null : event.getClickedInventory().getType(), event.isCancelled(), event.getClick(), event.getAction(), event.getCurrentItem(), event.getCursor(), event.getSlot());
                        }
                        catch (final Throwable e) {
                            e.printStackTrace();
                        }
                    }
                    gui.getInv().setItem(i, item);
                    player.getInventory().setItem(event.getSlot(), (ItemStack)null);
                    event.setCurrentItem((ItemStack)null);
                    break;
                }
            }
        }
        clearIconItems(player);
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onInventoryDragEventLog(final InventoryDragEvent event) {
        final Player player = (Player)event.getWhoClicked();
        if (!this.plugin.getGUIManager().isOpenedGui(player)) {
            return;
        }
        if (player.isSleeping()) {
            player.closeInventory();
            event.setCancelled(true);
            return;
        }
        final CMIGui gui = this.plugin.getGUIManager().getGui(player);
        if (!gui.isClickLogging()) {
            return;
        }
        try {
            gui.addClickLog(event.getInventory().getType(), event.isCancelled(), event.getCursor(), event.getNewItems(), event.getInventorySlots(), event.getType());
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onInventoryMove(final InventoryDragEvent event) {
        if (event.isCancelled() && !event.getWhoClicked().getGameMode().toString().equalsIgnoreCase("Spectator")) {
            return;
        }
        final Player player = (Player)event.getWhoClicked();
        if (!this.plugin.getGUIManager().isOpenedGui(player)) {
            return;
        }
        final CMIGui gui = this.plugin.getGUIManager().getGui(player);
        if (!gui.isAllowPickUpAll() && !this.canClickByTimer(player.getUniqueId())) {
            event.setCancelled(true);
            return;
        }
        final List<Integer> buttons = new ArrayList<Integer>();
        buttons.addAll(event.getRawSlots());
        if (!this.plugin.getGUIManager().canClick(player, buttons, event.getCursor())) {
            event.setCancelled(true);
        }
        if (this.plugin.getGUIManager().isLockedPart(player, buttons, event.getCursor())) {
            event.setCancelled(true);
        }
        this.plugin.getGUIManager().processClick(player, buttons, this.plugin.getGUIManager().getClickType(true, false, null, null));
        clearIconItems(player);
    }
    
    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void PlayerPickupItemEvent(final PlayerPickupItemEvent event) {
        final Player player = event.getPlayer();
        if (!this.plugin.getGUIManager().isOpenedGui(player)) {
            return;
        }
        final CMIGui gui = this.plugin.getGUIManager().getGui(player);
        if (!gui.isAllowItemPickup()) {
            event.setCancelled(true);
            event.getItem().setPickupDelay((event.getItem().getPickupDelay() < 20) ? 20 : event.getItem().getPickupDelay());
        }
    }
}
