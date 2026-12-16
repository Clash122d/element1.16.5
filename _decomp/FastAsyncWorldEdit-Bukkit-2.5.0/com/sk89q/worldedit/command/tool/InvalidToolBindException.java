// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.WorldEditException;

public class InvalidToolBindException extends WorldEditException
{
    private final ItemType item;
    
    public InvalidToolBindException(final ItemType item, final Component msg) {
        super(msg);
        this.item = item;
    }
    
    @Deprecated
    public InvalidToolBindException(final ItemType item, final String msg) {
        super(msg);
        this.item = item;
    }
    
    public ItemType getItemType() {
        return this.item;
    }
}
