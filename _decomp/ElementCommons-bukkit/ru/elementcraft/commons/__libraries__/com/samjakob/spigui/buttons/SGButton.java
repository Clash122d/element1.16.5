// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.samjakob.spigui.buttons;

import org.bukkit.inventory.ItemStack;

public class SGButton
{
    private SGButtonListener listener;
    private ItemStack icon;
    
    public SGButton(final ItemStack icon) {
        this.icon = icon;
    }
    
    public void setListener(final SGButtonListener listener) {
        this.listener = listener;
    }
    
    public SGButton withListener(final SGButtonListener listener) {
        this.listener = listener;
        return this;
    }
    
    public SGButtonListener getListener() {
        return this.listener;
    }
    
    public ItemStack getIcon() {
        return this.icon;
    }
    
    public void setIcon(final ItemStack icon) {
        this.icon = icon;
    }
}
