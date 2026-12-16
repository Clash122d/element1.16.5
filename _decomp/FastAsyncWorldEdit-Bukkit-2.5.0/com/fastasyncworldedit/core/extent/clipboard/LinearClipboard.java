// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.extent.filter.block.AbstractFilterBlock;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.jnbt.NBTUtils;
import java.util.Map;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.regions.Region;
import com.google.common.collect.ForwardingIterator;
import com.sk89q.worldedit.regions.CuboidRegion;
import javax.annotation.Nonnull;
import com.fastasyncworldedit.core.function.visitor.Order;
import java.util.Iterator;
import com.sk89q.jnbt.CompoundTag;
import java.util.Collection;
import com.fastasyncworldedit.core.jnbt.streamer.IntValueReader;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import java.util.HashSet;

public abstract class LinearClipboard extends SimpleClipboard
{
    protected final HashSet<BlockArrayClipboard.ClipboardEntity> entities;
    
    public LinearClipboard(final BlockVector3 dimensions, final BlockVector3 offset) {
        super(dimensions, offset);
        this.entities = new HashSet<BlockArrayClipboard.ClipboardEntity>();
    }
    
    public abstract <B extends BlockStateHolder<B>> boolean setBlock(final int i, final B block);
    
    public abstract BaseBlock getFullBlock(final int i);
    
    public abstract BlockState getBlock(final int i);
    
    public abstract void setBiome(final int index, final BiomeType biome);
    
    public abstract BiomeType getBiome(final int index);
    
    public abstract void streamBiomes(final IntValueReader task);
    
    public abstract Collection<CompoundTag> getTileEntities();
    
    @Override
    protected void finalize() {
        this.close();
    }
    
    @Nonnull
    @Override
    public Iterator<BlockVector3> iterator() {
        return this.iterator(Order.YZX);
    }
    
    @Override
    public Iterator<BlockVector3> iterator(final Order order) {
        final Region region = this.getRegion();
        if (order == Order.YZX && region instanceof CuboidRegion) {
            final Iterator<BlockVector3> iter = ((CuboidRegion)region).iterator_old();
            final LinearFilter filter = new LinearFilter();
            return (Iterator<BlockVector3>)new ForwardingIterator<BlockVector3>() {
                protected Iterator<BlockVector3> delegate() {
                    return iter;
                }
                
                public BlockVector3 next() {
                    return filter.next((BlockVector3)super.next());
                }
            };
        }
        return order.create(region);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        final BlockArrayClipboard.ClipboardEntity ret = new BlockArrayClipboard.ClipboardEntity(location, entity);
        this.entities.add(ret);
        return ret;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        final Map<String, Tag> map = new HashMap<String, Tag>(entity.getNbtData().getValue());
        NBTUtils.addUUIDToMap(map, uuid);
        entity.setNbtData(new CompoundTag(map));
        final BlockArrayClipboard.ClipboardEntity ret = new BlockArrayClipboard.ClipboardEntity(location, entity);
        this.entities.add(ret);
        return ret;
    }
    
    @Override
    public void removeEntity(final int x, final int y, final int z, final UUID uuid) {
        final Iterator<BlockArrayClipboard.ClipboardEntity> iter = this.entities.iterator();
        while (iter.hasNext()) {
            final BlockArrayClipboard.ClipboardEntity entity = iter.next();
            final UUID entUUID = entity.getState().getNbtData().getUUID();
            if (uuid.equals(entUUID)) {
                iter.remove();
            }
        }
    }
    
    @Override
    public List<? extends Entity> getEntities() {
        return new ArrayList<Entity>(this.entities);
    }
    
    @Override
    public void removeEntity(final Entity entity) {
        if (!(entity instanceof BlockArrayClipboard.ClipboardEntity)) {
            final Location loc = entity.getLocation();
            this.removeEntity(loc.getBlockX(), loc.getBlockY(), loc.getBlockZ(), entity.getState().getNbtData().getUUID());
        }
        else {
            this.entities.remove(entity);
        }
    }
    
    @Override
    public List<? extends Entity> getEntities(final Region region) {
        return this.entities.stream().filter(e -> region.contains(e.getLocation().toBlockPoint())).collect((Collector<? super Object, ?, List<? extends Entity>>)Collectors.toList());
    }
    
    private class LinearFilter extends AbstractFilterBlock
    {
        private int index;
        private BlockVector3 position;
        
        private LinearFilter() {
            this.index = -1;
        }
        
        private LinearFilter next(final BlockVector3 position) {
            this.position = position;
            ++this.index;
            return this;
        }
        
        @Override
        public BaseBlock getFullBlock() {
            return LinearClipboard.this.getFullBlock(this.index);
        }
        
        @Override
        public void setFullBlock(final BaseBlock block) {
            LinearClipboard.this.setBlock(this.index, block);
        }
        
        @Override
        public BiomeType getBiome() {
            return LinearClipboard.this.getBiome(this.position);
        }
        
        @Override
        public void setBiome(final BiomeType type) {
            LinearClipboard.this.setBiome(this.position, type);
        }
        
        @Override
        public BlockVector3 getPosition() {
            return this.position;
        }
        
        @Override
        public Extent getExtent() {
            return LinearClipboard.this;
        }
    }
}
