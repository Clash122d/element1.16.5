// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.operation;

import com.google.common.collect.ImmutableList;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.function.EntityFunction;
import com.google.common.collect.Lists;
import com.sk89q.worldedit.function.entity.ExtentEntityCopy;
import java.util.Collections;
import com.sk89q.worldedit.entity.metadata.EntityProperties;
import com.fastasyncworldedit.core.queue.implementation.ParallelQueueExtent;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.fastasyncworldedit.core.function.RegionMaskTestFunction;
import com.fastasyncworldedit.core.function.block.CombinedBlockCopy;
import com.fastasyncworldedit.core.function.block.BiomeCopy;
import com.sk89q.worldedit.function.RegionMaskingFilter;
import com.fastasyncworldedit.core.util.MaskTraverser;
import com.sk89q.worldedit.function.CombinedRegionFunction;
import com.fastasyncworldedit.core.function.visitor.IntersectRegionFunction;
import com.fastasyncworldedit.core.function.block.SimpleBlockCopy;
import com.fastasyncworldedit.core.extent.PositionTransformExtent;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.fastasyncworldedit.core.extent.BlockTranslateExtent;
import com.sk89q.worldedit.regions.FlatRegion;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.transform.Identity;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.visitor.EntityVisitor;
import com.sk89q.worldedit.function.visitor.RegionVisitor;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extent.Extent;

public class ForwardExtentCopy implements Operation
{
    private final Extent source;
    private final Extent destination;
    private final Region region;
    private final BlockVector3 from;
    private final BlockVector3 to;
    private int repetitions;
    private Mask sourceMask;
    private boolean removingEntities;
    private boolean copyingEntities;
    private boolean copyingBiomes;
    private RegionFunction sourceFunction;
    private Transform transform;
    private Transform currentTransform;
    private RegionFunction filterFunction;
    private RegionVisitor lastBiomeVisitor;
    private EntityVisitor lastEntityVisitor;
    private int affectedBlocks;
    private int affectedBiomeCols;
    private int affectedEntities;
    
    public ForwardExtentCopy(final Extent source, final Region region, final Extent destination, final BlockVector3 to) {
        this(source, region, region.getMinimumPoint(), destination, to);
    }
    
