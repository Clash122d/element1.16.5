// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.samjakob.spigui.menu;

import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.toolbar.SGToolbarButtonType;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.HumanEntity;
import java.util.Iterator;
import java.util.HashMap;
import org.bukkit.ChatColor;
import java.util.Collection;
import java.util.Arrays;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.ClickType;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.toolbar.SGToolbarBuilder;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.buttons.SGButton;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.samjakob.spigui.SpiGUI;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.inventory.InventoryHolder;

public class SGMenu implements InventoryHolder
{
    private final JavaPlugin owner;
    private final SpiGUI spiGUI;
    private String name;
    private String tag;
    private int rowsPerPage;
    private final Map<Integer, SGButton> items;
    private final HashSet<Integer> stickiedSlots;
    private int currentPage;
    private boolean blockDefaultInteractions;
    private boolean enableAutomaticPagination;
    private SGToolbarBuilder toolbarBuilder;
    private Consumer<SGMenu> onClose;
    private Consumer<SGMenu> onPageChange;
    private HashSet<ClickType> permittedMenuClickTypes;
    private HashSet<InventoryAction> blockedMenuActions;
    private HashSet<InventoryAction> blockedAdjacentActions;
    private static final ClickType[] DEFAULT_PERMITTED_MENU_CLICK_TYPES;
    private static final InventoryAction[] DEFAULT_BLOCKED_MENU_ACTIONS;
    private static final InventoryAction[] DEFAULT_BLOCKED_ADJACENT_ACTIONS;
    
    public SGMenu(final JavaPlugin owner, final SpiGUI spiGUI, final String name, final int rowsPerPage, final String tag, final ClickType... clickTypes) {
        this.blockedMenuActions = new HashSet<InventoryAction>(Arrays.asList(SGMenu.DEFAULT_BLOCKED_MENU_ACTIONS));
        this.blockedAdjacentActions = new HashSet<InventoryAction>(Arrays.asList(SGMenu.DEFAULT_BLOCKED_ADJACENT_ACTIONS));
        this.owner = owner;
        this.spiGUI = spiGUI;
        this.name = ChatColor.translateAlternateColorCodes('&', name);
        this.rowsPerPage = rowsPerPage;
        this.tag = tag;
        this.items = new HashMap<Integer, SGButton>();
        this.stickiedSlots = new HashSet<Integer>();
        this.currentPage = 0;
        this.permittedMenuClickTypes = ((clickTypes.length > 0) ? new HashSet<ClickType>(Arrays.asList(clickTypes)) : new HashSet<ClickType>(Arrays.asList(SGMenu.DEFAULT_PERMITTED_MENU_CLICK_TYPES)));
    }
    
    public void setBlockDefaultInteractions(final boolean blockDefaultInteractions) {
        this.blockDefaultInteractions = blockDefaultInteractions;
    }
    
    public Boolean areDefaultInteractionsBlocked() {
        return this.blockDefaultInteractions;
    }
    
    public void setAutomaticPaginationEnabled(final boolean enableAutomaticPagination) {
        this.enableAutomaticPagination = enableAutomaticPagination;
    }
    
    public Boolean isAutomaticPaginationEnabled() {
        return this.enableAutomaticPagination;
    }
    
    public void setToolbarBuilder(final SGToolbarBuilder toolbarBuilder) {
        this.toolbarBuilder = toolbarBuilder;
    }
    
    public SGToolbarBuilder getToolbarBuilder() {
        return this.toolbarBuilder;
    }
    
    public JavaPlugin getOwner() {
        return this.owner;
    }
    
    public int getRowsPerPage() {
        return this.rowsPerPage;
    }
    
    public int getPageSize() {
        return this.rowsPerPage * 9;
    }
    
    public void setRowsPerPage(final int rowsPerPage) {
        this.rowsPerPage = rowsPerPage;
    }
    
    public String getTag() {
        return this.tag;
    }
    
    public void setTag(final String tag) {
        this.tag = tag;
    }
    
    public void setName(final String name) {
        this.name = ChatColor.translateAlternateColorCodes('&', name);
    }
    
