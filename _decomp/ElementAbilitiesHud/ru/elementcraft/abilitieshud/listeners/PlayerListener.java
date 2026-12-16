// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.listeners;

import org.bukkit.entity.Item;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.InventoryView;
import org.bukkit.entity.HumanEntity;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.abilitieshud.AbilitiesHud;
import org.bukkit.Bukkit;
import ru.cwcode.cwutils.event.DragType;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.PlayerInventory;
import ru.elementcraft.abilitieshud.BindingGui;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import ru.elementcraft.abilitieshud.utils.KorraUtils;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.inventory.InventoryAction;
import java.util.Set;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private static final Set<InventoryAction> AVAILABLE_ACTIONS;
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onChangeHeldItem(final PlayerItemHeldEvent event) {
        final Player player = event.getPlayer();
        final int activeSlot = event.getNewSlot();
        KorraUtils.sendHud(player, activeSlot);
    }
    
    @EventHandler
    public void onClick(final InventoryClickEvent event) {
        final InventoryHolder holder = event.getView().getTopInventory().getHolder();
        if (!(holder instanceof BindingGui)) {
            return;
        }
        final BindingGui gui = (BindingGui)holder;
        final Inventory clickedInventory = event.getClickedInventory();
        if (clickedInventory == null) {
            return;
        }
        final boolean isGuiItem = KorraUtils.isGuiItem(event.getCursor());
        final boolean isAvailableAction = PlayerListener.AVAILABLE_ACTIONS.contains(event.getAction());
        if (clickedInventory instanceof PlayerInventory && isAvailableAction && !isGuiItem) {
            return;
        }
        event.setCancelled(true);
        gui.onClick(event);
    }
    
    @EventHandler
    public void onDrag(final InventoryDragEvent event) {
        final HumanEntity whoClicked = event.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        final InventoryView view = event.getView();
        final InventoryHolder holder = view.getTopInventory().getHolder();
        if (!(holder instanceof BindingGui)) {
            return;
        }
        final BindingGui bindingGui = (BindingGui)holder;
        final DragType dragType = DragType.getDragType(event);
        final ItemStack cursorItem = event.getOldCursor();
        final boolean isGuiItem = KorraUtils.isGuiItem(cursorItem);
        if (!isGuiItem) {
            if (dragType != DragType.OWN_INVENTORY) {
                event.setCancelled(true);
            }
            return;
        }
        event.setCancelled(true);
        final boolean isBindingGuiInventory = dragType == DragType.INVENTORY;
        if (!isBindingGuiInventory) {
            bindingGui.updateInventory(true, true);
            return;
        }
        final int slot = (int)event.getInventorySlots().stream().findFirst().orElse(-1);
        if (slot < 45 || slot > 53) {
            return;
        }
        Bukkit.getScheduler().runTask((Plugin)AbilitiesHud.getInstance(), () -> view.setCursor((ItemStack)null));
        final int hotbarSlot = slot - 44;
        bindingGui.bind(player, cursorItem, hotbarSlot);
    }
    
    @EventHandler
    public void onClose(final InventoryCloseEvent event) {
        final InventoryView view = event.getView();
        if (!(view.getTopInventory().getHolder() instanceof BindingGui)) {
            return;
        }
        final ItemStack cursorItem = view.getCursor();
        final boolean isGuiItem = KorraUtils.isGuiItem(cursorItem);
        if (isGuiItem) {
            view.setCursor((ItemStack)null);
        }
    }
    
    @EventHandler
    public void onItemDrop(final PlayerDropItemEvent event) {
        final Item itemDrop = event.getItemDrop();
        final ItemStack itemStack = itemDrop.getItemStack();
        final boolean isGuiItem = KorraUtils.isGuiItem(itemStack);
        if (isGuiItem) {
            itemDrop.remove();
        }
    }
    
    static {
        AVAILABLE_ACTIONS = Set.of(new InventoryAction[] { InventoryAction.PICKUP_ONE, InventoryAction.PICKUP_SOME, InventoryAction.PICKUP_ALL, InventoryAction.PICKUP_HALF, InventoryAction.PLACE_ONE, InventoryAction.PLACE_SOME, InventoryAction.PLACE_ALL, InventoryAction.SWAP_WITH_CURSOR, InventoryAction.DROP_ONE_SLOT, InventoryAction.DROP_ALL_SLOT, InventoryAction.DROP_ONE_CURSOR, InventoryAction.DROP_ALL_CURSOR });
    }
}
