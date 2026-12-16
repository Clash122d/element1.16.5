// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.event.block;

import java.util.Iterator;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.ArrayList;
import org.bukkit.Location;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.bukkit.cause.Cause;
import javax.annotation.Nullable;
import org.bukkit.event.Event;
import org.bukkit.Material;
import org.bukkit.block.BlockState;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.World;
import com.sk89q.worldguard.bukkit.event.BulkEvent;
import com.sk89q.worldguard.bukkit.event.DelegateEvent;

abstract class AbstractBlockEvent extends DelegateEvent implements BulkEvent
{
    private final World world;
    private List<Block> blocks;
    private final List<BlockState> blockStates;
    private final Material effectiveMaterial;
    
    protected AbstractBlockEvent(@Nullable final Event originalEvent, final Cause cause, final World world, final List<Block> blocks, final Material effectiveMaterial) {
        super(originalEvent, cause);
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)blocks);
        Preconditions.checkNotNull((Object)effectiveMaterial);
        this.world = world;
        this.blocks = blocks;
        this.effectiveMaterial = effectiveMaterial;
        this.blockStates = null;
    }
    
    protected AbstractBlockEvent(@Nullable final Event originalEvent, final Cause cause, final World world, final List<BlockState> blocks) {
        super(originalEvent, cause);
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)blocks);
        Preconditions.checkArgument(!blocks.isEmpty());
        this.world = world;
        this.blockStates = blocks;
        this.blocks = null;
        this.effectiveMaterial = blocks.get(0).getType();
    }
    
    protected AbstractBlockEvent(@Nullable final Event originalEvent, final Cause cause, final Block block) {
        this(originalEvent, cause, block.getWorld(), createList((Block)Preconditions.checkNotNull((Object)block)), block.getType());
    }
    
    protected AbstractBlockEvent(@Nullable final Event originalEvent, final Cause cause, final Location target, final Material effectiveMaterial) {
        this(originalEvent, cause, target.getWorld(), createList(target.getBlock()), effectiveMaterial);
    }
    
    private static List<Block> createList(final Block block) {
        final List<Block> blocks = new ArrayList<Block>();
        blocks.add(block);
        return blocks;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public List<Block> getBlocks() {
        if (this.blocks == null) {
            this.blocks = this.blockStates.stream().map((Function<? super Object, ?>)BlockState::getBlock).collect((Collector<? super Object, ?, List<Block>>)Collectors.toList());
        }
        return this.blocks;
    }
    
    public boolean filter(final Predicate<Location> predicate, final boolean cancelEventOnFalse) {
        return (this.blocks == null) ? this.filterInternal(this.blockStates, BlockState::getLocation, predicate, cancelEventOnFalse) : this.filterInternal(this.blocks, Block::getLocation, predicate, cancelEventOnFalse);
    }
    
    private <B> boolean filterInternal(final List<B> blockList, final Function<B, Location> locFunc, final Predicate<Location> predicate, final boolean cancelEventOnFalse) {
        boolean hasRemoval = false;
        final Iterator<B> it = blockList.iterator();
        while (it.hasNext()) {
            if (!predicate.test(locFunc.apply(it.next()))) {
                hasRemoval = true;
                if (cancelEventOnFalse) {
                    blockList.clear();
                    this.setCancelled(true);
                    break;
                }
                it.remove();
            }
        }
        return hasRemoval;
    }
    
    public boolean filter(final Predicate<Location> predicate) {
        return this.filter(predicate, false);
    }
    
    public Material getEffectiveMaterial() {
        return this.effectiveMaterial;
    }
    
    @Override
    public Event.Result getResult() {
        if (this.blocks == null) {
            if (!this.blockStates.isEmpty()) {
                return super.getResult();
            }
        }
        else if (!this.blocks.isEmpty()) {
            return super.getResult();
        }
        return Event.Result.DENY;
    }
    
    @Override
    public Event.Result getExplicitResult() {
        return super.getResult();
    }
}
