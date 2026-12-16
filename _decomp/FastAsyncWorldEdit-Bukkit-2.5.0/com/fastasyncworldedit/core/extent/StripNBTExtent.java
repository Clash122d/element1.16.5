// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import com.fastasyncworldedit.core.extent.processor.ProcessorScope;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import com.google.common.collect.ImmutableMap;
import com.fastasyncworldedit.core.math.BlockVector3ChunkMap;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunk;
import com.sk89q.worldedit.world.NbtValued;
import java.util.Iterator;
import com.sk89q.jnbt.CompoundTag;
import java.util.Map;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import java.util.HashSet;
import com.sk89q.worldedit.extent.Extent;
import java.util.Set;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class StripNBTExtent extends AbstractDelegateExtent implements IBatchProcessor
{
    private final Set<String> strip;
    
    public StripNBTExtent(final Extent extent, final Set<String> strip) {
        super(extent);
        this.strip = new HashSet<Object>(strip).stream().map((Function<? super Object, ?>)String::toLowerCase).collect((Collector<? super Object, ?, Set<String>>)Collectors.toUnmodifiableSet());
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        return super.setBlock(location, (BlockStateHolder)this.stripBlockNBT((T)block));
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) throws WorldEditException {
        return super.setBlock(x, y, z, (BlockStateHolder)this.stripBlockNBT((T)block));
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        return super.createEntity(location, this.stripEntityNBT(entity));
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        return super.createEntity(location, this.stripEntityNBT(entity), uuid);
    }
    
    public <B extends BlockStateHolder<B>> B stripBlockNBT(final B block) {
        if (!(block instanceof BaseBlock)) {
            return block;
        }
        final BaseBlock localBlock = (BaseBlock)block;
        if (!localBlock.hasNbtData()) {
            return block;
        }
        final CompoundTag nbt = localBlock.getNbtData();
        final Map<String, Tag> value = new HashMap<String, Tag>(nbt.getValue());
        for (final String key : this.strip) {
            value.remove(key);
        }
        return (B)localBlock.toBaseBlock(new CompoundTag(value));
    }
    
    public <T extends NbtValued> T stripEntityNBT(final T entity) {
        if (!entity.hasNbtData()) {
            return entity;
        }
        final CompoundTag nbt = entity.getNbtData();
        final Map<String, Tag> value = new HashMap<String, Tag>(nbt.getValue());
        for (final String key : this.strip) {
            value.remove(key);
        }
        entity.setNbtData(new CompoundTag(value));
        return entity;
    }
    
    @Override
    public IChunkSet processSet(final IChunk chunk, final IChunkGet get, final IChunkSet set) {
        final Map<BlockVector3, CompoundTag> tiles = set.getTiles();
        final Set<CompoundTag> entities = set.getEntities();
        if (tiles.isEmpty() && entities.isEmpty()) {
            return set;
        }
        final boolean isBv3ChunkMap = tiles instanceof BlockVector3ChunkMap;
        ImmutableMap.Builder<String, Tag> map = null;
        AtomicBoolean isStripped = null;
        for (final Map.Entry<BlockVector3, CompoundTag> entry : tiles.entrySet()) {
            map = (ImmutableMap.Builder<String, Tag>)ImmutableMap.builder();
            isStripped = new AtomicBoolean(false);
            entry.getValue().getValue().forEach((k, v) -> {
                if (this.strip.contains(k.toLowerCase())) {
                    isStripped.set(true);
                }
                else {
                    map.put((Object)k, (Object)v);
                }
                return;
            });
            if (isStripped.get()) {
                if (isBv3ChunkMap) {
                    tiles.put(entry.getKey(), new CompoundTag((Map<String, Tag>)map.build()));
                }
                else {
                    entry.setValue(new CompoundTag((Map<String, Tag>)map.build()));
                }
            }
        }
        final Set<CompoundTag> stripped = new HashSet<CompoundTag>();
        final Iterator<CompoundTag> iterator = entities.iterator();
        while (iterator.hasNext()) {
            final CompoundTag entity = iterator.next();
            final ImmutableMap.Builder<String, Tag> map2 = (ImmutableMap.Builder<String, Tag>)ImmutableMap.builder();
            final AtomicBoolean isStripped2 = new AtomicBoolean(false);
            entity.getValue().forEach((k, v) -> {
                if (this.strip.contains(k.toUpperCase(Locale.ROOT))) {
                    isStripped.set(true);
                }
                else {
                    map.put((Object)k, (Object)v);
                }
                return;
            });
            if (isStripped2.get()) {
                iterator.remove();
                stripped.add(new CompoundTag((Map<String, Tag>)map2.build()));
            }
        }
        set.getEntities().addAll(stripped);
        return set;
    }
    
    @Nullable
    @Override
    public Extent construct(final Extent child) {
        if (this.getExtent() != child) {
            new ExtentTraverser<Extent>(this).setNext(child);
        }
        return this;
    }
    
    @Override
    public ProcessorScope getScope() {
        return ProcessorScope.CHANGING_BLOCKS;
    }
}
