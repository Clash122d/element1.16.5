// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.inventory;

import com.janboerman.invsee.spigot.api.template.Mirror;
import java.util.UUID;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;

public interface EnderInventory<NMS extends AbstractNmsInventory<EnderChestSlot, Self, NMS>, Self extends EnderInventory<NMS, Self>> extends StandardSpectatorInventory<EnderChestSlot, NMS, Self>, EnderSpectatorInventory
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
    
    default Mirror<EnderChestSlot> getMirror() {
        return super.getMirror();
    }
    
    default void setContents(final EnderSpectatorInventory newContents) {
        super.setContents(newContents);
    }
}
