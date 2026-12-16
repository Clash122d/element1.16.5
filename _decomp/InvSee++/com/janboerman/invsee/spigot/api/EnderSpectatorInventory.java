// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import org.bukkit.inventory.ItemStack;
import com.janboerman.invsee.spigot.api.template.Mirror;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;

public interface EnderSpectatorInventory extends SpectatorInventory<EnderChestSlot>
{
    default Mirror<EnderChestSlot> getMirror() {
        return this.getCreationOptions().getMirror();
    }
    
    default void setContents(final EnderSpectatorInventory newContents) {
        this.setContents(newContents.getContents());
    }
    
    default void setStorageContents(final ItemStack[] newContents) {
        this.setContents(newContents);
    }
    
    default ItemStack[] getStorageContents() {
        return this.getContents();
    }
}
