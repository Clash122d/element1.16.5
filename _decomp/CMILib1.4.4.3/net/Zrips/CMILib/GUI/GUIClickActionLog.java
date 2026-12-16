// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.GUI;

import java.util.Collection;
import java.util.HashSet;
import org.bukkit.event.inventory.DragType;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.ClickType;
import java.util.Map;
import org.bukkit.inventory.ItemStack;
import java.util.Set;

public class GUIClickActionLog
{
    private int indication;
    private long time;
    private GUIManager.GUIClickType clickType;
    private Set<Integer> slots;
    private ItemStack holdingItem;
    private ItemStack currentItem;
    private Map<Integer, ItemStack> newItems;
    private ClickType bukkitClickType;
    private InventoryAction action;
    private InventoryType inv;
    private DragType dragtype;
    private boolean canceled;
    
    public GUIClickActionLog(final boolean canceled) {
        this.time = 0L;
        this.canceled = canceled;
        this.time = System.currentTimeMillis();
    }
    
    public Long getTime() {
        return this.time;
    }
    
    public void setTime(final Long time) {
        this.time = time;
    }
    
    public GUIManager.GUIClickType getClickType() {
        return this.clickType;
    }
    
    public void setClickType(final GUIManager.GUIClickType clickType) {
        this.clickType = clickType;
    }
    
    public Set<Integer> getSlot() {
        return this.slots;
    }
    
    public void addSlot(final int slot) {
        if (this.slots == null) {
            this.slots = new HashSet<Integer>();
        }
        this.slots.add(slot);
    }
    
    public void addSlots(final Set<Integer> slots) {
        if (this.slots == null) {
            this.slots = new HashSet<Integer>();
        }
        this.slots.addAll(slots);
    }
    
    public ItemStack getHoldingItem() {
        return this.holdingItem;
    }
    
    public void setHoldingItem(final ItemStack holdingItem) {
        this.holdingItem = holdingItem;
    }
    
    public ClickType getBukkitClickType() {
        return this.bukkitClickType;
    }
    
    public void setBukkitClickType(final ClickType bukkitClickType) {
        this.bukkitClickType = bukkitClickType;
    }
    
    public InventoryAction getAction() {
        return this.action;
    }
    
    public void setAction(final InventoryAction action) {
        this.action = action;
    }
    
    public DragType getDragtype() {
        return this.dragtype;
    }
    
    public void setDragtype(final DragType dragtype) {
        this.dragtype = dragtype;
    }
    
    public int getIndication() {
        return this.indication;
    }
    
    public void setIndication(final int indication) {
        this.indication = indication;
    }
    
    public Map<Integer, ItemStack> getNewItems() {
        return this.newItems;
    }
    
    public void setNewItems(final Map<Integer, ItemStack> newItems) {
        this.newItems = newItems;
    }
    
    public ItemStack getCurrentItem() {
        return this.currentItem;
    }
    
    public void setCurrentItem(final ItemStack currentItem) {
        this.currentItem = currentItem;
    }
    
    public boolean isCanceled() {
        return this.canceled;
    }
    
    public void setCanceled(final boolean canceled) {
        this.canceled = canceled;
    }
    
    public InventoryType getInv() {
        return this.inv;
    }
    
    public void setInv(final InventoryType inv) {
        this.inv = inv;
    }
}
