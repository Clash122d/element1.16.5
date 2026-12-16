// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.factory;

import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.function.ItemUseFunction;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.function.EditContext;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.Contextual;

public final class ItemUseFactory implements Contextual<RegionFunction>
{
    private final BaseItem item;
    private final Direction dir;
    
    public ItemUseFactory(final BaseItem item) {
        this(item, Direction.UP);
    }
    
    public ItemUseFactory(final BaseItem item, final Direction dir) {
        this.item = item;
        this.dir = dir;
    }
    
    @Override
    public RegionFunction createFromContext(final EditContext input) {
        final World world = ((EditSession)input.getDestination()).getWorld();
        return new ItemUseFunction(world, this.item, this.dir);
    }
    
    @Override
    public String toString() {
        return "application of the item " + this.item.getType();
    }
}
