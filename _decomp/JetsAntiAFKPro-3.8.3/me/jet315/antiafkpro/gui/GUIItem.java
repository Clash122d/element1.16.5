// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.gui;

import java.util.Iterator;
import org.bukkit.inventory.ItemStack;

public class GUIItem
{
    private ItemStack item;
    private String command;
    private int slotID;
    private boolean isTimeSlot;
    
    public GUIItem(final ItemStack item, final String command, final int slotID) {
        this.isTimeSlot = false;
        this.item = item;
        this.command = command;
        this.slotID = slotID;
        if (item.getItemMeta().getDisplayName().contains("%")) {
            this.isTimeSlot = true;
        }
        if (item.getItemMeta().hasLore()) {
            final Iterator iterator = item.getItemMeta().getLore().iterator();
            while (iterator.hasNext()) {
                if (((String)iterator.next()).contains("%TIME")) {
                    this.isTimeSlot = true;
                    break;
                }
            }
        }
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public int getSlotID() {
        return this.slotID;
    }
    
    public boolean isItemEqual(final ItemStack itemStack) {
        return itemStack.getType() == this.item.getType() && itemStack.getItemMeta().getDisplayName().equals(this.item.getItemMeta().getDisplayName());
    }
    
    public boolean isItemEqual(final ItemStack itemStack, final int n) {
        return itemStack.getType() == this.item.getType() && n == this.slotID;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public boolean isTimeSlot() {
        return this.isTimeSlot;
    }
}
