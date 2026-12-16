// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.target;

import com.sk89q.worldedit.world.item.ItemType;

public class ItemTarget implements Target
{
    private ItemType type;
    
    public ItemTarget(final ItemType type) {
        this.type = type;
    }
    
    @Override
    public String getTypeId() {
        return this.type.getId();
    }
    
    @Override
    public String getFriendlyName() {
        return this.type.getName();
    }
}
