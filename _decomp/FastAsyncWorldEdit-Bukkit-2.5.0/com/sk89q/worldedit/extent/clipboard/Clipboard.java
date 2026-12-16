// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard;

import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.EditSessionBuilder;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.util.MaskTraverser;
import com.sk89q.worldedit.function.operation.ForwardExtentCopy;
import com.sk89q.worldedit.extent.transform.BlockTransformExtent;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.FileOutputStream;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import java.io.File;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.world.World;
import com.fastasyncworldedit.core.queue.Filter;
import java.net.URI;
import com.sk89q.worldedit.regions.Regions;
import com.sk89q.worldedit.math.BlockVector2;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.fastasyncworldedit.core.function.visitor.Order;
import com.sk89q.worldedit.entity.Entity;
import com.fastasyncworldedit.core.extent.clipboard.MemoryOptimizedClipboard;
import com.fastasyncworldedit.core.extent.clipboard.CPUOptimizedClipboard;
import com.fastasyncworldedit.core.extent.clipboard.DiskOptimizedClipboard;
import com.fastasyncworldedit.core.configuration.Settings;
import java.util.UUID;
import com.sk89q.worldedit.EditSession;
import com.fastasyncworldedit.core.extent.clipboard.ReadOnlyClipboard;
import com.sk89q.worldedit.WorldEdit;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.regions.Region;
import java.io.Flushable;
import java.io.Closeable;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;

