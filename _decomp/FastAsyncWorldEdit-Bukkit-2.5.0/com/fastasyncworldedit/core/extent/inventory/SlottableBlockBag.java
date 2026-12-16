// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.inventory;

import com.sk89q.worldedit.blocks.BaseItem;

public interface SlottableBlockBag
{
    BaseItem getItem(final int slot);
    
    void setItem(final int slot, final BaseItem block);
    
    default int size() {
        return 36;
    }
    
    default int getSelectedSlot() {
        return -1;
    }
}
