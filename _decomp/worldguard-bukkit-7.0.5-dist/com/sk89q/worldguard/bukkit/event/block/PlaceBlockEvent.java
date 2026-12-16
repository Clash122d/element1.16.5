// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.block;

import java.util.function.Predicate;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import java.util.List;
import org.bukkit.World;
import com.sk89q.worldguard.bukkit.cause.Cause;
import javax.annotation.Nullable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class PlaceBlockEvent extends AbstractBlockEvent
{
    private static final HandlerList handlers;
    
    public PlaceBlockEvent(@Nullable final Event originalEvent, final Cause cause, final World world, final List<BlockState> blocks) {
        super(originalEvent, cause, world, blocks);
    }
    
    public PlaceBlockEvent(@Nullable final Event originalEvent, final Cause cause, final World world, final List<Block> blocks, final Material effectiveMaterial) {
        super(originalEvent, cause, world, blocks, effectiveMaterial);
    }
    
    public PlaceBlockEvent(@Nullable final Event originalEvent, final Cause cause, final Block block) {
        super(originalEvent, cause, block);
    }
    
    public PlaceBlockEvent(@Nullable final Event originalEvent, final Cause cause, final Location target, final Material effectiveMaterial) {
        super(originalEvent, cause, target, effectiveMaterial);
    }
    
    public HandlerList getHandlers() {
        return PlaceBlockEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PlaceBlockEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
