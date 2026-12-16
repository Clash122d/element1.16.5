// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.samjakob.spigui.menu;

import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.inventory.InventoryView;
import org.bukkit.event.inventory.InventoryCloseEvent;
import java.util.Set;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.buttons.SGButton;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.toolbar.SGToolbarBuilder;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.toolbar.SGToolbarButtonType;
import org.bukkit.event.Event;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Objects;
import org.bukkit.inventory.Inventory;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.SpiGUI;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.Listener;

public class SGMenuListener implements Listener
{
    private final JavaPlugin owner;
    private final SpiGUI spiGUI;
    
    public SGMenuListener(final JavaPlugin owner, final SpiGUI spiGUI) {
        this.owner = owner;
        this.spiGUI = spiGUI;
    }
    
    private static boolean shouldIgnoreInventoryEvent(final Inventory inventory) {
        return inventory == null || inventory.getHolder() == null || !(inventory.getHolder() instanceof SGMenu);
    }
    
    public static boolean willHandleInventoryEvent(final JavaPlugin plugin, final Inventory inventory) {
        return !shouldIgnoreInventoryEvent(inventory) && Objects.equals(((SGMenu)inventory.getHolder()).getOwner(), plugin);
    }
    
    @EventHandler
    public void onInventoryClick(final InventoryClickEvent event) {
        if (shouldIgnoreInventoryEvent(event.getClickedInventory())) {
            return;
        }
        final SGMenu clickedGui = (SGMenu)event.getClickedInventory().getHolder();
        if (clickedGui.getPermittedMenuClickTypes().stream().noneMatch(type -> type == event.getClick())) {
            event.setResult(Event.Result.DENY);
            return;
        }
        if (clickedGui.getBlockedMenuActions().stream().anyMatch(action -> action == event.getAction())) {
            event.setResult(Event.Result.DENY);
        }
        if (!clickedGui.getOwner().equals((Object)this.owner)) {
            return;
        }
        final boolean shouldCancel = (clickedGui.areDefaultInteractionsBlocked() != null && clickedGui.areDefaultInteractionsBlocked()) || this.spiGUI.areDefaultInteractionsBlocked();
        if (shouldCancel) {
            event.setResult(Event.Result.DENY);
        }
        if (event.getSlot() > clickedGui.getPageSize()) {
            final int offset = event.getSlot() - clickedGui.getPageSize();
            SGToolbarBuilder paginationButtonBuilder = this.spiGUI.getDefaultToolbarBuilder();
            if (clickedGui.getToolbarBuilder() != null) {
                paginationButtonBuilder = clickedGui.getToolbarBuilder();
            }
            final SGToolbarButtonType buttonType = SGToolbarButtonType.getDefaultForSlot(offset);
            final SGButton paginationButton = paginationButtonBuilder.buildToolbarButton(offset, clickedGui.getCurrentPage(), buttonType, clickedGui);
            if (paginationButton != null) {
                paginationButton.getListener().onClick(event);
            }
            return;
        }
        if (clickedGui.isStickiedSlot(event.getSlot())) {
            final SGButton button = clickedGui.getButton(0, event.getSlot());
            if (button != null && button.getListener() != null) {
                button.getListener().onClick(event);
            }
            return;
        }
        final SGButton button = clickedGui.getButton(clickedGui.getCurrentPage(), event.getSlot());
        if (button != null && button.getListener() != null) {
            button.getListener().onClick(event);
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onAdjacentInventoryClick(final InventoryClickEvent event) {
        if (event.getView().getTopInventory() == null || shouldIgnoreInventoryEvent(event.getView().getTopInventory())) {
            return;
        }
        if (event.getClickedInventory() == event.getView().getTopInventory()) {
            return;
        }
        final SGMenu clickedGui = (SGMenu)event.getView().getTopInventory().getHolder();
        if (clickedGui == null) {
            return;
        }
        if (clickedGui.getBlockedAdjacentActions().stream().anyMatch(action -> action == event.getAction())) {
            event.setResult(Event.Result.DENY);
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onInventoryDrag(final InventoryDragEvent event) {
        if (shouldIgnoreInventoryEvent(event.getInventory())) {
            return;
        }
        final SGMenu clickedGui = (SGMenu)event.getInventory().getHolder();
        if (this.slotsIncludeTopInventory(event.getView(), event.getRawSlots())) {
            event.setResult(Event.Result.DENY);
        }
    }
    
    @EventHandler
    public void onInventoryClose(final InventoryCloseEvent event) {
        if (shouldIgnoreInventoryEvent(event.getInventory())) {
            return;
        }
        final SGMenu clickedGui = (SGMenu)event.getInventory().getHolder();
        if (!Objects.equals(clickedGui.getOwner(), this.owner)) {
            return;
        }
        if (clickedGui.getOnClose() != null) {
            clickedGui.getOnClose().accept(clickedGui);
        }
    }
    
    private boolean slotsIncludeTopInventory(final InventoryView view, final Set<Integer> slots) {
        return slots.stream().anyMatch(slot -> {
            if (slot >= view.getTopInventory().getSize()) {
                return false;
            }
            else {
                return slot == view.convertSlot((int)slot);
            }
        });
    }
}