public interface Clipboard extends Extent, Iterable<BlockVector3>, Closeable, Flushable
{
    default Clipboard create(final Region region) {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)region.getWorld(), (Object)"World cannot be null (use the other constructor for the region)");
        final EditSession session = WorldEdit.getInstance().newEditSessionBuilder().world(region.getWorld()).allowedRegionsEverywhere().build();
        return ReadOnlyClipboard.of(session, region);
    }
    
    default Clipboard create(final Region region, final UUID uuid) {
        if (Settings.settings().CLIPBOARD.USE_DISK) {
            return new DiskOptimizedClipboard(region, uuid);
        }
        if (Settings.settings().CLIPBOARD.COMPRESSION_LEVEL == 0) {
            return new CPUOptimizedClipboard(region);
        }
        return new MemoryOptimizedClipboard(region);
    }
    
    Region getRegion();
    
    BlockVector3 getDimensions();
    
    BlockVector3 getOrigin();
    
    void setOrigin(final BlockVector3 origin);
    
    default boolean hasBiomes() {
        return false;
    }
    
    void removeEntity(final Entity entity);
    
    default int getWidth() {
        return this.getDimensions().getBlockX();
    }
    
    default int getHeight() {
        return this.getDimensions().getBlockY();
    }
    
    default int getLength() {
        return this.getDimensions().getBlockZ();
    }
    
    default int getArea() {
        return this.getWidth() * this.getLength();
    }
    
    default int getVolume() {
        return this.getWidth() * this.getHeight() * this.getLength();
    }
    
    default Iterator<BlockVector3> iterator(final Order order) {
        return order.create(this.getRegion());
    }
    
    @Nonnull
    default Iterator<BlockVector3> iterator() {
        return this.getRegion().iterator();
    }
    
    default Iterator<BlockVector2> iterator2d() {
        return Regions.asFlatRegion(this.getRegion()).asFlatRegion().iterator();
    }
    
    default URI getURI() {
        return null;
    }
    
    default <T extends Filter> T apply(final Region region, final T filter, final boolean full) {
        if (region.equals(this.getRegion())) {
            return this.apply(this, filter);
        }
        return this.apply(region, filter);
    }
    
    default void close() {
    }
    
    default void flush() {
    }
    
    default EditSession paste(final World world, final BlockVector3 to) {
        return this.paste(world, to, true, true, null);
    }
    
    default void save(final File file, final ClipboardFormat format) throws IOException {
        Preconditions.checkNotNull((Object)file);
        Preconditions.checkNotNull((Object)format);
        if (!file.exists()) {
            final File parent = file.getParentFile();
            if (parent != null) {
                parent.mkdirs();
            }
            file.createNewFile();
        }
        this.save(new FileOutputStream(file), format);
    }
    
    default void save(final OutputStream stream, final ClipboardFormat format) throws IOException {
        Preconditions.checkNotNull((Object)stream);
        Preconditions.checkNotNull((Object)format);
        try (final ClipboardWriter writer = format.getWriter(stream)) {
            writer.write(this);
        }
    }
    
    default EditSession paste(final World world, final BlockVector3 to, final boolean allowUndo, final boolean pasteAir, @Nullable final Transform transform) {
        return this.paste(world, to, allowUndo, pasteAir, true, transform);
    }
    
    default EditSession paste(final World world, final BlockVector3 to, final boolean allowUndo, final boolean pasteAir, final boolean pasteEntities, @Nullable final Transform transform) {
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)to);
        EditSession editSession;
        if (world instanceof final EditSession editSession2) {
            editSession = editSession2;
        }
        else {
            final EditSessionBuilder builder = WorldEdit.getInstance().newEditSessionBuilder().world(world).checkMemory(false).allowedRegionsEverywhere().limitUnlimited();
            if (allowUndo) {
                editSession = builder.build();
            }
            else {
                editSession = builder.changeSetNull().fastMode(true).build();
            }
        }
        Extent extent = this;
        final Mask sourceMask = editSession.getSourceMask();
        if (transform != null && !transform.isIdentity()) {
            extent = new BlockTransformExtent(this, transform);
        }
        else if (sourceMask == null) {
            this.paste(editSession, to, pasteAir, pasteEntities, this.hasBiomes());
            editSession.flushQueue();
            return editSession;
        }
        final ForwardExtentCopy copy = new ForwardExtentCopy(extent, this.getRegion(), this.getOrigin(), editSession, to);
        if (transform != null && !transform.isIdentity()) {
            copy.setTransform(transform);
        }
        copy.setCopyingEntities(pasteEntities);
        if (sourceMask != null) {
            new MaskTraverser(sourceMask).reset(extent);
            copy.setSourceMask(sourceMask);
            editSession.setSourceMask(null);
        }
        if (!pasteAir) {
            copy.setSourceMask(new ExistingBlockMask(this));
        }
        try {
            Operations.completeLegacy(copy);
        }
        finally {
            editSession.close();
        }
        return editSession;
    }
    
    default void paste(Extent extent, final BlockVector3 to, final boolean pasteAir, @Nullable final Transform transform) {
        if (extent instanceof final World world) {
            final EditSessionBuilder builder = WorldEdit.getInstance().newEditSessionBuilder().world(world).checkMemory(false).allowedRegionsEverywhere().limitUnlimited().changeSetNull();
            extent = builder.build();
        }
        Extent source = this;
        if (transform != null && !transform.isIdentity()) {
            source = new BlockTransformExtent(this, transform);
        }
        final ForwardExtentCopy copy = new ForwardExtentCopy(source, this.getRegion(), this.getOrigin(), extent, to);
        if (transform != null) {
            copy.setTransform(transform);
        }
        copy.setCopyingBiomes(this.hasBiomes());
        if (extent instanceof final EditSession editSession) {
            final Mask sourceMask = editSession.getSourceMask();
            if (sourceMask != null) {
                new MaskTraverser(sourceMask).reset(extent);
                copy.setSourceMask(sourceMask);
                editSession.setSourceMask(null);
            }
        }
        if (!pasteAir) {
            copy.setSourceMask(new ExistingBlockMask(this));
        }
        Operations.completeBlindly(copy);
    }
    
    default void paste(final Extent extent, final BlockVector3 to, final boolean pasteAir) {
        this.paste(extent, to, pasteAir, false, false);
    }
    
    default void paste(Extent extent, final BlockVector3 to, final boolean pasteAir, final boolean pasteEntities, boolean pasteBiomes) {
        if (extent instanceof final World world) {
            final EditSessionBuilder builder = WorldEdit.getInstance().newEditSessionBuilder().world(world).checkMemory(false).allowedRegionsEverywhere().limitUnlimited().changeSetNull();
            extent = builder.build();
        }
        final BlockVector3 origin = this.getOrigin();
        final int relx = to.getBlockX() - origin.getBlockX();
        final int rely = to.getBlockY() - origin.getBlockY();
        final int relz = to.getBlockZ() - origin.getBlockZ();
        pasteBiomes &= this.hasBiomes();
        for (final BlockVector3 pos : this) {
            final BaseBlock block = pos.getFullBlock(this);
            final int xx = pos.getX() + relx;
            final int yy = pos.getY() + rely;
            final int zz = pos.getZ() + relz;
            if (pasteBiomes) {
                extent.setBiome(xx, yy, zz, pos.getBiome(this));
            }
            if (!pasteAir && block.getBlockType().getMaterial().isAir()) {
                continue;
            }
            extent.setBlock(xx, yy, zz, block);
        }
        final int entityOffsetX = to.getBlockX() - origin.getBlockX();
        final int entityOffsetY = to.getBlockY() - origin.getBlockY();
        final int entityOffsetZ = to.getBlockZ() - origin.getBlockZ();
        if (pasteEntities) {
            for (final Entity entity : this.getEntities()) {
                if (entity.getState() != null && entity.getState().getType().getId().equals("minecraft:player")) {
                    continue;
                }
                final Location pos2 = entity.getLocation();
                final Location newPos = new Location(pos2.getExtent(), pos2.getX() + entityOffsetX, pos2.getY() + entityOffsetY, pos2.getZ() + entityOffsetZ, pos2.getYaw(), pos2.getPitch());
                extent.createEntity(newPos, entity.getState());
            }
        }
    }
}
