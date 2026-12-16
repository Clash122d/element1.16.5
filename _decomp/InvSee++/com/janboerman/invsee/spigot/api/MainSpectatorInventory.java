// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api;

import com.janboerman.invsee.spigot.api.template.Mirror;
import org.bukkit.inventory.ItemStack;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;

public interface MainSpectatorInventory extends SpectatorInventory<PlayerInventorySlot>
{
    ItemStack[] getStorageContents();
    
    void setStorageContents(final ItemStack[] storageContents);
    
    ItemStack[] getArmourContents();
    
    void setArmourContents(final ItemStack[] armourContents);
    
    ItemStack[] getOffHandContents();
    
    void setOffHandContents(final ItemStack[] offHand);
    
    void setCursorContents(final ItemStack cursor);
    
    ItemStack getCursorContents();
    
    void setPersonalContents(final ItemStack[] craftingContents);
    
    ItemStack[] getPersonalContents();
    
    int getPersonalContentsSize();
    
    default Mirror<PlayerInventorySlot> getMirror() {
        return this.getCreationOptions().getMirror();
    }
    
    default void setContents(final MainSpectatorInventory newContents) {
        this.setStorageContents(newContents.getStorageContents());
        this.setArmourContents(newContents.getArmourContents());
        this.setOffHandContents(newContents.getOffHandContents());
        this.setCursorContents(newContents.getCursorContents());
        this.setPersonalContents(newContents.getPersonalContents());
    }
}