    public void setRawName(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void addButton(final SGButton button) {
        if (this.getHighestFilledSlot() == 0 && this.getButton(0) == null) {
            this.setButton(0, button);
            return;
        }
        this.setButton(this.getHighestFilledSlot() + 1, button);
    }
    
    public void addButtons(final SGButton... buttons) {
        for (final SGButton button : buttons) {
            this.addButton(button);
        }
    }
    
    public void setButton(final int slot, final SGButton button) {
        this.items.put(slot, button);
    }
    
    public void setButton(final int page, final int slot, final SGButton button) {
        if (slot < 0 || slot > this.getPageSize()) {
            return;
        }
        this.setButton(page * this.getPageSize() + slot, button);
    }
    
    public void removeButton(final int slot) {
        this.items.remove(slot);
    }
    
    public void removeButton(final int page, final int slot) {
        if (slot < 0 || slot > this.getPageSize()) {
            return;
        }
        this.removeButton(page * this.getPageSize() + slot);
    }
    
    public SGButton getButton(final int slot) {
        if (slot < 0 || slot > this.getHighestFilledSlot()) {
            return null;
        }
        return this.items.get(slot);
    }
    
    public SGButton getButton(final int page, final int slot) {
        if (slot < 0 || slot > this.getPageSize()) {
            return null;
        }
        return this.getButton(page * this.getPageSize() + slot);
    }
    
    public int getCurrentPage() {
        return this.currentPage;
    }
    
    public void setCurrentPage(final int page) {
        this.currentPage = page;
        if (this.onPageChange != null) {
            this.onPageChange.accept(this);
        }
    }
    
    public int getMaxPage() {
        return (int)Math.ceil((this.getHighestFilledSlot() + 1.0) / this.getPageSize());
    }
    
    public int getHighestFilledSlot() {
        int slot = 0;
        for (final int nextSlot : this.items.keySet()) {
            if (this.items.get(nextSlot) != null && nextSlot > slot) {
                slot = nextSlot;
            }
        }
        return slot;
    }
    
    public boolean nextPage(final HumanEntity viewer) {
        if (this.currentPage < this.getMaxPage() - 1) {
            ++this.currentPage;
            this.refreshInventory(viewer);
            if (this.onPageChange != null) {
                this.onPageChange.accept(this);
            }
            return true;
        }
        return false;
    }
    
    public boolean previousPage(final HumanEntity viewer) {
        if (this.currentPage > 0) {
            --this.currentPage;
            this.refreshInventory(viewer);
            if (this.onPageChange != null) {
                this.onPageChange.accept(this);
            }
            return true;
        }
        return false;
    }
    
    public void stickSlot(final int slot) {
        if (slot < 0 || slot >= this.getPageSize()) {
            return;
        }
        this.stickiedSlots.add(slot);
    }
    
    public void unstickSlot(final int slot) {
        this.stickiedSlots.remove(slot);
    }
    
    public void clearStickiedSlots() {
        this.stickiedSlots.clear();
    }
    
    public boolean isStickiedSlot(final int slot) {
        return slot >= 0 && slot < this.getPageSize() && this.stickiedSlots.contains(slot);
    }
    
    public void clearAllButStickiedSlots() {
        this.currentPage = 0;
        this.items.entrySet().removeIf(item -> !this.isStickiedSlot(item.getKey()));
    }
    
    public Consumer<SGMenu> getOnClose() {
        return this.onClose;
    }
    
    public void setOnClose(final Consumer<SGMenu> onClose) {
        this.onClose = onClose;
    }
    
    public Consumer<SGMenu> getOnPageChange() {
        return this.onPageChange;
    }
    
    public void setOnPageChange(final Consumer<SGMenu> onPageChange) {
        this.onPageChange = onPageChange;
    }
    
    public HashSet<ClickType> getPermittedMenuClickTypes() {
        return this.permittedMenuClickTypes;
    }
    
    public HashSet<InventoryAction> getBlockedMenuActions() {
        return this.blockedMenuActions;
    }
    
    public HashSet<InventoryAction> getBlockedAdjacentActions() {
        return this.blockedAdjacentActions;
    }
    
    public void setPermittedMenuClickTypes(final ClickType... clickTypes) {
        this.permittedMenuClickTypes = new HashSet<ClickType>(Arrays.asList(clickTypes));
    }
    
    public void setBlockedMenuActions(final InventoryAction... actions) {
        this.blockedMenuActions = new HashSet<InventoryAction>(Arrays.asList(actions));
    }
    
    public void setBlockedAdjacentActions(final InventoryAction... actions) {
        this.blockedAdjacentActions = new HashSet<InventoryAction>(Arrays.asList(actions));
    }
    
    public void addPermittedClickType(final ClickType clickType) {
        this.permittedMenuClickTypes.add(clickType);
    }
    
    public void addBlockedMenuAction(final InventoryAction action) {
        this.blockedMenuActions.add(action);
    }
    
    public void addBlockedAdjacentAction(final InventoryAction action) {
        this.getBlockedAdjacentActions().add(action);
    }
    
    public void removePermittedClickType(final ClickType clickType) {
        this.permittedMenuClickTypes.remove(clickType);
    }
    
    public void removeBlockedMenuAction(final InventoryAction action) {
        this.blockedMenuActions.remove(action);
    }
    
    public void removeBlockedAdjacentAction(final InventoryAction action) {
        this.getBlockedAdjacentActions().remove(action);
    }
    
    public void refreshInventory(final HumanEntity viewer) {
        if (!(viewer.getOpenInventory().getTopInventory().getHolder() instanceof SGMenu) || viewer.getOpenInventory().getTopInventory().getHolder() != this) {
            return;
        }
        if (viewer.getOpenInventory().getTopInventory().getSize() != this.getPageSize() + ((this.getMaxPage() > 0) ? 9 : 0)) {
            viewer.openInventory(this.getInventory());
            return;
        }
        final String newName = this.name.replace("{currentPage}", String.valueOf(this.currentPage + 1)).replace("{maxPage}", String.valueOf(this.getMaxPage()));
        if (!viewer.getOpenInventory().getTitle().equals(newName)) {
            viewer.openInventory(this.getInventory());
            return;
        }
        viewer.getOpenInventory().getTopInventory().setContents(this.getInventory().getContents());
    }
    
    public Inventory getInventory() {
        boolean isAutomaticPaginationEnabled = this.spiGUI.isAutomaticPaginationEnabled();
        if (this.isAutomaticPaginationEnabled() != null) {
            isAutomaticPaginationEnabled = this.isAutomaticPaginationEnabled();
        }
        final boolean needsPagination = this.getMaxPage() > 0 && isAutomaticPaginationEnabled;
        final Inventory inventory = Bukkit.createInventory((InventoryHolder)this, needsPagination ? (this.getPageSize() + 9) : this.getPageSize(), this.name.replace("{currentPage}", String.valueOf(this.currentPage + 1)).replace("{maxPage}", String.valueOf(this.getMaxPage())));
        for (int key = this.currentPage * this.getPageSize(); key < (this.currentPage + 1) * this.getPageSize() && key <= this.getHighestFilledSlot(); ++key) {
            if (this.items.containsKey(key)) {
                inventory.setItem(key - this.currentPage * this.getPageSize(), this.items.get(key).getIcon());
            }
        }
        for (final int stickiedSlot : this.stickiedSlots) {
            inventory.setItem(stickiedSlot, this.items.get(stickiedSlot).getIcon());
        }
        if (needsPagination) {
            SGToolbarBuilder toolbarButtonBuilder = this.spiGUI.getDefaultToolbarBuilder();
            if (this.getToolbarBuilder() != null) {
                toolbarButtonBuilder = this.getToolbarBuilder();
            }
            int i;
            for (int pageSize = i = this.getPageSize(); i < pageSize + 9; ++i) {
                final int offset = i - pageSize;
                final SGButton paginationButton = toolbarButtonBuilder.buildToolbarButton(offset, this.getCurrentPage(), SGToolbarButtonType.getDefaultForSlot(offset), this);
                inventory.setItem(i, (paginationButton != null) ? paginationButton.getIcon() : null);
            }
        }
        return inventory;
    }
    
    static {
        DEFAULT_PERMITTED_MENU_CLICK_TYPES = new ClickType[] { ClickType.LEFT, ClickType.RIGHT };
        DEFAULT_BLOCKED_MENU_ACTIONS = new InventoryAction[] { InventoryAction.MOVE_TO_OTHER_INVENTORY, InventoryAction.COLLECT_TO_CURSOR };
        DEFAULT_BLOCKED_ADJACENT_ACTIONS = new InventoryAction[] { InventoryAction.MOVE_TO_OTHER_INVENTORY, InventoryAction.COLLECT_TO_CURSOR };
    }
}
