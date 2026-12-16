// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard;

import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.function.visitor.Order;
import com.fastasyncworldedit.core.math.MutableBlockVector2;
import com.sk89q.worldedit.math.BlockVector2;
import javax.annotation.Nonnull;
import com.google.common.collect.Iterators;
import java.util.Objects;
import com.fastasyncworldedit.core.math.OffsetBlockVector3;
import java.util.Iterator;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.BaseEntity;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockState;
import com.google.common.base.Preconditions;
import com.fastasyncworldedit.core.extent.clipboard.SimpleClipboard;
import java.util.UUID;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;

public class BlockArrayClipboard implements Clipboard
{
    private final Region region;
    private final Clipboard parent;
    private final BlockVector3 offset;
    private BlockVector3 origin;
    
    public BlockArrayClipboard(final Region region) {
        this(region, UUID.randomUUID());
    }
    
    public BlockArrayClipboard(final SimpleClipboard parent, final BlockVector3 offset) {
        this.parent = parent;
        final Region shifted = parent.getRegion().clone();
        shifted.shift(offset);
        this.region = shifted;
        this.offset = shifted.getMinimumPoint();
        this.origin = parent.getOrigin().add(this.offset);
    }
    
    public BlockArrayClipboard(final Region region, final UUID clipboardId) {
        this(region, (SimpleClipboard)Clipboard.create(region, clipboardId));
    }
    
    public BlockArrayClipboard(final Region region, final SimpleClipboard parent) {
        Preconditions.checkNotNull((Object)parent);
        Preconditions.checkNotNull((Object)region);
        this.parent = parent;
        this.region = region.clone();
        this.offset = region.getMinimumPoint();
        this.origin = parent.getOrigin();
    }
    
    @Override
    public Region getRegion() {
        return this.region.clone();
    }
    
    @Override
    public BlockVector3 getOrigin() {
        return this.origin;
    }
    
    @Override
    public void setOrigin(final BlockVector3 origin) {
        this.origin = origin;
        this.getParent().setOrigin(origin);
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.region.getMinimumPoint();
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.region.getMaximumPoint();
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        if (this.region.contains(position)) {
            final int x = position.getBlockX() - this.offset.getX();
            final int y = position.getBlockY() - this.offset.getY();
            final int z = position.getBlockZ() - this.offset.getZ();
            return this.getParent().getBlock(x, y, z);
        }
        return BlockTypes.AIR.getDefaultState();
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        if (this.region.contains(position)) {
            final int x = position.getBlockX() - this.offset.getX();
            final int y = position.getBlockY() - this.offset.getY();
            final int z = position.getBlockZ() - this.offset.getZ();
            return this.getParent().getFullBlock(x, y, z);
        }
        return BlockTypes.AIR.getDefaultState().toBaseBlock();
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 position, final B block) throws WorldEditException {
        if (this.region.contains(position)) {
            final int x = position.getBlockX();
            final int y = position.getBlockY();
            final int z = position.getBlockZ();
            return this.setBlock(x, y, z, block);
        }
        return false;
    }
    
    @Override
    public boolean setTile(int x, int y, int z, final CompoundTag tag) {
        x -= this.offset.getX();
        y -= this.offset.getY();
        z -= this.offset.getZ();
        return this.getParent().setTile(x, y, z, tag);
    }
    