    public ForwardExtentCopy(final Extent source, final Region region, final BlockVector3 from, final Extent destination, final BlockVector3 to) {
        this.repetitions = 1;
        this.sourceMask = Masks.alwaysTrue();
        this.copyingEntities = true;
        this.sourceFunction = null;
        this.transform = new Identity();
        this.currentTransform = null;
        Preconditions.checkNotNull((Object)source);
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)from);
        Preconditions.checkNotNull((Object)destination);
        Preconditions.checkNotNull((Object)to);
        this.source = source;
        this.destination = destination;
        this.region = region;
        this.from = from;
        this.to = to;
    }
    
    public Transform getTransform() {
        return this.transform;
    }
    
    public void setTransform(final Transform transform) {
        Preconditions.checkNotNull((Object)transform);
        this.transform = transform;
    }
    
    public Mask getSourceMask() {
        return this.sourceMask;
    }
    
    public void setSourceMask(final Mask sourceMask) {
        Preconditions.checkNotNull((Object)sourceMask);
        this.sourceMask = sourceMask;
    }
    
    public void setFilterFunction(final RegionFunction filterFunction) {
        this.filterFunction = filterFunction;
    }
    
    public RegionFunction getSourceFunction() {
        return this.sourceFunction;
    }
    
    public void setSourceFunction(final RegionFunction function) {
        this.sourceFunction = function;
    }
    
    public int getRepetitions() {
        return this.repetitions;
    }
    
    public void setRepetitions(final int repetitions) {
        Preconditions.checkArgument(repetitions >= 0, (Object)"number of repetitions must be non-negative");
        this.repetitions = repetitions;
    }
    
    public boolean isCopyingEntities() {
        return this.copyingEntities;
    }
    
    public void setCopyingEntities(final boolean copyingEntities) {
        this.copyingEntities = copyingEntities;
    }
    
    public boolean isRemovingEntities() {
        return this.removingEntities;
    }
    
    public void setRemovingEntities(final boolean removingEntities) {
        this.removingEntities = removingEntities;
    }
    
    public boolean isCopyingBiomes() {
        return this.copyingBiomes;
    }
    
    public void setCopyingBiomes(final boolean copyingBiomes) {
        if (copyingBiomes && !(this.region instanceof FlatRegion)) {
            throw new UnsupportedOperationException("Can't copy biomes from region that doesn't implement FlatRegion");
        }
        this.copyingBiomes = copyingBiomes;
    }
    
    public int getAffected() {
        return this.affectedBlocks + this.affectedBiomeCols + this.affectedEntities;
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        if (this.currentTransform == null) {
            this.currentTransform = this.transform;
        }
        if (this.lastBiomeVisitor != null) {
            this.affectedBiomeCols += this.lastBiomeVisitor.getAffected();
            this.lastBiomeVisitor = null;
        }
        if (this.lastEntityVisitor != null) {
            this.affectedEntities += this.lastEntityVisitor.getAffected();
            this.lastEntityVisitor = null;
        }
        Extent finalDest = this.destination;
        final BlockVector3 translation = this.to.subtract(this.from);
        if (!translation.equals(BlockVector3.ZERO)) {
            finalDest = new BlockTranslateExtent(finalDest, translation.getBlockX(), translation.getBlockY(), translation.getBlockZ());
        }
        RegionVisitor blockCopy = null;
        PositionTransformExtent transExt = null;
        if (!this.currentTransform.isIdentity()) {
            if (!(this.currentTransform instanceof AffineTransform) || ((AffineTransform)this.currentTransform).isOffAxis()) {
                transExt = new PositionTransformExtent(this.source, this.currentTransform.inverse());
                transExt.setOrigin(this.from);
                RegionFunction copy = new SimpleBlockCopy(transExt, finalDest);
                if (this.filterFunction != null) {
                    copy = new IntersectRegionFunction(new RegionFunction[] { this.filterFunction, copy });
                }
                if (this.sourceFunction != null) {
                    copy = CombinedRegionFunction.combine(copy, this.sourceFunction);
                }
                if (this.sourceMask != Masks.alwaysTrue()) {
                    new MaskTraverser(this.sourceMask).reset(transExt);
                    copy = new RegionMaskingFilter(this.source, this.sourceMask, copy);
                }
                if (this.copyingBiomes && (this.source.isWorld() || this.region instanceof FlatRegion)) {
                    copy = CombinedRegionFunction.combine(copy, new BiomeCopy(this.source, finalDest));
                }
                blockCopy = new BackwardsExtentBlockCopy(this.region, this.from, this.transform, copy);
            }
            else {
                transExt = new PositionTransformExtent(finalDest, this.currentTransform);
                transExt.setOrigin(this.from);
                finalDest = transExt;
            }
        }
        if (blockCopy == null) {
            RegionFunction maskFunc = null;
            RegionFunction copy;
            if (this.sourceFunction != null) {
                final BlockVector3 disAbs = translation.abs();
                final BlockVector3 size = this.region.getMaximumPoint().subtract(this.region.getMinimumPoint()).add(1, 1, 1);
                final boolean overlap = disAbs.getBlockX() < size.getBlockX() && disAbs.getBlockY() < size.getBlockY() && disAbs.getBlockZ() < size.getBlockZ();
                RegionFunction copySrcFunc = this.sourceFunction;
                if (overlap && translation.length() != 0.0) {
                    final int x = translation.getBlockX();
                    final int y = translation.getBlockY();
                    final int z = translation.getBlockZ();
                    maskFunc = (position -> {
                        final BlockVector3 bv = BlockVector3.at(position.getBlockX() + x, position.getBlockY() + y, position.getBlockZ() + z);
                        return this.region.contains(bv) && this.sourceFunction.apply(bv);
                    });
                    copySrcFunc = (position -> {
                        final BlockVector3 bv2 = BlockVector3.at(position.getBlockX() - x, position.getBlockY() - y, position.getBlockZ() - z);
                        return !this.region.contains(bv2) && this.sourceFunction.apply(position);
                    });
                }
                copy = new CombinedBlockCopy(this.source, finalDest, copySrcFunc);
            }
            else {
                copy = new SimpleBlockCopy(this.source, finalDest);
            }
            if (this.filterFunction != null) {
                copy = new IntersectRegionFunction(new RegionFunction[] { this.filterFunction, copy });
            }
            if (this.sourceMask != Masks.alwaysTrue()) {
                if (maskFunc != null) {
                    copy = new RegionMaskTestFunction(this.sourceMask, copy, maskFunc);
                }
                else {
                    copy = new RegionMaskingFilter(this.source, this.sourceMask, copy);
                }
            }
            if (this.copyingBiomes && (this.source.isWorld() || this.region instanceof FlatRegion)) {
                copy = CombinedRegionFunction.combine(copy, new BiomeCopy(this.source, finalDest));
            }
            final ExtentTraverser<ParallelQueueExtent> queueTraverser = new ExtentTraverser(finalDest).find(ParallelQueueExtent.class);
            final Extent preloader = (queueTraverser != null) ? queueTraverser.get() : this.source;
            blockCopy = new RegionVisitor(this.region, copy, preloader);
        }
        List<? extends Entity> entities;
        if (this.copyingEntities) {
            entities = this.source.getEntities(this.region);
            entities.removeIf(entity -> {
                final EntityProperties properties = entity.getFacet((Class<? extends EntityProperties>)EntityProperties.class);
                return properties != null && !properties.isPasteable();
            });
        }
        else {
            entities = Collections.emptyList();
        }
        for (int i = 0; i < this.repetitions; ++i) {
            Operations.completeBlindly(blockCopy);
            if (!entities.isEmpty()) {
                final ExtentEntityCopy entityCopy = new ExtentEntityCopy(this.source, this.from.toVector3(), this.destination, this.to.toVector3(), this.currentTransform);
                entityCopy.setRemoving(this.removingEntities);
                final List<? extends Entity> entities2 = Lists.newArrayList((Iterable)this.source.getEntities(this.region));
                entities2.removeIf(entity -> {
                    final EntityProperties properties2 = entity.getFacet((Class<? extends EntityProperties>)EntityProperties.class);
                    return properties2 != null && !properties2.isPasteable();
                });
                final EntityVisitor entityVisitor = new EntityVisitor(entities.iterator(), entityCopy);
                Operations.completeBlindly(entityVisitor);
                this.affectedEntities += entityVisitor.getAffected();
            }
            if (transExt != null) {
                transExt.setTransform(this.currentTransform = this.currentTransform.combine(this.transform));
            }
        }
        this.affectedBlocks += blockCopy.getAffected();
        return null;
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public Iterable<Component> getStatusMessages() {
        return (Iterable<Component>)ImmutableList.of((Object)Caption.of("worldedit.operation.affected.block", TextComponent.of(this.affectedBlocks)), (Object)Caption.of("worldedit.operation.affected.biome", TextComponent.of(this.affectedBiomeCols)), (Object)Caption.of("worldedit.operation.affected.entity", TextComponent.of(this.affectedEntities)));
    }
}
