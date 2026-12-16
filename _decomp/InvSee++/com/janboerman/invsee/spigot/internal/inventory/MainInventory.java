// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.inventory;

import com.janboerman.invsee.spigot.api.template.Mirror;
import java.util.UUID;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;

public interface MainInventory<NMS extends AbstractNmsInventory<PlayerInventorySlot, Self, NMS>, Self extends MainInventory<NMS, Self>> extends StandardSpectatorInventory<PlayerInventorySlot, NMS, Self>, MainSpectatorInventory, Personal
{
    default String getSpectatedPlayerName() {
        return super.getSpectatedPlayerName();
    }
    
    default UUID getSpectatedPlayerId() {
        return super.getSpectatedPlayerId();
    }
    
    default String getTitle() {
        return super.getTitle();
    }
    
    default Mirror<PlayerInventorySlot> getMirror() {
        return super.getMirror();
    }
    
    default void setContents(final MainSpectatorInventory newContents) {
        super.setContents(newContents);
    }
}