    public boolean setTile(final BlockVector3 position, final CompoundTag tag) {
        return this.setTile(position.getX(), position.getY(), position.getZ(), tag);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(int x, int y, int z, final B block) throws WorldEditException {
        x -= this.offset.getX();
        y -= this.offset.getY();
        z -= this.offset.getZ();
        return this.parent.setBlock(x, y, z, block);
    }
    
    @Override
    public boolean hasBiomes() {
        return this.getParent().hasBiomes();
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        if (!this.region.contains(position)) {
            return null;
        }
        final int x = position.getBlockX() - this.offset.getX();
        final int y = position.getBlockY() - this.offset.getY();
        final int z = position.getBlockZ() - this.offset.getZ();
        return this.getParent().getBiomeType(x, y, z);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        final int x = position.getBlockX() - this.offset.getX();
        final int y = position.getBlockY() - this.offset.getY();
        final int z = position.getBlockZ() - this.offset.getZ();
        return this.getParent().setBiome(x, y, z, biome);
    }
    
    @Override
    public boolean setBiome(int x, int y, int z, final BiomeType biome) {
        x -= this.offset.getX();
        y -= this.offset.getY();
        z -= this.offset.getZ();
        return this.getParent().setBiome(x, y, z, biome);
    }
    
    @Override
    public List<? extends Entity> getEntities(Region region) {
        region = region.clone();
        region.shift(BlockVector3.ZERO.subtract(this.offset));
        return this.getParent().getEntities(region).stream().map(e -> {
            if (e instanceof final ClipboardEntity ce) {
                final Location oldloc = ce.getLocation();
                final Location loc = new Location(oldloc.getExtent(), oldloc.getX() + this.offset.getBlockX(), oldloc.getY() + this.offset.getBlockY(), oldloc.getZ() + this.offset.getBlockZ(), oldloc.getYaw(), oldloc.getPitch());
                return new ClipboardEntity(loc, ce.entity);
            }
            else {
                return e;
            }
        }).collect((Collector<? super Object, ?, List<? extends Entity>>)Collectors.toList());
    }
    
    @Override
    public List<? extends Entity> getEntities() {
        return this.getParent().getEntities().stream().map(e -> {
            if (e instanceof final ClipboardEntity ce) {
                final Location oldloc = ce.getLocation();
                final Location loc = new Location(oldloc.getExtent(), oldloc.getX() + this.offset.getBlockX(), oldloc.getY() + this.offset.getBlockY(), oldloc.getZ() + this.offset.getBlockZ(), oldloc.getYaw(), oldloc.getPitch());
                return new ClipboardEntity(loc, ce.entity);
            }
            else {
                return e;
            }
        }).collect((Collector<? super Object, ?, List<? extends Entity>>)Collectors.toList());
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        final Location l = new Location(location.getExtent(), location.getX() - this.offset.getBlockX(), location.getY() - this.offset.getBlockY(), location.getZ() - this.offset.getBlockZ(), location.getYaw(), location.getPitch());
        return this.getParent().createEntity(l, entity);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        final Location l = new Location(location.getExtent(), location.getX() - this.offset.getBlockX(), location.getY() - this.offset.getBlockY(), location.getZ() - this.offset.getBlockZ(), location.getYaw(), location.getPitch());
        return this.getParent().createEntity(l, entity, uuid);
    }
    
    @Override
    public void removeEntity(int x, int y, int z, final UUID uuid) {
        x -= this.offset.getX();
        y -= this.offset.getY();
        z -= this.offset.getZ();
        this.getParent().removeEntity(x, y, z, uuid);
    }
    
    @Override
    public BlockState getBlock(int x, int y, int z) {
        x -= this.offset.getX();
        y -= this.offset.getY();
        z -= this.offset.getZ();
        return this.getParent().getBlock(x, y, z);
    }
    
    @Override
    public BaseBlock getFullBlock(int x, int y, int z) {
        x -= this.offset.getX();
        y -= this.offset.getY();
        z -= this.offset.getZ();
        return this.getParent().getFullBlock(x, y, z);
    }
    
    @Override
    public BiomeType getBiomeType(int x, int y, int z) {
        x -= this.offset.getX();
        y -= this.offset.getY();
        z -= this.offset.getZ();
        return this.getParent().getBiomeType(x, y, z);
    }
    
    @Nonnull
    @Override
    public Iterator<BlockVector3> iterator() {
        final OffsetBlockVector3 mutable = new OffsetBlockVector3(this.offset);
        final Iterator<BlockVector3> iterator = this.getParent().iterator();
        final OffsetBlockVector3 obj = mutable;
        Objects.requireNonNull(obj);
        return Iterators.transform((Iterator)iterator, obj::init);
    }
    
    @Override
    public Iterator<BlockVector2> iterator2d() {
        final MutableBlockVector2 mutable = new MutableBlockVector2();
        return Iterators.transform((Iterator)this.getParent().iterator2d(), input -> mutable.setComponents(input.getX() + this.offset.getX(), input.getZ() + this.offset.getZ()));
    }
    
    @Override
    public Iterator<BlockVector3> iterator(final Order order) {
        final OffsetBlockVector3 mutable = new OffsetBlockVector3(this.offset);
        final Iterator<BlockVector3> iterator = this.getParent().iterator(order);
        final OffsetBlockVector3 obj = mutable;
        Objects.requireNonNull(obj);
        return Iterators.transform((Iterator)iterator, obj::init);
    }
    
    @Override
    public BlockVector3 getDimensions() {
        return this.parent.getDimensions();
    }
    
    @Override
    public void removeEntity(final Entity entity) {
        this.parent.removeEntity(entity);
    }
    
    public Clipboard getParent() {
        return this.parent;
    }
    
    @Override
    public void close() {
        this.parent.close();
    }
    
    @Override
    public void flush() {
        this.parent.flush();
    }
    
    public static class ClipboardEntity implements Entity
    {
        private final BaseEntity entity;
        private final Clipboard clipboard;
        private final double x;
        private final double y;
        private final double z;
        private final float yaw;
        private final float pitch;
        
        public ClipboardEntity(final Location loc, final BaseEntity entity) {
            this((Clipboard)loc.getExtent(), loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch(), entity);
        }
        
        public ClipboardEntity(final Clipboard clipboard, final double x, final double y, final double z, final float yaw, final float pitch, final BaseEntity entity) {
            Preconditions.checkNotNull((Object)entity);
            Preconditions.checkNotNull((Object)clipboard);
            this.clipboard = clipboard;
            this.x = x;
            this.y = y;
            this.z = z;
            this.yaw = yaw;
            this.pitch = pitch;
            this.entity = new BaseEntity(entity);
        }
        
        @Override
        public boolean remove() {
            this.clipboard.removeEntity(this);
            return true;
        }
        
        @Nullable
        @Override
        public <T> T getFacet(final Class<? extends T> cls) {
            return null;
        }
        
        BaseEntity getEntity() {
            return this.entity;
        }
        
        @Override
        public BaseEntity getState() {
            return new BaseEntity(this.entity);
        }
        
        @Override
        public Location getLocation() {
            return new Location(this.clipboard, this.x, this.y, this.z, this.yaw, this.pitch);
        }
        
        @Override
        public Extent getExtent() {
            return this.clipboard;
        }
        
        @Override
        public boolean setLocation(final Location loc) {
            this.clipboard.removeEntity(this);
            final Entity result = this.clipboard.createEntity(loc, this.entity);
            return result != null;
        }
    }
}
