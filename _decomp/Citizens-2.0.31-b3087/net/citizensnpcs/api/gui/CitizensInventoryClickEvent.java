// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;
import java.util.Arrays;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.event.Event;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.InventoryClickEvent;

public class CitizensInventoryClickEvent extends InventoryClickEvent
{
    private final InventoryClickEvent event;
    private final ItemStack result;
    
    public CitizensInventoryClickEvent(final InventoryClickEvent event, final int pickupAmount) {
        super(event.getView(), event.getSlotType(), event.getSlot(), event.getClick(), event.getAction(), event.getHotbarButton());
        this.event = event;
        this.result = this.getResult(event, pickupAmount);
    }
    
    public ItemStack getCurrentItem() {
        return (this.event.getCurrentItem() == null || this.event.getCurrentItem().getType() == Material.AIR) ? null : this.event.getCurrentItem();
    }
    
    public ItemStack getCurrentItemNonNull() {
        return (this.event.getCurrentItem() == null) ? new ItemStack(Material.AIR, 0) : this.event.getCurrentItem();
    }
    
    public ItemStack getCursor() {
        return (this.event.getCursor() == null || this.event.getCursor().getType() == Material.AIR) ? null : this.event.getCursor();
    }
    
    public ItemStack getCursorNonNull() {
        return (this.event.getCursor() == null) ? new ItemStack(Material.AIR, 0) : this.event.getCursor();
    }
    
    private ItemStack getResult(final InventoryClickEvent event, final int pickupAmount) {
        ItemStack stack = (event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR) ? event.getCursor().clone() : event.getCurrentItem().clone();
        final int formerAmount = (event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR) ? 0 : event.getCurrentItem().getAmount();
        switch (event.getAction()) {
            case PICKUP_ONE: {
                stack.setAmount(formerAmount - 1);
                break;
            }
            case PICKUP_SOME: {
                stack.setAmount(formerAmount - pickupAmount);
                break;
            }
            case PICKUP_HALF: {
                stack.setAmount((int)Math.floor(formerAmount / 2.0));
                break;
            }
            case PICKUP_ALL: {
                stack = null;
                break;
            }
            case PLACE_ALL:
            case PLACE_SOME: {
                stack.setAmount(Math.min(formerAmount + event.getCursor().getAmount(), stack.getType().getMaxStackSize()));
                break;
            }
            case PLACE_ONE: {
                stack.setAmount(Math.min(formerAmount + 1, stack.getType().getMaxStackSize()));
                break;
            }
            default: {
                event.setCancelled(true);
                event.setResult(Event.Result.DENY);
                return null;
            }
        }
        return stack;
    }
    
    public ItemStack getResultItem() {
        return this.result;
    }
    
    public ItemStack getResultItemNonNull() {
        return (this.result == null) ? new ItemStack(Material.AIR, 0) : this.result;
    }
    
    public void setCancelled(final boolean cancel) {
        this.event.setCancelled(cancel);
    }
    
    public void setCurrentItem(final ItemStack item) {
        this.event.setCurrentItem(item);
    }
    
    public void setCurrentItemDescription(final String description) {
        final ItemMeta meta = this.getCurrentItem().getItemMeta();
        meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
        meta.setLore((List)Arrays.asList(Messaging.parseComponents(description).split("\n")));
        this.event.getCurrentItem().setItemMeta(meta);
    }
    
    public void setCursor(final ItemStack cursor) {
        this.event.setCursor(cursor);
    }
    
    public void setResult(final Event.Result result) {
        this.event.setResult(result);
    }
}
