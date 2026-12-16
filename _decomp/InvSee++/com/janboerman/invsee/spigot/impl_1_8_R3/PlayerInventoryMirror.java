// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_8_R3;

import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.template.Mirror;

class PlayerInventoryMirror implements Mirror<PlayerInventorySlot>
{
    private static final Mirror<PlayerInventorySlot> defaultMirror;
    static final PlayerInventoryMirror INSTANCE;
    
    private PlayerInventoryMirror() {
    }
    
    @Override
    public Integer getIndex(final PlayerInventorySlot slot) {
        if (slot == PlayerInventorySlot.OFFHAND) {
            return null;
        }
        return PlayerInventoryMirror.defaultMirror.getIndex(slot);
    }
    
    @Override
    public PlayerInventorySlot getSlot(final int index) {
        if (index == PlayerInventorySlot.OFFHAND.defaultIndex()) {
            return null;
        }
        return PlayerInventoryMirror.defaultMirror.getSlot(index);
    }
    
    static {
        defaultMirror = Mirror.defaultPlayerInventory();
        INSTANCE = new PlayerInventoryMirror();
    }
}
