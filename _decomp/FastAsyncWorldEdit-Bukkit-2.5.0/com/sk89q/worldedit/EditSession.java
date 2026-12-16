// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.fastasyncworldedit.core.math.random.SimplexNoise;
import java.util.concurrent.ThreadLocalRandom;
import com.fastasyncworldedit.core.extent.clipboard.WorldCopyClipboard;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.fastasyncworldedit.core.function.generator.OreGen;
import com.fastasyncworldedit.core.function.generator.Resource;
import com.fastasyncworldedit.core.function.generator.SchemGen;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.fastasyncworldedit.core.extent.SingleRegionExtent;
import com.fastasyncworldedit.core.function.generator.GenBase;
import java.util.UUID;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.entity.Entity;
import com.fastasyncworldedit.core.util.task.RunnableVal;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.math.BlockVector2;
import com.fastasyncworldedit.core.math.MutableBlockVector2;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.regions.shape.ArbitraryBiomeShape;
import java.util.concurrent.atomic.AtomicInteger;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.math.interpolation.Interpolation;
import com.sk89q.worldedit.math.interpolation.KochanekBartelsInterpolation;
import com.sk89q.worldedit.math.interpolation.Node;
import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import com.fastasyncworldedit.core.util.collection.BlockVector3Set;
import com.sk89q.worldedit.internal.expression.EvaluationException;
import com.sk89q.worldedit.internal.expression.ExpressionTimeoutException;
import com.sk89q.worldedit.world.registry.LegacyMapper;
import com.sk89q.worldedit.regions.shape.ArbitraryShape;
import com.sk89q.worldedit.internal.expression.ExpressionEnvironment;
import com.sk89q.worldedit.regions.shape.WorldEditExpressionEnvironment;
import java.util.function.Supplier;
import com.sk89q.worldedit.internal.expression.LocalSlot;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.sk89q.worldedit.util.Countable;
import com.sk89q.worldedit.function.generator.ForestGenerator;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.function.mask.Mask2D;
import com.sk89q.worldedit.math.noise.NoiseGenerator;
import com.sk89q.worldedit.function.mask.NoiseFilter2D;
import com.sk89q.worldedit.math.noise.RandomNoise;
import com.sk89q.worldedit.function.GroundFunction;
import com.sk89q.worldedit.function.generator.GardenPatchGenerator;
import com.sk89q.worldedit.regions.CylinderRegion;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.registry.state.Property;
import com.sk89q.worldedit.function.block.SnowSimulator;
import com.sk89q.worldedit.function.visitor.NonRisingVisitor;
import com.fastasyncworldedit.core.function.mask.SingleBlockTypeMask;
import com.sk89q.worldedit.function.pattern.WaterloggedRemover;
import com.fastasyncworldedit.core.function.mask.MaskUnion;
import com.sk89q.worldedit.function.mask.BlockStateMask;
import com.fastasyncworldedit.core.function.mask.BlockMaskBuilder;
import com.sk89q.worldedit.function.mask.BlockTypeMask;
import com.fastasyncworldedit.core.function.pattern.ExistingPattern;
import com.sk89q.worldedit.regions.RegionIntersection;
import com.sk89q.worldedit.regions.NullRegion;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.sk89q.worldedit.function.operation.ForwardExtentCopy;
import com.sk89q.worldedit.function.LayerFunction;
import com.sk89q.worldedit.function.visitor.LayerVisitor;
import com.sk89q.worldedit.function.block.Naturalizer;
import com.sk89q.worldedit.function.FlatRegionFunction;
import com.sk89q.worldedit.function.visitor.FlatRegionVisitor;
import com.fastasyncworldedit.core.function.SurfaceRegionFunction;
import com.sk89q.worldedit.function.util.RegionOffset;
import com.fastasyncworldedit.core.function.mask.WallMakeMask;
import com.sk89q.worldedit.regions.shape.RegionShape;
import com.sk89q.worldedit.math.MathUtils;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.function.visitor.DownwardVisitor;
import com.sk89q.worldedit.function.mask.BoundedHeightMask;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.sk89q.worldedit.function.RegionFunction;
import com.fastasyncworldedit.core.function.visitor.DirectionalVisitor;
import com.sk89q.worldedit.function.block.BlockReplace;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.sk89q.worldedit.function.mask.RegionMask;
import com.sk89q.worldedit.regions.EllipsoidRegion;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.regions.FlatRegion;
import com.sk89q.worldedit.function.visitor.RegionVisitor;
import com.sk89q.worldedit.regions.Regions;
import com.fastasyncworldedit.core.queue.implementation.preloader.Preloader;
import java.io.IOException;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.extent.processor.lighting.NullRelighter;
import com.sk89q.worldedit.util.collection.BlockMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.operation.ChangeSetExecutor;
import com.sk89q.worldedit.history.UndoContext;
import java.util.Set;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.biome.BiomeType;
import java.util.Iterator;
import java.util.Collections;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.extent.inventory.BlockBagExtent;
import com.fastasyncworldedit.core.history.changeset.BlockBagChangeSet;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Map;
import com.sk89q.worldedit.util.SideEffectSet;
import com.sk89q.worldedit.extent.world.SurvivalModeExtent;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import java.util.Collection;
import java.util.HashSet;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import com.fastasyncworldedit.core.function.mask.ResettableMask;
import com.fastasyncworldedit.core.util.MaskTraverser;
import com.sk89q.worldedit.function.mask.Masks;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.fastasyncworldedit.core.extent.SourceMaskExtent;
import com.sk89q.worldedit.extent.MaskingExtent;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.history.changeset.ChangeSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import com.fastasyncworldedit.core.extent.FaweRegionExtent;
import com.fastasyncworldedit.core.extent.ProcessedWEExtent;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extension.platform.Capability;
import java.util.ArrayList;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.extent.processor.lighting.Relighter;
import com.sk89q.worldedit.extent.TracingExtent;
import com.sk89q.worldedit.extent.world.WatchdogTickingExtent;
import java.util.List;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.fastasyncworldedit.core.history.changeset.AbstractChangeSet;
import com.fastasyncworldedit.core.limit.FaweLimit;
import javax.annotation.Nullable;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.world.World;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.extent.PassthroughExtent;

public class EditSession extends PassthroughExtent implements AutoCloseable
{
    private static final Logger LOGGER;
    protected final World world;
    @Nullable
    private final Actor actor;
    private final FaweLimit originalLimit;
    private final FaweLimit limit;
    private AbstractChangeSet changeSet;
    private boolean history;
    private final MutableBlockVector3 mutableBlockVector3;
    private int changes;
    private final BlockBag blockBag;
    private final Extent bypassHistory;
    private final Extent bypassAll;
    private final int minY;
    private final int maxY;
    private final List<WatchdogTickingExtent> watchdogExtents;
    @Nullable
    private final List<TracingExtent> tracingExtents;
    private final Relighter relighter;
    private final boolean wnaMode;
    @Nullable
    private final Region[] allowedRegions;
    private static final BlockVector3[] recurseDirections;
    
    EditSession(final EditSessionBuilder builder) {
        super(builder.compile().getExtent());
        this.mutableBlockVector3 = new MutableBlockVector3();
        this.changes = 0;
        this.watchdogExtents = new ArrayList<WatchdogTickingExtent>(2);
        this.world = builder.getWorld();
        this.bypassHistory = builder.getBypassHistory();
        this.bypassAll = builder.getBypassAll();
        this.originalLimit = builder.getLimit();
        this.limit = builder.getLimit().copy();
        this.actor = builder.getActor();
        this.changeSet = builder.getChangeTask();
        this.minY = ((this.world != null) ? this.world.getMinY() : WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMinY());
        this.maxY = ((this.world != null) ? this.world.getMaxY() : WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMaxY());
        this.blockBag = builder.getBlockBag();
        this.history = (this.changeSet != null);
        this.relighter = builder.getRelighter();
        this.wnaMode = builder.isWNAMode();
        if (builder.isTracing()) {
            this.tracingExtents = new ArrayList<TracingExtent>();
            Preconditions.checkNotNull((Object)this.actor, (Object)"A player is required while tracing");
        }
        else {
            this.tracingExtents = null;
        }
        this.allowedRegions = (Region[])((builder.getAllowedRegions() != null) ? ((Region[])builder.getAllowedRegions().clone()) : null);
    }
    
    public FaweLimit getLimit() {
        return this.originalLimit;
    }
    
    public void resetLimit() {
        this.limit.set(this.originalLimit);
        final ExtentTraverser<ProcessedWEExtent> find = new ExtentTraverser(this.getExtent()).find(ProcessedWEExtent.class);
        if (find != null && find.get() != null) {
            find.get().setLimit(this.limit);
        }
    }
    
    public FaweLimit getLimitUsed() {
        final FaweLimit newLimit = new FaweLimit();
        newLimit.MAX_ACTIONS = this.originalLimit.MAX_ACTIONS - this.limit.MAX_ACTIONS;
        newLimit.MAX_CHANGES = this.originalLimit.MAX_CHANGES - this.limit.MAX_CHANGES;
        newLimit.MAX_FAILS = this.originalLimit.MAX_FAILS - this.limit.MAX_FAILS;
        newLimit.MAX_CHECKS = this.originalLimit.MAX_CHECKS - this.limit.MAX_CHECKS;
        newLimit.MAX_ITERATIONS = this.originalLimit.MAX_ITERATIONS - this.limit.MAX_ITERATIONS;
        newLimit.MAX_BLOCKSTATES = this.originalLimit.MAX_BLOCKSTATES - this.limit.MAX_BLOCKSTATES;
        newLimit.MAX_ENTITIES = this.originalLimit.MAX_ENTITIES - this.limit.MAX_ENTITIES;
        newLimit.MAX_HISTORY = this.limit.MAX_HISTORY;
        return newLimit;
    }
    
    public FaweLimit getLimitLeft() {
        return this.limit;
    }
    
    public FaweRegionExtent getRegionExtent() {
        final ExtentTraverser<FaweRegionExtent> traverser = new ExtentTraverser(this.getExtent()).find(FaweRegionExtent.class);
        return (traverser == null) ? null : traverser.get();
    }
    
    public Extent getBypassAll() {
        return this.bypassAll;
    }
    
    public Extent getBypassHistory() {
        return this.bypassHistory;
    }
    
    public void setExtent(final AbstractDelegateExtent extent) {
        new ExtentTraverser<AbstractDelegateExtent>(this).setNext(extent);
    }
    
    @Nullable
    public Actor getActor() {
        return this.actor;
    }
    
    private Extent traceIfNeeded(final Extent input) {
        Extent output = input;
        if (this.tracingExtents != null) {
            final TracingExtent newExtent = (TracingExtent)(output = new TracingExtent(input));
            this.tracingExtents.add(newExtent);
        }
        return output;
    }
    
    private boolean commitRequired() {
        return false;
    }
    
    private List<TracingExtent> getActiveTracingExtents() {
        if (this.tracingExtents == null) {
            return List.of();
        }
        return this.tracingExtents.stream().filter(TracingExtent::isActive).collect((Collector<? super Object, ?, List<TracingExtent>>)Collectors.toList());
    }
    
    public void enableStandardMode() {
        this.setBatchingChunks(true);
    }
    
    public void setReorderMode(final ReorderMode reorderMode) {
        switch (reorderMode) {
            case MULTI_STAGE: {
                this.enableQueue();
                break;
            }
            case NONE:
            case FAST: {
                this.disableQueue();
                break;
            }
            default: {
                throw new UnsupportedOperationException("Not implemented: " + reorderMode);
            }
        }
    }
    
    public ReorderMode getReorderMode() {
        if (this.isQueueEnabled()) {
            return ReorderMode.MULTI_STAGE;
        }
        return ReorderMode.FAST;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public ChangeSet getChangeSet() {
        return this.changeSet;
    }
    
    public void setRawChangeSet(@Nullable final AbstractChangeSet set) {
        this.changeSet = set;
        ++this.changes;
    }
    
    @Deprecated
    public long getBlockChangeLimit() {
        return this.originalLimit.MAX_CHANGES;
    }
    
    public void setBlockChangeLimit(final long limit) {
        this.limit.MAX_CHANGES = limit;
    }
    
    @Deprecated
    @Override
    public boolean isQueueEnabled() {
        return true;
    }
    
    @Deprecated
    @Override
    public void enableQueue() {
        super.enableQueue();
    }
    
    @Deprecated
    @Override
    public void disableQueue() {
        super.disableQueue();
    }
    
    public Mask getMask() {
        final ExtentTraverser<MaskingExtent> maskingExtent = new ExtentTraverser(this.getExtent()).find(MaskingExtent.class);
        return (maskingExtent != null) ? maskingExtent.get().getMask() : null;
    }
    
    public Mask getSourceMask() {
        final ExtentTraverser<SourceMaskExtent> maskingExtent = new ExtentTraverser(this.getExtent()).find(SourceMaskExtent.class);
        return (maskingExtent != null) ? maskingExtent.get().getMask() : null;
    }
    
    @Nullable
    public Region[] getAllowedRegions() {
        return this.allowedRegions;
    }
    
    public void addTransform(final ResettableExtent transform) {
        Preconditions.checkNotNull((Object)transform);
        transform.setExtent(this.getExtent());
        new ExtentTraverser<ResettableExtent>((ResettableExtent)this).setNext(transform);
    }
    
    @Nullable
    public ResettableExtent getTransform() {
        final ExtentTraverser<ResettableExtent> traverser = new ExtentTraverser(this.getExtent()).find(ResettableExtent.class);
        if (traverser != null) {
            return traverser.get();
        }
        return null;
    }
    
    public void setSourceMask(Mask mask) {
        if (mask == null) {
            mask = Masks.alwaysTrue();
        }
        else {
            new MaskTraverser(mask).reset(this);
        }
        final ExtentTraverser<SourceMaskExtent> maskingExtent = new ExtentTraverser(this.getExtent()).find(SourceMaskExtent.class);
        if (maskingExtent != null && maskingExtent.get() != null) {
            final Mask oldMask = maskingExtent.get().getMask();
            if (oldMask instanceof final ResettableMask resettableMask) {
                resettableMask.reset();
            }
            maskingExtent.get().setMask(mask);
        }
        else if (mask != Masks.alwaysTrue()) {
            final SourceMaskExtent next = new SourceMaskExtent(this.getExtent(), mask);
            new ExtentTraverser<SourceMaskExtent>((SourceMaskExtent)this).setNext(next);
        }
    }
    
    public void addSourceMask(Mask mask) {
        Preconditions.checkNotNull((Object)mask);
        final Mask existing = this.getSourceMask();
        if (existing != null) {
            if (existing instanceof final MaskIntersection maskIntersection) {
                final Collection<Mask> masks = new HashSet<Mask>(maskIntersection.getMasks());
                masks.add(mask);
                mask = new MaskIntersection(masks);
            }
            else {
                mask = new MaskIntersection(new Mask[] { existing, mask });
            }
            mask = mask.optimize();
        }
        this.setSourceMask(mask);
    }
    
    public void setMask(Mask mask) {
        if (mask == null) {
            mask = Masks.alwaysTrue();
        }
        else {
            new MaskTraverser(mask).reset(this);
        }
        final ExtentTraverser<MaskingExtent> maskingExtent = new ExtentTraverser(this.getExtent()).find(MaskingExtent.class);
        if (maskingExtent != null && maskingExtent.get() != null) {
            final Mask oldMask = maskingExtent.get().getMask();
            if (oldMask instanceof final ResettableMask resettableMask) {
                resettableMask.reset();
            }
            maskingExtent.get().setMask(mask);
        }
        else if (mask != Masks.alwaysTrue()) {
            this.addProcessor(new MaskingExtent(this.getExtent(), mask));
        }
    }
    
    public SurvivalModeExtent getSurvivalExtent() {
        final ExtentTraverser<SurvivalModeExtent> survivalExtent = new ExtentTraverser(this.getExtent()).find(SurvivalModeExtent.class);
        if (survivalExtent != null) {
            return survivalExtent.get();
        }
        final SurvivalModeExtent survival = new SurvivalModeExtent(this.getExtent(), this.getWorld());
        this.setExtent(survival);
        return survival;
    }
    
    @Deprecated
    public void setFastMode(final boolean enabled) {
        this.disableHistory(enabled);
    }
    
    public void setSideEffectApplier(final SideEffectSet sideEffectSet) {
    }
    
    public SideEffectSet getSideEffectApplier() {
        return SideEffectSet.defaults();
    }
    
    @Deprecated
    public void disableHistory(final boolean disableHistory) {
        if (disableHistory) {
            if (this.history) {
                this.disableHistory();
                this.history = false;
            }
        }
        else if (this.history) {
            if (this.changeSet == null) {
                throw new IllegalArgumentException("History was never provided, cannot enable");
            }
            this.enableHistory(this.changeSet);
        }
    }
    
    @Deprecated
    public boolean hasFastMode() {
        return this.getChangeSet() == null;
    }
    
    public BlockBag getBlockBag() {
        return this.blockBag;
    }
    
    public void setBlockBag(final BlockBag blockBag) {
        throw new UnsupportedOperationException("TODO - this is never called anyway");
    }
    
    @Override
    public String toString() {
        return super.toString() + ":" + this.getExtent();
    }
    
    public Map<BlockType, Integer> popMissingBlocks() {
        final BlockBag bag = this.getBlockBag();
        if (bag != null) {
            bag.flushChanges();
            final ChangeSet changeSet = this.getChangeSet();
            Map<BlockType, Integer> missingBlocks;
            if (changeSet instanceof final BlockBagChangeSet set) {
                missingBlocks = set.popMissing();
            }
            else {
                final ExtentTraverser<BlockBagExtent> find = new ExtentTraverser(this.getExtent()).find(BlockBagExtent.class);
                if (find != null && find.get() != null) {
                    missingBlocks = find.get().popMissing();
                }
                else {
                    missingBlocks = null;
                }
            }
            if (missingBlocks != null && !missingBlocks.isEmpty()) {
                final StringBuilder str = new StringBuilder();
                final int size = missingBlocks.size();
                int i = 0;
                for (Map.Entry<BlockType, Integer> entry : missingBlocks.entrySet()) {
                    final BlockType type = entry.getKey();
                    final int amount = entry.getValue();
                    str.append(type.getName()).append((amount != 1) ? ("x" + amount) : "");
                    if (++i != size) {
                        str.append(", ");
                    }
                }
                this.actor.print(Caption.of("fawe.error.worldedit.some.fails.blockbag", str.toString()));
            }
        }
        return Collections.emptyMap();
    }
    
    public boolean isBatchingChunks() {
        return false;
    }
    
    public void setBatchingChunks(final boolean batchingChunks) {
        if (batchingChunks) {
            this.enableQueue();
        }
        else {
            this.disableQueue();
        }
    }
    
    public void disableBuffering() {
        this.disableQueue();
    }
    
    public boolean isTickingWatchdog() {
        return this.watchdogExtents.stream().anyMatch(WatchdogTickingExtent::isEnabled);
    }
    
    public void setTickingWatchdog(final boolean active) {
        for (final WatchdogTickingExtent extent : this.watchdogExtents) {
            extent.setEnabled(active);
        }
    }
    
    public int getBlockChangeCount() {
        return this.changes;
    }
    
    @Override
    public boolean fullySupports3DBiomes() {
        return this.getExtent().fullySupports3DBiomes();
    }
    
    @Override
    public BiomeType getBiome(final BlockVector3 position) {
        return this.getExtent().getBiome(position);
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        if (position.getY() < this.minY || position.getY() > this.maxY) {
            return false;
        }
        ++this.changes;
        return this.getExtent().setBiome(position, biome);
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        if (y < this.minY || y > this.maxY) {
            return false;
        }
        ++this.changes;
        return this.getExtent().setBiome(x, y, z, biome);
    }
    
    @Override
    public int getHighestTerrainBlock(final int x, final int z, final int minY, final int maxY) {
        for (int y = maxY; y >= minY; --y) {
            if (this.getBlock(x, y, z).getBlockType().getMaterial().isMovementBlocker()) {
                return y;
            }
        }
        return minY;
    }
    
    @Override
    public int getHighestTerrainBlock(final int x, final int z, final int minY, final int maxY, final Mask filter) {
        for (int y = maxY; y >= minY; --y) {
            if (filter.test(this.mutableBlockVector3.setComponents(x, y, z))) {
                return y;
            }
        }
        return minY;
    }
    
    public BlockType getBlockType(final int x, final int y, final int z) {
        return this.getBlock(x, y, z).getBlockType();
    }
    
    @Deprecated
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 position, final B block, final Stage stage) throws WorldEditException {
        if (position.getBlockY() < this.minY || position.getBlockY() > this.maxY) {
            return false;
        }
        ++this.changes;
        switch (stage) {
            case BEFORE_HISTORY: {
                return this.getExtent().setBlock(position, block);
            }
            case BEFORE_CHANGE: {
                return this.bypassHistory.setBlock(position, block);
            }
            case BEFORE_REORDER: {
                return this.bypassAll.setBlock(position, block);
            }
            default: {
                throw new RuntimeException("New enum entry added that is unhandled here");
            }
        }
    }
    
    @Deprecated
    public <B extends BlockStateHolder<B>> boolean rawSetBlock(final BlockVector3 position, final B block) {
        if (position.getBlockY() < this.minY || position.getBlockY() > this.maxY) {
            return false;
        }
        ++this.changes;
        try {
            return this.bypassAll.setBlock(position, block);
        }
        catch (final WorldEditException e) {
            throw new RuntimeException("Unexpected exception", e);
        }
    }
    
    public <B extends BlockStateHolder<B>> boolean smartSetBlock(final BlockVector3 position, final B block) {
        if (position.getBlockY() < this.minY || position.getBlockY() > this.maxY) {
            return false;
        }
        ++this.changes;
        try {
            return this.setBlock(position, block, Stage.BEFORE_REORDER);
        }
        catch (final WorldEditException e) {
            throw new RuntimeException("Unexpected exception", e);
        }
    }
    
    @Deprecated
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 position, final B block) throws MaxChangedBlocksException {
        if (position.getBlockY() < this.minY || position.getBlockY() > this.maxY) {
            return false;
        }
        ++this.changes;
        try {
            return this.getExtent().setBlock(position, block);
        }
        catch (final MaxChangedBlocksException e) {
            throw e;
        }
        catch (final WorldEditException e2) {
            throw new RuntimeException("Unexpected exception", e2);
        }
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) {
        if (y < this.minY || y > this.maxY) {
            return false;
        }
        ++this.changes;
        try {
            return this.getExtent().setBlock(x, y, z, block);
        }
        catch (final WorldEditException e) {
            throw new RuntimeException("Unexpected exception", e);
        }
    }
    
    public boolean setBlock(final int x, final int y, final int z, final Pattern pattern) {
        if (y < this.minY || y > this.maxY) {
            return false;
        }
        ++this.changes;
        try {
            final BlockVector3 bv = this.mutableBlockVector3.setComponents(x, y, z);
            return pattern.apply(this.getExtent(), bv, bv);
        }
        catch (final WorldEditException e) {
            throw new RuntimeException("Unexpected exception", e);
        }
    }
    
    public boolean setBlock(final BlockVector3 position, final Pattern pattern) throws MaxChangedBlocksException {
        if (position.getBlockY() < this.minY || position.getBlockY() > this.maxY) {
            return false;
        }
        ++this.changes;
        try {
            return pattern.apply(this.getExtent(), position, position);
        }
        catch (final WorldEditException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public <B extends BlockStateHolder<B>> int setBlocks(final Region region, final B block) throws MaxChangedBlocksException {
        return this.changes = super.setBlocks(region, block);
    }
    
    @Override
    public int setBlocks(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        return this.changes = super.setBlocks(region, pattern);
    }
    
    @Override
    public int setBlocks(final Set<BlockVector3> vset, final Pattern pattern) {
        return this.changes = super.setBlocks(vset, pattern);
    }
    
    public void undo(final EditSession editSession) {
        final UndoContext context = new UndoContext();
        context.setExtent(editSession.bypassAll);
        final ChangeSet changeSet = this.getChangeSet();
        this.setChangeSet(null);
        Operations.completeBlindly(ChangeSetExecutor.create(changeSet, context, ChangeSetExecutor.Type.UNDO, editSession.getBlockBag(), editSession.getLimit().INVENTORY_MODE));
        this.flushQueue();
        editSession.changes = 1;
    }
    
    public void setBlocks(final ChangeSet changeSet, final ChangeSetExecutor.Type type) {
        final UndoContext context = new UndoContext();
        context.setExtent(this.bypassAll);
        Operations.completeBlindly(ChangeSetExecutor.create(changeSet, context, type, this.getBlockBag(), this.getLimit().INVENTORY_MODE));
        this.flushQueue();
        this.changes = 1;
    }
    
    public void redo(final EditSession editSession) {
        final UndoContext context = new UndoContext();
        context.setExtent(editSession.bypassAll);
        final ChangeSet changeSet = this.getChangeSet();
        this.setChangeSet(null);
        Operations.completeBlindly(ChangeSetExecutor.create(changeSet, context, ChangeSetExecutor.Type.REDO, editSession.getBlockBag(), editSession.getLimit().INVENTORY_MODE));
        this.flushQueue();
        editSession.changes = 1;
    }
    
    public int size() {
        return this.getBlockChangeCount();
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.getWorld().getMinimumPoint();
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.getWorld().getMaximumPoint();
    }
    
    public void setSize(final int size) {
        this.changes = size;
    }
    
    @Override
    public void close() {
        this.flushQueue();
        this.dumpTracingInformation();
    }
    
    private void dumpTracingInformation() {
        if (this.tracingExtents == null) {
            return;
        }
        final List<TracingExtent> tracingExtents = this.getActiveTracingExtents();
        assert this.actor != null;
        if (tracingExtents.isEmpty()) {
            this.actor.print(TextComponent.of("worldedit.trace.no-tracing-extents"));
            return;
        }
        final Set<List<TracingExtent>> stacks = new LinkedHashSet<List<TracingExtent>>();
        final Map<List<TracingExtent>, BlockVector3> stackToPosition = new HashMap<List<TracingExtent>, BlockVector3>();
        final Set<BlockVector3> touchedLocations = Collections.newSetFromMap((Map<BlockVector3, Boolean>)BlockMap.create());
        for (final TracingExtent tracingExtent : tracingExtents) {
            touchedLocations.addAll(tracingExtent.getTouchedLocations());
        }
        List<TracingExtent> stack = null;
        for (final BlockVector3 loc : touchedLocations) {
            stack = tracingExtents.stream().filter(it -> it.getTouchedLocations().contains(loc)).collect((Collector<? super Object, ?, List<TracingExtent>>)Collectors.toList());
            final boolean anyFailed = stack.stream().anyMatch(it -> it.getFailedActions().containsKey((Object)loc));
            if (anyFailed && stacks.add(stack)) {
                stackToPosition.put(stack, loc);
            }
        }
        stackToPosition.forEach((stack, position) -> {
            final TracingExtent failure = stack.get(0);
            this.actor.printDebug(Caption.of("worldedit.trace.action-failed", failure.getFailedActions().get((Object)position).toString(), position.toString(), failure.getExtent().getClass().getName()));
        });
    }
    
    @Deprecated
    public void flushSession() {
        this.flushQueue();
    }
    
    public void flushQueue() {
        Operations.completeBlindly(this.commit());
        final FaweLimit used = this.getLimitUsed();
        if (used.MAX_FAILS > 0) {
            if (used.MAX_CHANGES > 0L || used.MAX_ENTITIES > 0) {
                this.actor.print(Caption.of("fawe.error.worldedit.some.fails", used.MAX_FAILS));
            }
            else if (new ExtentTraverser(this.getExtent()).findAndGet(FaweRegionExtent.class) != null) {
                this.actor.print(Caption.of("fawe.cancel.reason.outside.region", new Object[0]));
            }
            else {
                this.actor.print(Caption.of("fawe.cancel.reason.outside.level", new Object[0]));
            }
        }
        if (this.wnaMode) {
            this.getWorld().flush();
        }
        this.limit.set(this.originalLimit);
        try {
            if (this.relighter != null && !(this.relighter instanceof NullRelighter) && !this.relighter.isFinished() && this.relighter.getLock().tryLock()) {
                try {
                    if (Settings.settings().LIGHTING.REMOVE_FIRST) {
                        this.relighter.removeAndRelight(true);
                    }
                    else {
                        this.relighter.fixLightingSafe(true);
                    }
                }
                finally {
                    this.relighter.getLock().unlock();
                }
            }
        }
        catch (final Throwable e) {
            this.actor.print(Caption.of("fawe.error.lighting", new Object[0]));
            e.printStackTrace();
        }
        if (this.getActor() instanceof Player) {
            final Preloader preloader = Fawe.platform().getPreloader(false);
            if (preloader != null) {
                preloader.cancel(this.getActor());
            }
        }
        if (this.getChangeSet() != null) {
            if (Settings.settings().HISTORY.COMBINE_STAGES) {
                ((AbstractChangeSet)this.getChangeSet()).closeAsync();
            }
            else {
                try {
                    this.getChangeSet().close();
                }
                catch (final IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
    }
    
    public <B extends BlockStateHolder<B>> int fall(final Region region, final boolean fullHeight, final B replace) {
        final FlatRegion flat = Regions.asFlatRegion(region);
        final int startPerformY = region.getMinimumPoint().getBlockY();
        final int startCheckY = fullHeight ? this.getMinY() : startPerformY;
        final int endY = region.getMaximumPoint().getBlockY();
        final RegionVisitor visitor = new RegionVisitor(flat, pos -> {
            final int x = pos.getX();
            final int z = pos.getZ();
            int freeSpot = startCheckY;
            for (int y = startCheckY; y <= endY; ++y) {
                if (y < startPerformY) {
                    if (!this.getBlockType(x, y, z).getMaterial().isAir()) {
                        freeSpot = y + 1;
                    }
                }
                else {
                    final BlockType block = this.getBlockType(x, y, z);
                    if (!block.getMaterial().isAir()) {
                        if (freeSpot != y) {
                            this.setBlock(x, freeSpot, z, (Pattern)block);
                            this.setBlock(x, y, z, replace);
                        }
                        ++freeSpot;
                    }
                }
            }
            return true;
        }, this);
        Operations.completeBlindly(visitor);
        return this.changes;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> int replaceBlocks(final Region region, final Set<BaseBlock> filter, final B replacement) throws MaxChangedBlocksException {
        return this.changes = super.replaceBlocks(region, filter, replacement);
    }
    
    @Override
    public int replaceBlocks(final Region region, final Set<BaseBlock> filter, final Pattern pattern) throws MaxChangedBlocksException {
        return this.changes = super.replaceBlocks(region, filter, pattern);
    }
    
    @Override
    public int replaceBlocks(final Region region, final Mask mask, final Pattern pattern) throws MaxChangedBlocksException {
        return this.changes = super.replaceBlocks(region, mask, pattern);
    }
    
    public int fillDirection(final BlockVector3 origin, final Pattern pattern, final double radius, final int depth, final BlockVector3 direction) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)origin);
        Preconditions.checkNotNull((Object)pattern);
        Preconditions.checkArgument(radius >= 0.0, (Object)"radius >= 0");
        Preconditions.checkArgument(depth >= 1, (Object)"depth >= 1");
        if (direction.equals(BlockVector3.UNIT_MINUS_Y)) {
            return this.fillXZ(origin, pattern, radius, depth, false);
        }
        final Mask mask = new MaskIntersection(new Mask[] { new RegionMask(new EllipsoidRegion(null, origin, Vector3.at(radius, radius, radius))), Masks.negate(new ExistingBlockMask(this)) });
        final BlockReplace replace = new BlockReplace(this, pattern);
        final RecursiveVisitor visitor = new DirectionalVisitor(mask, replace, origin, direction, (int)(radius * 2.0 + 1.0), this.minY, this.maxY);
        visitor.visit(origin);
        Operations.completeBlindly(visitor);
        return this.changes = visitor.getAffected();
    }
    
    public <B extends BlockStateHolder<B>> int fillXZ(final BlockVector3 origin, final B block, final double radius, final int depth, final boolean recursive) throws MaxChangedBlocksException {
        return this.fillXZ(origin, (Pattern)block, radius, depth, recursive);
    }
    
    public int fillXZ(final BlockVector3 origin, final Pattern pattern, final double radius, final int depth, final boolean recursive) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)origin);
        Preconditions.checkNotNull((Object)pattern);
        Preconditions.checkArgument(radius >= 0.0, (Object)"radius >= 0");
        Preconditions.checkArgument(depth >= 1, (Object)"depth >= 1");
        int lowerBound = origin.getBlockY() - depth + 1;
        if (lowerBound > origin.getBlockY()) {
            lowerBound = Integer.MIN_VALUE;
        }
        final Mask mask = new MaskIntersection(new Mask[] { new RegionMask(new EllipsoidRegion(null, origin, Vector3.at(radius, radius, radius))), new BoundedHeightMask(Math.max(lowerBound, this.minY), Math.min(this.maxY, origin.getBlockY())), Masks.negate(new ExistingBlockMask(this)) });
        final BlockReplace replace = new BlockReplace(this, pattern);
        RecursiveVisitor visitor;
        if (recursive) {
            visitor = new RecursiveVisitor(mask, replace, (int)(radius * 2.0 + 1.0), this.minY, this.maxY, this);
        }
        else {
            visitor = new DownwardVisitor(mask, replace, origin.getBlockY(), (int)(radius * 2.0 + 1.0), this.minY, this.maxY, this);
        }
        visitor.visit(origin);
        Operations.completeLegacy(visitor);
        return this.changes = visitor.getAffected();
    }
    
    public int removeAbove(final BlockVector3 position, final int apothem, final int height) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)position);
        Preconditions.checkArgument(apothem >= 1, (Object)"apothem >= 1");
        Preconditions.checkArgument(height >= 1, (Object)"height >= 1");
        final Region region = new CuboidRegion(this.getWorld(), position.add(-apothem + 1, 0, -apothem + 1), position.add(apothem - 1, height - 1, apothem - 1));
        return this.setBlocks(region, BlockTypes.AIR.getDefaultState());
    }
    
    public int removeBelow(final BlockVector3 position, final int apothem, final int height) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)position);
        Preconditions.checkArgument(apothem >= 1, (Object)"apothem >= 1");
        Preconditions.checkArgument(height >= 1, (Object)"height >= 1");
        final Region region = new CuboidRegion(this.getWorld(), position.add(-apothem + 1, 0, -apothem + 1), position.add(apothem - 1, -height + 1, apothem - 1));
        return this.setBlocks(region, BlockTypes.AIR.getDefaultState());
    }
    
    public int removeNear(final BlockVector3 position, final Mask mask, final int apothem) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)position);
        Preconditions.checkArgument(apothem >= 1, (Object)"apothem >= 1");
        final BlockVector3 adjustment = BlockVector3.ONE.multiply(apothem - 1);
        final Region region = new CuboidRegion(this.getWorld(), position.add(adjustment.multiply(-1)), position.add(adjustment));
        return this.replaceBlocks(region, mask, BlockTypes.AIR.getDefaultState());
    }
    
    @Override
    public int center(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)pattern);
        final Vector3 center = region.getCenter();
        final Region centerRegion = new CuboidRegion(this.getWorld(), BlockVector3.at((int)center.getX(), (int)center.getY(), (int)center.getZ()), BlockVector3.at(MathUtils.roundHalfUp(center.getX()), MathUtils.roundHalfUp(center.getY()), MathUtils.roundHalfUp(center.getZ())));
        return this.setBlocks(centerRegion, pattern);
    }
    
    @Deprecated
    public <B extends BlockStateHolder<B>> int makeCuboidFaces(final Region region, final B block) throws MaxChangedBlocksException {
        return this.makeCuboidFaces(region, (Pattern)block);
    }
    
    public int makeCuboidFaces(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)pattern);
        final CuboidRegion cuboid = CuboidRegion.makeCuboid(region);
        final Region faces = cuboid.getFaces();
        return this.setBlocks(faces, pattern);
    }
    
    public int makeFaces(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)pattern);
        if (region instanceof CuboidRegion) {
            return this.makeCuboidFaces(region, pattern);
        }
        return new RegionShape(region).generate(this, pattern, true);
    }
    
    public <B extends BlockStateHolder<B>> int makeCuboidWalls(final Region region, final B block) throws MaxChangedBlocksException {
        return this.makeCuboidWalls(region, (Pattern)block);
    }
    
    public int makeCuboidWalls(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)pattern);
        final CuboidRegion cuboid = CuboidRegion.makeCuboid(region);
        final Region faces = cuboid.getWalls();
        return this.setBlocks((Set<BlockVector3>)faces, pattern);
    }
    
    public int makeWalls(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)pattern);
        if (region instanceof CuboidRegion) {
            return this.makeCuboidWalls(region, pattern);
        }
        this.replaceBlocks(region, new WallMakeMask(region), pattern);
        return this.changes;
    }
    
    @Deprecated
    public <B extends BlockStateHolder<B>> int overlayCuboidBlocks(final Region region, final B block) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)block);
        return this.overlayCuboidBlocks(region, (Pattern)block);
    }
    
    public int overlayCuboidBlocks(final Region region, final Pattern pattern) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)pattern);
        final BlockReplace replace = new BlockReplace(this, pattern);
        final RegionOffset offset = new RegionOffset(BlockVector3.UNIT_Y, replace);
        final int minY = region.getMinimumPoint().getBlockY();
        final int maxY = Math.min(this.getMaximumPoint().getBlockY(), region.getMaximumPoint().getBlockY() + 1);
        final SurfaceRegionFunction surface = new SurfaceRegionFunction(this, offset, minY, maxY);
        final FlatRegionVisitor visitor = new FlatRegionVisitor(Regions.asFlatRegion(region), surface, this);
        Operations.completeBlindly(visitor);
        return this.changes = visitor.getAffected();
    }
    
    public int naturalizeCuboidBlocks(final Region region) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        final Naturalizer naturalizer = new Naturalizer(this);
        final FlatRegion flatRegion = Regions.asFlatRegion(region);
        final LayerVisitor visitor = new LayerVisitor(flatRegion, Regions.minimumBlockY(region), Regions.maximumBlockY(region), naturalizer, this);
        Operations.completeBlindly(visitor);
        return this.changes = naturalizer.getAffected();
    }
    
    public int stackCuboidRegion(final Region region, final BlockVector3 dir, final int count, final boolean copyAir) throws MaxChangedBlocksException {
        return this.stackCuboidRegion(region, dir, count, true, false, copyAir ? null : new ExistingBlockMask(this));
    }
    
    public int stackCuboidRegion(final Region region, final BlockVector3 offset, final int count, final boolean copyEntities, final boolean copyBiomes, Mask mask) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)offset);
        Preconditions.checkArgument(count >= 1, (Object)"count >= 1 required");
        final BlockVector3 size = region.getMaximumPoint().subtract(region.getMinimumPoint()).add(1, 1, 1);
        final BlockVector3 to = region.getMinimumPoint();
        final ForwardExtentCopy copy = new ForwardExtentCopy(this, region, this, to);
        copy.setRepetitions(count);
        copy.setTransform(new AffineTransform().translate(offset.multiply(size)));
        copy.setCopyingEntities(copyEntities);
        copy.setCopyingBiomes(copyBiomes);
        Region allowedRegion;
        if (this.allowedRegions == null || this.allowedRegions.length == 0) {
            allowedRegion = new NullRegion();
        }
        else {
            allowedRegion = new RegionIntersection(this.allowedRegions);
        }
        mask = MaskIntersection.of(this.getSourceMask(), mask, new RegionMask(allowedRegion)).optimize();
        if (mask != Masks.alwaysTrue()) {
            this.setSourceMask(null);
            copy.setSourceMask(mask);
        }
        Operations.completeLegacy(copy);
        return this.changes = copy.getAffected();
    }
    
    public int moveRegion(final Region region, final BlockVector3 offset, final int multiplier, final boolean copyAir, final boolean moveEntities, final boolean copyBiomes, final Pattern replacement) throws MaxChangedBlocksException {
        Mask mask = null;
        if (!copyAir) {
            mask = new ExistingBlockMask(this);
        }
        return this.moveRegion(region, offset, multiplier, moveEntities, copyBiomes, mask, replacement);
    }
    
    public int moveRegion(final Region region, final BlockVector3 offset, final int multiplier, final boolean moveEntities, final boolean copyBiomes, Mask mask, Pattern replacement) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)offset);
        Preconditions.checkArgument(multiplier >= 1, (Object)"distance >= 1 required");
        Preconditions.checkArgument(!copyBiomes || region instanceof FlatRegion, (Object)"can't copy biomes from non-flat region");
        final BlockVector3 to = region.getMinimumPoint().add(offset.multiply(multiplier));
        final BlockVector3 displace = offset.multiply(multiplier);
        final BlockVector3 size = region.getMaximumPoint().subtract(region.getMinimumPoint()).add(1, 1, 1);
        final BlockVector3 disAbs = displace.abs();
        if (disAbs.getBlockX() < size.getBlockX() && disAbs.getBlockY() < size.getBlockY() && disAbs.getBlockZ() < size.getBlockZ()) {
            this.enableQueue();
        }
        final ForwardExtentCopy copy = new ForwardExtentCopy(this, region, this, to);
        if (replacement == null) {
            replacement = BlockTypes.AIR.getDefaultState();
        }
        final BlockReplace remove = (replacement instanceof ExistingPattern) ? null : new BlockReplace(this, replacement);
        copy.setSourceFunction(remove);
        copy.setCopyingEntities(moveEntities);
        copy.setRemovingEntities(moveEntities);
        copy.setCopyingBiomes(copyBiomes);
        copy.setRepetitions(1);
        Region allowedRegion;
        if (this.allowedRegions == null || this.allowedRegions.length == 0) {
            allowedRegion = new NullRegion();
        }
        else {
            allowedRegion = new RegionIntersection(this.allowedRegions);
        }
        final Mask sourceMask = this.getSourceMask();
        mask = MaskIntersection.of(sourceMask, mask, new RegionMask(allowedRegion)).optimize();
        if (mask != Masks.alwaysTrue()) {
            copy.setSourceMask(mask);
            if (sourceMask != null && sourceMask.equals(mask)) {
                this.setSourceMask(null);
            }
        }
        Operations.completeBlindly(copy);
        return this.changes = copy.getAffected();
    }
    
    public int moveCuboidRegion(final Region region, final BlockVector3 dir, final int distance, final boolean copyAir, final Pattern replacement) throws MaxChangedBlocksException {
        return this.moveRegion(region, dir, distance, copyAir, true, false, replacement);
    }
    
    public int drainArea(final BlockVector3 origin, final double radius) throws MaxChangedBlocksException {
        return this.drainArea(origin, radius, false);
    }
    
    public int drainArea(final BlockVector3 origin, final double radius, final boolean waterlogged) throws MaxChangedBlocksException {
        return this.drainArea(origin, radius, waterlogged, false);
    }
    
    public int drainArea(final BlockVector3 origin, final double radius, final boolean waterlogged, final boolean plants) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)origin);
        Preconditions.checkArgument(radius >= 0.0, (Object)"radius >= 0 required");
        Mask liquidMask;
        if (plants) {
            liquidMask = new BlockTypeMask(this, new BlockType[] { BlockTypes.LAVA, BlockTypes.WATER, BlockTypes.BUBBLE_COLUMN, BlockTypes.KELP_PLANT, BlockTypes.KELP, BlockTypes.SEAGRASS, BlockTypes.TALL_SEAGRASS });
        }
        else {
            liquidMask = new BlockMaskBuilder().addTypes(BlockTypes.WATER, BlockTypes.LAVA, BlockTypes.BUBBLE_COLUMN).build(this);
        }
        if (waterlogged) {
            final Map<String, String> stateMap = new HashMap<String, String>();
            stateMap.put("waterlogged", "true");
            liquidMask = new MaskUnion(new Mask[] { liquidMask, new BlockStateMask(this, stateMap, true) });
        }
        final Mask mask = new MaskIntersection(new Mask[] { new BoundedHeightMask(this.minY, this.maxY), new RegionMask(new EllipsoidRegion(null, origin, Vector3.at(radius, radius, radius))), liquidMask });
        BlockReplace replace;
        if (waterlogged) {
            replace = new BlockReplace(this, new WaterloggedRemover(this));
        }
        else {
            replace = new BlockReplace(this, BlockTypes.AIR.getDefaultState());
        }
        final RecursiveVisitor visitor = new RecursiveVisitor(mask, replace, (int)(radius * 2.0 + 1.0), this.minY, this.maxY, this);
        for (final BlockVector3 position : CuboidRegion.fromCenter(origin, 1)) {
            if (mask.test(position)) {
                visitor.visit(position);
            }
        }
        Operations.completeLegacy(visitor);
        return this.changes = visitor.getAffected();
    }
    
    public int fixLiquid(final BlockVector3 origin, final double radius, final BlockType fluid) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)origin);
        Preconditions.checkArgument(radius >= 0.0, (Object)"radius >= 0 required");
        final Mask liquidMask = new SingleBlockTypeMask(this, fluid);
        final MaskIntersection blockMask = new MaskUnion(new Mask[] { liquidMask, Masks.negate(new ExistingBlockMask(this)) });
        final Mask mask = new MaskIntersection(new Mask[] { new BoundedHeightMask(this.minY, Math.min(origin.getBlockY(), this.maxY)), new RegionMask(new EllipsoidRegion(null, origin, Vector3.at(radius, radius, radius))), blockMask });
        final BlockReplace replace = new BlockReplace(this, fluid.getDefaultState());
        final NonRisingVisitor visitor = new NonRisingVisitor(mask, replace, Integer.MAX_VALUE, this.minY, this.maxY, this);
        for (final BlockVector3 position : CuboidRegion.fromCenter(origin, 1)) {
            if (liquidMask.test(position)) {
                visitor.visit(position);
            }
        }
        Operations.completeLegacy(visitor);
        return visitor.getAffected();
    }
    
    public int makeCylinder(final BlockVector3 pos, final Pattern block, final double radius, final int height, final boolean filled) throws MaxChangedBlocksException {
        return this.makeCylinder(pos, block, radius, radius, height, filled);
    }
    
    public int makeCylinder(final BlockVector3 pos, final Pattern block, final double radiusX, final double radiusZ, final int height, final boolean filled) throws MaxChangedBlocksException {
        return this.makeCylinder(pos, block, radiusX, radiusZ, height, 0.0, filled);
    }
    
    public int makeHollowCylinder(final BlockVector3 pos, final Pattern block, final double radiusX, final double radiusZ, final int height, final double thickness) throws MaxChangedBlocksException {
        return this.makeCylinder(pos, block, radiusX, radiusZ, height, thickness, false);
    }
    
    public int makeCylinder(final BlockVector3 pos, final Pattern block, double radiusX, double radiusZ, int height, final double thickness, final boolean filled) throws MaxChangedBlocksException {
        radiusX += 0.5;
        radiusZ += 0.5;
        final MutableBlockVector3 mutableBlockVector3 = new MutableBlockVector3(pos);
        if (height == 0) {
            return 0;
        }
        if (height < 0) {
            height = -height;
            mutableBlockVector3.mutY(mutableBlockVector3.getY() - height);
        }
        if (mutableBlockVector3.getBlockY() < this.getWorld().getMinY()) {
            mutableBlockVector3.mutY(this.world.getMinY());
        }
        else if (mutableBlockVector3.getBlockY() + height - 1 > this.maxY) {
            height = this.maxY - mutableBlockVector3.getBlockY() + 1;
        }
        final double invRadiusX = 1.0 / radiusX;
        final double invRadiusZ = 1.0 / radiusZ;
        final int px = mutableBlockVector3.getBlockX();
        final int py = mutableBlockVector3.getBlockY();
        final int pz = mutableBlockVector3.getBlockZ();
        final int ceilRadiusX = (int)Math.ceil(radiusX);
        final int ceilRadiusZ = (int)Math.ceil(radiusZ);
        double nextXn = 0.0;
        Label_0739: {
            if (thickness != 0.0) {
                double nextMinXn = 0.0;
                final double minInvRadiusX = 1.0 / (radiusX - thickness);
                final double minInvRadiusZ = 1.0 / (radiusZ - thickness);
            Label_0483:
                for (int x = 0; x <= ceilRadiusX; ++x) {
                    final double xn = nextXn;
                    final double dx2 = nextMinXn * nextMinXn;
                    nextXn = (x + 1) * invRadiusX;
                    nextMinXn = (x + 1) * minInvRadiusX;
                    double nextZn = 0.0;
                    double nextMinZn = 0.0;
                    final double xSqr = xn * xn;
                    int z = 0;
                    while (z <= ceilRadiusZ) {
                        final double zn = nextZn;
                        final double dz2 = nextMinZn * nextMinZn;
                        nextZn = (z + 1) * invRadiusZ;
                        nextMinZn = (z + 1) * minInvRadiusZ;
                        final double zSqr = zn * zn;
                        final double distanceSq = xSqr + zSqr;
                        if (distanceSq > 1.0) {
                            if (z == 0) {
                                break Label_0483;
                            }
                            break;
                        }
                        else {
                            if (dz2 + nextMinXn * nextMinXn > 1.0 || nextMinZn * nextMinZn + dx2 > 1.0) {
                                for (int y = 0; y < height; ++y) {
                                    this.setBlock((BlockVector3)mutableBlockVector3.setComponents(px + x, py + y, pz + z), block);
                                    this.setBlock((BlockVector3)mutableBlockVector3.setComponents(px - x, py + y, pz + z), block);
                                    this.setBlock((BlockVector3)mutableBlockVector3.setComponents(px + x, py + y, pz - z), block);
                                    this.setBlock((BlockVector3)mutableBlockVector3.setComponents(px - x, py + y, pz - z), block);
                                }
                            }
                            ++z;
                        }
                    }
                }
            }
            else {
                for (int x2 = 0; x2 <= ceilRadiusX; ++x2) {
                    final double xn2 = nextXn;
                    nextXn = (x2 + 1) * invRadiusX;
                    double nextZn2 = 0.0;
                    final double xSqr = xn2 * xn2;
                    int z2 = 0;
                    while (z2 <= ceilRadiusZ) {
                        final double zn2 = nextZn2;
                        nextZn2 = (z2 + 1) * invRadiusZ;
                        final double zSqr = zn2 * zn2;
                        final double distanceSq = xSqr + zSqr;
                        if (distanceSq > 1.0) {
                            if (z2 == 0) {
                                break Label_0739;
                            }
                            break;
                        }
                        else {
                            if (filled || zSqr + nextXn * nextXn > 1.0 || nextZn2 * nextZn2 + xSqr > 1.0) {
                                for (int y2 = 0; y2 < height; ++y2) {
                                    this.setBlock((BlockVector3)mutableBlockVector3.setComponents(px + x2, py + y2, pz + z2), block);
                                    this.setBlock((BlockVector3)mutableBlockVector3.setComponents(px - x2, py + y2, pz + z2), block);
                                    this.setBlock((BlockVector3)mutableBlockVector3.setComponents(px + x2, py + y2, pz - z2), block);
                                    this.setBlock((BlockVector3)mutableBlockVector3.setComponents(px - x2, py + y2, pz - z2), block);
                                }
                            }
                            ++z2;
                        }
                    }
                }
            }
        }
        return this.changes;
    }
    
    public int moveRegion(final Region region, final BlockVector3 dir, final int distance, final boolean copyAir, final Pattern replacement) throws MaxChangedBlocksException {
        return this.moveRegion(region, dir, distance, true, false, copyAir ? new ExistingBlockMask(this) : null, replacement);
    }
    
    public int makeCircle(final BlockVector3 pos, final Pattern block, double radiusX, double radiusY, double radiusZ, final boolean filled, Vector3 normal) throws MaxChangedBlocksException {
        radiusX += 0.5;
        radiusY += 0.5;
        radiusZ += 0.5;
        normal = normal.normalize();
        final double nx = normal.getX();
        final double ny = normal.getY();
        final double nz = normal.getZ();
        final double invRadiusX = 1.0 / radiusX;
        final double invRadiusY = 1.0 / radiusY;
        final double invRadiusZ = 1.0 / radiusZ;
        final int px = pos.getBlockX();
        final int py = pos.getBlockY();
        final int pz = pos.getBlockZ();
        final MutableBlockVector3 mutable = new MutableBlockVector3();
        final int ceilRadiusX = (int)Math.ceil(radiusX);
        final int ceilRadiusY = (int)Math.ceil(radiusY);
        final int ceilRadiusZ = (int)Math.ceil(radiusZ);
        final double threshold = 0.5;
        double nextXn = 0.0;
        double xn;
        double dx;
        double nextYn;
        double yn;
        double dy;
        double dxy;
        double nextZn;
        int z;
        double zn;
        double dz;
        double dxyz;
        Label_0784:Label_0778:
        for (int x = 0; x <= ceilRadiusX; ++x) {
            xn = nextXn;
            dx = xn * xn;
            nextXn = (x + 1) * invRadiusX;
            nextYn = 0.0;
            for (int y = 0; y <= ceilRadiusY; ++y) {
                yn = nextYn;
                dy = yn * yn;
                dxy = dx + dy;
                nextYn = (y + 1) * invRadiusY;
                nextZn = 0.0;
                z = 0;
                while (z <= ceilRadiusZ) {
                    zn = nextZn;
                    dz = zn * zn;
                    dxyz = dxy + dz;
                    nextZn = (z + 1) * invRadiusZ;
                    if (dxyz > 1.0) {
                        if (z != 0) {
                            break;
                        }
                        if (y == 0) {
                            break Label_0784;
                        }
                        continue Label_0778;
                    }
                    else {
                        if (filled || nextXn * nextXn + dy + dz > 1.0 || nextYn * nextYn + dx + dz > 1.0 || nextZn * nextZn + dx + dy > 1.0) {
                            if (Math.abs(x * nx + y * ny + z * nz) < threshold) {
                                this.setBlock((BlockVector3)mutable.setComponents(px + x, py + y, pz + z), block);
                            }
                            if (Math.abs(-x * nx + y * ny + z * nz) < threshold) {
                                this.setBlock((BlockVector3)mutable.setComponents(px - x, py + y, pz + z), block);
                            }
                            if (Math.abs(x * nx + -y * ny + z * nz) < threshold) {
                                this.setBlock((BlockVector3)mutable.setComponents(px + x, py - y, pz + z), block);
                            }
                            if (Math.abs(x * nx + y * ny + -z * nz) < threshold) {
                                this.setBlock((BlockVector3)mutable.setComponents(px + x, py + y, pz - z), block);
                            }
                            if (Math.abs(-x * nx + -y * ny + z * nz) < threshold) {
                                this.setBlock((BlockVector3)mutable.setComponents(px - x, py - y, pz + z), block);
                            }
                            if (Math.abs(x * nx + -y * ny + -z * nz) < threshold) {
                                this.setBlock((BlockVector3)mutable.setComponents(px + x, py - y, pz - z), block);
                            }
                            if (Math.abs(-x * nx + y * ny + -z * nz) < threshold) {
                                this.setBlock((BlockVector3)mutable.setComponents(px - x, py + y, pz - z), block);
                            }
                            if (Math.abs(-x * nx + -y * ny + -z * nz) < threshold) {
                                this.setBlock((BlockVector3)mutable.setComponents(px - x, py - y, pz - z), block);
                            }
                        }
                        ++z;
                    }
                }
            }
        }
        return this.changes;
    }
    
    public int makeSphere(final BlockVector3 pos, final Pattern block, final double radius, final boolean filled) throws MaxChangedBlocksException {
        return this.makeSphere(pos, block, radius, radius, radius, filled);
    }
    
    public int makeSphere(final BlockVector3 pos, final Pattern block, double radiusX, double radiusY, double radiusZ, final boolean filled) throws MaxChangedBlocksException {
        radiusX += 0.5;
        radiusY += 0.5;
        radiusZ += 0.5;
        final double invRadiusX = 1.0 / radiusX;
        final double invRadiusY = 1.0 / radiusY;
        final double invRadiusZ = 1.0 / radiusZ;
        final int px = pos.getBlockX();
        final int py = pos.getBlockY();
        final int pz = pos.getBlockZ();
        final int ceilRadiusX = (int)Math.ceil(radiusX);
        final int ceilRadiusY = (int)Math.ceil(radiusY);
        final int ceilRadiusZ = (int)Math.ceil(radiusZ);
        double nextXn = 0.0;
        double xn;
        double dx;
        double nextZn;
        double zn;
        double dz;
        double dxz;
        double nextYn;
        int y;
        double yn;
        double dy;
        double dxyz;
        int yy;
        Label_0512:Label_0506:
        for (int x = 0; x <= ceilRadiusX; ++x) {
            xn = nextXn;
            dx = xn * xn;
            nextXn = (x + 1) * invRadiusX;
            nextZn = 0.0;
            for (int z = 0; z <= ceilRadiusZ; ++z) {
                zn = nextZn;
                dz = zn * zn;
                dxz = dx + dz;
                nextZn = (z + 1) * invRadiusZ;
                nextYn = 0.0;
                y = 0;
                while (y <= ceilRadiusY) {
                    yn = nextYn;
                    dy = yn * yn;
                    dxyz = dxz + dy;
                    nextYn = (y + 1) * invRadiusY;
                    if (dxyz > 1.0) {
                        if (y != 0) {
                            break;
                        }
                        if (z == 0) {
                            break Label_0512;
                        }
                        continue Label_0506;
                    }
                    else {
                        if (filled || nextXn * nextXn + dy + dz > 1.0 || nextYn * nextYn + dx + dz > 1.0 || nextZn * nextZn + dx + dy > 1.0) {
                            yy = py + y;
                            if (yy <= this.maxY) {
                                this.setBlock(px + x, py + y, pz + z, block);
                                if (x != 0) {
                                    this.setBlock(px - x, py + y, pz + z, block);
                                }
                                if (z != 0) {
                                    this.setBlock(px + x, py + y, pz - z, block);
                                    if (x != 0) {
                                        this.setBlock(px - x, py + y, pz - z, block);
                                    }
                                }
                            }
                            if (y != 0 && (yy = py - y) >= this.minY) {
                                this.setBlock(px + x, yy, pz + z, block);
                                if (x != 0) {
                                    this.setBlock(px - x, yy, pz + z, block);
                                }
                                if (z != 0) {
                                    this.setBlock(px + x, yy, pz - z, block);
                                    if (x != 0) {
                                        this.setBlock(px - x, yy, pz - z, block);
                                    }
                                }
                            }
                        }
                        ++y;
                    }
                }
            }
        }
        return this.changes;
    }
    
    public int makePyramid(final BlockVector3 position, final Pattern block, int size, final boolean filled) throws MaxChangedBlocksException {
        final int bx = position.getX();
        final int by = position.getY();
        final int bz = position.getZ();
        for (int height = size, y = 0; y <= height; ++y) {
            --size;
            for (int x = 0; x <= size; ++x) {
                for (int z = 0; z <= size; ++z) {
                    if ((filled && z <= size && x <= size) || z == size || x == size) {
                        this.setBlock(x + bx, y + by, z + bz, block);
                        this.setBlock(-x + bx, y + by, z + bz, block);
                        this.setBlock(x + bx, y + by, -z + bz, block);
                        this.setBlock(-x + bx, y + by, -z + bz, block);
                    }
                }
            }
        }
        return this.changes;
    }
    
    @Deprecated
    public int thaw(final BlockVector3 position, final double radius) throws MaxChangedBlocksException {
        return this.thaw(position, radius, WorldEdit.getInstance().getConfiguration().defaultVerticalHeight);
    }
    
    public int thaw(final BlockVector3 position, final double radius, final int height) throws MaxChangedBlocksException {
        int affected = 0;
        final double radiusSq = radius * radius;
        final int ox = position.getBlockX();
        final int oy = position.getBlockY();
        final int oz = position.getBlockZ();
        final BlockState air = BlockTypes.AIR.getDefaultState();
        final BlockState water = BlockTypes.WATER.getDefaultState();
        final int centerY = Math.max(this.minY, Math.min(this.maxY, oy));
        final int minY = Math.max(this.minY, centerY - height);
        final int maxY = Math.min(this.maxY, centerY + height);
        final MutableBlockVector3 mutable = new MutableBlockVector3();
        final MutableBlockVector3 mutable2 = new MutableBlockVector3();
        for (int ceilRadius = (int)Math.ceil(radius), x = ox - ceilRadius; x <= ox + ceilRadius; ++x) {
            for (int z = oz - ceilRadius; z <= oz + ceilRadius; ++z) {
                if (mutable.setComponents(x, oy, z).distanceSq(position) <= radiusSq) {
                    int y = maxY;
                    while (y > minY) {
                        mutable.setComponents(x, y, z);
                        mutable2.setComponents(x, y - 1, z);
                        final BlockType id = this.getBlock(mutable).getBlockType();
                        if (id == BlockTypes.ICE) {
                            if (this.setBlock(mutable, water)) {
                                ++affected;
                                break;
                            }
                            break;
                        }
                        else if (id == BlockTypes.SNOW) {
                            if (this.setBlock(mutable, air)) {
                                if (y > this.getMinY()) {
                                    final BlockState block = this.getBlock(mutable2);
                                    if (block.getStates().containsKey(SnowSimulator.snowy) && this.setBlock(mutable2, block.with((Property<Boolean>)SnowSimulator.snowy, Boolean.valueOf(false)))) {
                                        ++affected;
                                    }
                                }
                                ++affected;
                                break;
                            }
                            break;
                        }
                        else {
                            if (!id.getMaterial().isAir()) {
                                break;
                            }
                            --y;
                        }
                    }
                }
            }
        }
        return affected;
    }
    
    @Deprecated
    public int simulateSnow(final BlockVector3 position, final double radius) throws MaxChangedBlocksException {
        return this.simulateSnow(position, radius, WorldEdit.getInstance().getConfiguration().defaultVerticalHeight);
    }
    
    public int simulateSnow(final BlockVector3 position, final double radius, final int height) throws MaxChangedBlocksException {
        return this.simulateSnow(new CylinderRegion(position, Vector2.at(radius, radius), position.getBlockY(), height), false);
    }
    
    public int simulateSnow(final FlatRegion region, final boolean stack) throws MaxChangedBlocksException {
        Preconditions.checkNotNull((Object)region);
        final SnowSimulator snowSimulator = new SnowSimulator(this, stack);
        final LayerVisitor layerVisitor = new LayerVisitor(region, region.getMinimumY(), region.getMaximumY(), snowSimulator, this);
        Operations.completeLegacy(layerVisitor);
        return snowSimulator.getAffected();
    }
    
    @Deprecated
    public int green(final BlockVector3 position, final double radius, final boolean onlyNormalDirt) throws MaxChangedBlocksException {
        return this.green(position, radius, WorldEdit.getInstance().getConfiguration().defaultVerticalHeight, onlyNormalDirt);
    }
    
    public int green(final BlockVector3 position, final double radius, final int height, final boolean onlyNormalDirt) throws MaxChangedBlocksException {
        int affected = 0;
        final double radiusSq = radius * radius;
        final int ox = position.getBlockX();
        final int oy = position.getBlockY();
        final int oz = position.getBlockZ();
        final BlockState grass = BlockTypes.GRASS_BLOCK.getDefaultState();
        final int centerY = Math.max(this.minY, Math.min(this.maxY, oy));
        final int minY = Math.max(this.minY, centerY - height);
        final int maxY = Math.min(this.maxY, centerY + height);
        final MutableBlockVector3 mutable = new MutableBlockVector3();
        for (int ceilRadius = (int)Math.ceil(radius), x = ox - ceilRadius; x <= ox + ceilRadius; ++x) {
            for (int z = oz - ceilRadius; z <= oz + ceilRadius; ++z) {
                if (mutable.setComponents(x, oy, z).distanceSq(position) <= radiusSq) {
                    int y = maxY;
                    while (y > minY) {
                        final BlockState block = this.getBlock(mutable.mutY(y));
                        if (block.getBlockType() == BlockTypes.DIRT || (!onlyNormalDirt && block.getBlockType() == BlockTypes.COARSE_DIRT)) {
                            if (this.setBlock(mutable.mutY(y), grass)) {
                                ++affected;
                                break;
                            }
                            break;
                        }
                        else {
                            if (block.getBlockType() == BlockTypes.WATER) {
                                break;
                            }
                            if (block.getBlockType() == BlockTypes.LAVA) {
                                break;
                            }
                            if (block.getBlockType().getMaterial().isMovementBlocker()) {
                                break;
                            }
                            --y;
                        }
                    }
                }
            }
        }
        return affected;
    }
    
    public int makePumpkinPatches(final BlockVector3 position, final int apothem) throws MaxChangedBlocksException {
        return this.makePumpkinPatches(position, apothem, 0.02);
    }
    
    public int makePumpkinPatches(final BlockVector3 position, final int apothem, final double density) throws MaxChangedBlocksException {
        final GardenPatchGenerator generator = new GardenPatchGenerator(this);
        generator.setPlant(GardenPatchGenerator.getPumpkinPattern());
        final FlatRegion region = new CuboidRegion(this.getWorld(), position.add(-apothem, -5, -apothem), position.add(apothem, 10, apothem));
        final GroundFunction ground = new GroundFunction(new ExistingBlockMask(this), generator);
        final LayerVisitor visitor = new LayerVisitor(region, Regions.minimumBlockY(region), Regions.maximumBlockY(region), ground, this);
        visitor.setMask(new NoiseFilter2D(new RandomNoise(), density));
        Operations.completeLegacy(visitor);
        return this.changes = ground.getAffected();
    }
    
    public int makeForest(final BlockVector3 basePosition, final int size, final double density, final TreeGenerator.TreeType treeType) throws MaxChangedBlocksException {
        return this.makeForest(CuboidRegion.fromCenter(basePosition, size), density, treeType);
    }
    
    public int makeForest(final Region region, final double density, final TreeGenerator.TreeType treeType) throws MaxChangedBlocksException {
        final ForestGenerator generator = new ForestGenerator(this, treeType);
        final GroundFunction ground = new GroundFunction(new ExistingBlockMask(this), generator);
        final LayerVisitor visitor = new LayerVisitor(Regions.asFlatRegion(region), Regions.minimumBlockY(region), Regions.maximumBlockY(region), ground, this);
        visitor.setMask(new NoiseFilter2D(new RandomNoise(), density));
        Operations.completeLegacy(visitor);
        return ground.getAffected();
    }
    
    public List<Countable<BlockState>> getBlockDistribution(final Region region, final boolean separateStates) {
        if (separateStates) {
            final List<Countable<BlockState>> distr = this.getBlockDistributionWithData(region);
            Collections.reverse(distr);
            return distr;
        }
        final List<Countable<BlockType>> normalDistr = this.getBlockDistribution(region);
        final List<Countable<BlockState>> distribution = new ArrayList<Countable<BlockState>>();
        for (final Countable<BlockType> count : normalDistr) {
            distribution.add(new Countable<BlockState>(count.getID().getDefaultState(), count.getAmount()));
        }
        Collections.reverse(distribution);
        return distribution;
    }
    
    public int makeShape(final Region region, final Vector3 zero, final Vector3 unit, final Pattern pattern, final String expressionString, final boolean hollow) throws ExpressionException, MaxChangedBlocksException {
        return this.makeShape(region, zero, unit, pattern, expressionString, hollow, WorldEdit.getInstance().getConfiguration().calculationTimeout);
    }
    
    public int makeShape(final Region region, final Vector3 zero, final Vector3 unit, final Pattern pattern, final String expressionString, final boolean hollow, final int timeout) throws ExpressionException, MaxChangedBlocksException {
        final Expression expression = Expression.compile(expressionString, "x", "y", "z", "type", "data");
        expression.optimize();
        final LocalSlot.Variable typeVariable = expression.getSlots().getVariable("type").orElseThrow((Supplier<? extends Throwable>)IllegalStateException::new);
        final LocalSlot.Variable dataVariable = expression.getSlots().getVariable("data").orElseThrow((Supplier<? extends Throwable>)IllegalStateException::new);
        final WorldEditExpressionEnvironment environment = new WorldEditExpressionEnvironment(this, unit, zero);
        expression.setEnvironment(environment);
        final int[] timedOut = { 0 };
        final ArbitraryShape shape = new ArbitraryShape(region) {
            @Override
            protected BaseBlock getMaterial(final int x, final int y, final int z, final BaseBlock defaultMaterial) {
                final Vector3 current = Vector3.at(x, y, z);
                environment.setCurrentBlock(current);
                final Vector3 scaled = current.subtract(zero).divide(unit);
                try {
                    final int[] legacy = LegacyMapper.getInstance().getLegacyFromBlock(defaultMaterial.toImmutableState());
                    int typeVar = 0;
                    int dataVar = 0;
                    if (legacy != null) {
                        typeVar = legacy[0];
                        if (legacy.length > 1) {
                            dataVar = legacy[1];
                        }
                    }
                    if (expression.evaluate(new double[] { scaled.getX(), scaled.getY(), scaled.getZ(), typeVar, dataVar }, timeout) <= 0.0) {
                        return null;
                    }
                    final int newType = (int)typeVariable.getValue();
                    final int newData = (int)dataVariable.getValue();
                    if (newType != typeVar || newData != dataVar) {
                        final BlockState state = LegacyMapper.getInstance().getBlockFromLegacy(newType, newData);
                        return (state == null) ? defaultMaterial : state.toBaseBlock();
                    }
                    return defaultMaterial;
                }
                catch (final ExpressionTimeoutException e) {
                    ++timedOut[0];
                    return null;
                }
                catch (final Exception e2) {
                    EditSession.LOGGER.warn("Failed to create shape", (Throwable)e2);
                    return null;
                }
            }
        };
        final int changed = shape.generate(this, pattern, hollow);
        if (timedOut[0] > 0) {
            throw new ExpressionTimeoutException(String.format("%d blocks changed. %d blocks took too long to evaluate (increase with //timeout).", changed, timedOut[0]));
        }
        return changed;
    }
    
    public int deformRegion(final Region region, final Vector3 zero, final Vector3 unit, final String expressionString) throws ExpressionException, MaxChangedBlocksException {
        return this.deformRegion(region, zero, unit, expressionString, WorldEdit.getInstance().getConfiguration().calculationTimeout);
    }
    
    public int deformRegion(final Region region, final Vector3 zero, final Vector3 unit, final String expressionString, final int timeout) throws ExpressionException, MaxChangedBlocksException {
        final Expression expression = Expression.compile(expressionString, "x", "y", "z");
        expression.optimize();
        return this.deformRegion(region, zero, unit, expression, timeout);
    }
    
    public int deformRegion(final Region region, final Vector3 zero, final Vector3 unit, final Expression expression, final int timeout) throws ExpressionException, MaxChangedBlocksException {
        final LocalSlot.Variable x = expression.getSlots().getVariable("x").orElseThrow((Supplier<? extends Throwable>)IllegalStateException::new);
        final LocalSlot.Variable y = expression.getSlots().getVariable("y").orElseThrow((Supplier<? extends Throwable>)IllegalStateException::new);
        final LocalSlot.Variable z = expression.getSlots().getVariable("z").orElseThrow((Supplier<? extends Throwable>)IllegalStateException::new);
        final WorldEditExpressionEnvironment environment = new WorldEditExpressionEnvironment(this, unit, zero);
        expression.setEnvironment(environment);
        final Vector3 zero2 = zero.add(0.5, 0.5, 0.5);
        final RegionVisitor visitor = new RegionVisitor(region, position -> {
            try {
                final Vector3 scaled = position.toVector3().subtract(zero).divide(unit);
                expression.evaluate(new double[] { scaled.getX(), scaled.getY(), scaled.getZ() }, timeout);
                final int xv = (int)(x.getValue() * unit.getX() + zero2.getX());
                final int yv = (int)(y.getValue() * unit.getY() + zero2.getY());
                final int zv = (int)(z.getValue() * unit.getZ() + zero2.getZ());
                BlockState get;
                if (yv >= this.minY && yv <= this.maxY) {
                    get = this.getBlock(xv, yv, zv);
                }
                else {
                    get = BlockTypes.AIR.getDefaultState();
                }
                return this.setBlock(position, get);
            }
            catch (final EvaluationException e) {
                throw new RuntimeException(e);
            }
        }, this);
        Operations.completeBlindly(visitor);
        return this.changes += visitor.getAffected();
    }
    
    public int hollowOutRegion(final Region region, final int thickness, final Pattern pattern, final Mask mask) {
        try {
            final Set<BlockVector3> outside = BlockVector3Set.getAppropriateVectorSet(region);
            final BlockVector3 min = region.getMinimumPoint();
            final BlockVector3 max = region.getMaximumPoint();
            final int minX = min.getBlockX();
            final int minY = min.getBlockY();
            final int minZ = min.getBlockZ();
            final int maxX = max.getBlockX();
            final int maxY = max.getBlockY();
            final int maxZ = max.getBlockZ();
            final MutableBlockVector3 mutable = new MutableBlockVector3();
            for (int x = minX; x <= maxX; ++x) {
                for (int y = minY; y <= maxY; ++y) {
                    this.recurseHollow(region, mutable.setComponents(x, y, minZ), outside, mask);
                    this.recurseHollow(region, mutable.setComponents(x, y, maxZ), outside, mask);
                }
            }
            for (int y2 = minY; y2 <= maxY; ++y2) {
                for (int z = minZ; z <= maxZ; ++z) {
                    this.recurseHollow(region, mutable.setComponents(minX, y2, z), outside, mask);
                    this.recurseHollow(region, mutable.setComponents(maxX, y2, z), outside, mask);
                }
            }
            for (int z2 = minZ; z2 <= maxZ; ++z2) {
                for (int x2 = minX; x2 <= maxX; ++x2) {
                    this.recurseHollow(region, mutable.setComponents(x2, minY, z2), outside, mask);
                    this.recurseHollow(region, mutable.setComponents(x2, maxY, z2), outside, mask);
                }
            }
            for (int i = 1; i < thickness; ++i) {
                final Set<BlockVector3> newOutside = BlockVector3Set.getAppropriateVectorSet(region);
                for (final BlockVector3 position : region) {
                    for (final BlockVector3 recurseDirection : EditSession.recurseDirections) {
                        final BlockVector3 neighbor = position.add(recurseDirection);
                        if (outside.contains(neighbor)) {
                            newOutside.add(position);
                            break;
                        }
                    }
                }
                outside.addAll(newOutside);
            }
        Label_0434:
            for (final BlockVector3 position2 : region) {
                for (final BlockVector3 recurseDirection2 : EditSession.recurseDirections) {
                    final BlockVector3 neighbor2 = position2.add(recurseDirection2);
                    if (outside.contains(neighbor2)) {
                        continue Label_0434;
                    }
                }
                ++this.changes;
                pattern.apply(this.getExtent(), position2, position2);
            }
        }
        catch (final WorldEditException e) {
            throw new RuntimeException(e);
        }
        return this.changes;
    }
    
    public int drawLine(final Pattern pattern, final BlockVector3 pos1, final BlockVector3 pos2, final double radius, final boolean filled) throws MaxChangedBlocksException {
        return this.drawLine(pattern, pos1, pos2, radius, filled, false);
    }
    
    public int drawLine(final Pattern pattern, final BlockVector3 pos1, final BlockVector3 pos2, final double radius, final boolean filled, final boolean flat) throws MaxChangedBlocksException {
        final int x1 = pos1.getBlockX();
        final int y1 = pos1.getBlockY();
        final int z1 = pos1.getBlockZ();
        final int x2 = pos2.getBlockX();
        final int y2 = pos2.getBlockY();
        final int z2 = pos2.getBlockZ();
        int tipx = x1;
        int tipy = y1;
        int tipz = z1;
        final int dx = Math.abs(x2 - x1);
        final int dy = Math.abs(y2 - y1);
        final int dz = Math.abs(z2 - z1);
        final BlockVector3Set vset = BlockVector3Set.getAppropriateVectorSet(new CuboidRegion(pos1, pos2));
        boolean notdrawn = true;
        if (dx + dy + dz == 0) {
            vset.add(tipx, tipy, tipz);
            notdrawn = false;
        }
        final int dMax = Math.max(Math.max(dx, dy), dz);
        if (dMax == dx && notdrawn) {
            for (int domstep = 0; domstep <= dx; ++domstep) {
                tipx = x1 + domstep * ((x2 - x1 > 0) ? 1 : -1);
                tipy = (int)Math.round(y1 + domstep * (double)dy / dx * ((y2 - y1 > 0) ? 1 : -1));
                tipz = (int)Math.round(z1 + domstep * (double)dz / dx * ((z2 - z1 > 0) ? 1 : -1));
                vset.add(tipx, tipy, tipz);
            }
        }
        else if (dMax == dy && notdrawn) {
            for (int domstep = 0; domstep <= dy; ++domstep) {
                tipy = y1 + domstep * ((y2 - y1 > 0) ? 1 : -1);
                tipx = (int)Math.round(x1 + domstep * (double)dx / dy * ((x2 - x1 > 0) ? 1 : -1));
                tipz = (int)Math.round(z1 + domstep * (double)dz / dy * ((z2 - z1 > 0) ? 1 : -1));
                vset.add(tipx, tipy, tipz);
            }
        }
        else if (dMax == dz && notdrawn) {
            for (int domstep = 0; domstep <= dz; ++domstep) {
                tipz = z1 + domstep * ((z2 - z1 > 0) ? 1 : -1);
                tipy = (int)Math.round(y1 + domstep * (double)dy / dz * ((y2 - y1 > 0) ? 1 : -1));
                tipx = (int)Math.round(x1 + domstep * (double)dx / dz * ((x2 - x1 > 0) ? 1 : -1));
                vset.add(tipx, tipy, tipz);
            }
        }
        Set<BlockVector3> newVset;
        if (flat) {
            newVset = getStretched(vset, radius);
            if (!filled) {
                newVset = this.getOutline(newVset);
            }
        }
        else {
            newVset = getBallooned(vset, radius);
            if (!filled) {
                newVset = this.getHollowed(newVset);
            }
        }
        return this.changes += this.setBlocks(newVset, pattern);
    }
    
    public int drawLine(final Pattern pattern, final List<BlockVector3> vectors, final double radius, final boolean filled) throws MaxChangedBlocksException {
        Set<BlockVector3> vset = new HashSet<BlockVector3>();
        for (int i = 0; vectors.size() != 0 && i < vectors.size() - 1; ++i) {
            final BlockVector3 pos1 = vectors.get(i);
            final BlockVector3 pos2 = vectors.get(i + 1);
            final int x1 = pos1.getBlockX();
            final int y1 = pos1.getBlockY();
            final int z1 = pos1.getBlockZ();
            final int x2 = pos2.getBlockX();
            final int y2 = pos2.getBlockY();
            final int z2 = pos2.getBlockZ();
            int tipx = x1;
            int tipy = y1;
            int tipz = z1;
            final int dx = Math.abs(x2 - x1);
            final int dy = Math.abs(y2 - y1);
            final int dz = Math.abs(z2 - z1);
            if (dx + dy + dz == 0) {
                vset.add(BlockVector3.at(tipx, tipy, tipz));
            }
            else {
                final int dMax = Math.max(Math.max(dx, dy), dz);
                if (dMax == dx) {
                    for (int domstep = 0; domstep <= dx; ++domstep) {
                        tipx = x1 + domstep * ((x2 - x1 > 0) ? 1 : -1);
                        tipy = (int)Math.round(y1 + domstep * (double)dy / dx * ((y2 - y1 > 0) ? 1 : -1));
                        tipz = (int)Math.round(z1 + domstep * (double)dz / dx * ((z2 - z1 > 0) ? 1 : -1));
                        vset.add(BlockVector3.at(tipx, tipy, tipz));
                    }
                }
                else if (dMax == dy) {
                    for (int domstep = 0; domstep <= dy; ++domstep) {
                        tipy = y1 + domstep * ((y2 - y1 > 0) ? 1 : -1);
                        tipx = (int)Math.round(x1 + domstep * (double)dx / dy * ((x2 - x1 > 0) ? 1 : -1));
                        tipz = (int)Math.round(z1 + domstep * (double)dz / dy * ((z2 - z1 > 0) ? 1 : -1));
                        vset.add(BlockVector3.at(tipx, tipy, tipz));
                    }
                }
                else {
                    for (int domstep = 0; domstep <= dz; ++domstep) {
                        tipz = z1 + domstep * ((z2 - z1 > 0) ? 1 : -1);
                        tipy = (int)Math.round(y1 + domstep * (double)dy / dz * ((y2 - y1 > 0) ? 1 : -1));
                        tipx = (int)Math.round(x1 + domstep * (double)dx / dz * ((x2 - x1 > 0) ? 1 : -1));
                        vset.add(BlockVector3.at(tipx, tipy, tipz));
                    }
                }
            }
        }
        vset = getBallooned(vset, radius);
        if (!filled) {
            vset = this.getHollowed(vset);
        }
        return this.changes += this.setBlocks(vset, pattern);
    }
    
    public int drawSpline(final Pattern pattern, final List<BlockVector3> nodevectors, final double tension, final double bias, final double continuity, final double quality, final double radius, final boolean filled) throws MaxChangedBlocksException {
        final LocalBlockVectorSet vset = new LocalBlockVectorSet();
        final List<Node> nodes = new ArrayList<Node>(nodevectors.size());
        final Interpolation interpol = new KochanekBartelsInterpolation();
        for (final BlockVector3 nodevector : nodevectors) {
            final Node n = new Node(nodevector.toVector3());
            n.setTension(tension);
            n.setBias(bias);
            n.setContinuity(continuity);
            nodes.add(n);
        }
        interpol.setNodes(nodes);
        for (double splinelength = interpol.arcLength(0.0, 1.0), loop = 0.0; loop <= 1.0; loop += 1.0 / splinelength / quality) {
            final BlockVector3 tipv = interpol.getPosition(loop).toBlockPoint();
            if (radius == 0.0) {
                pattern.apply(this, tipv, tipv);
                ++this.changes;
            }
            else {
                vset.add(tipv);
            }
        }
        if (radius != 0.0) {
            Set<BlockVector3> newVset = getBallooned(vset, radius);
            if (!filled) {
                newVset = this.getHollowed(newVset);
            }
            return this.changes += this.setBlocks(newVset, pattern);
        }
        return this.changes;
    }
    
    private static Set<BlockVector3> getBallooned(final Set<BlockVector3> vset, final double radius) {
        if (radius < 1.0) {
            return vset;
        }
        final LocalBlockVectorSet returnset = new LocalBlockVectorSet();
        final int ceilrad = (int)Math.ceil(radius);
        for (final BlockVector3 v : vset) {
            final int tipx = v.getBlockX();
            final int tipy = v.getBlockY();
            final int tipz = v.getBlockZ();
            for (int loopx = tipx - ceilrad; loopx <= tipx + ceilrad; ++loopx) {
                for (int loopy = tipy - ceilrad; loopy <= tipy + ceilrad; ++loopy) {
                    for (int loopz = tipz - ceilrad; loopz <= tipz + ceilrad; ++loopz) {
                        if (MathMan.hypot(loopx - tipx, loopy - tipy, loopz - tipz) <= radius) {
                            returnset.add(loopx, loopy, loopz);
                        }
                    }
                }
            }
        }
        return returnset;
    }
    
    public static Set<BlockVector3> getStretched(final Set<BlockVector3> vset, final double radius) {
        if (radius < 1.0) {
            return vset;
        }
        final LocalBlockVectorSet returnset = new LocalBlockVectorSet();
        final int ceilrad = (int)Math.ceil(radius);
        for (final BlockVector3 v : vset) {
            final int tipx = v.getBlockX();
            final int tipy = v.getBlockY();
            final int tipz = v.getBlockZ();
            for (int loopx = tipx - ceilrad; loopx <= tipx + ceilrad; ++loopx) {
                for (int loopz = tipz - ceilrad; loopz <= tipz + ceilrad; ++loopz) {
                    if (MathMan.hypot(loopx - tipx, 0.0, loopz - tipz) <= radius) {
                        returnset.add(loopx, v.getBlockY(), loopz);
                    }
                }
            }
        }
        return returnset;
    }
    
    public Set<BlockVector3> getOutline(final Set<BlockVector3> vset) {
        final LocalBlockVectorSet returnset = new LocalBlockVectorSet();
        final LocalBlockVectorSet newset = new LocalBlockVectorSet();
        newset.addAll(vset);
        for (final BlockVector3 v : newset) {
            final int x = v.getX();
            final int y = v.getY();
            final int z = v.getZ();
            if (!newset.contains(x + 1, y, z) || !newset.contains(x - 1, y, z) || !newset.contains(x, y, z + 1) || !newset.contains(x, y, z - 1)) {
                returnset.add(v);
            }
        }
        return returnset;
    }
    
    public Set<BlockVector3> getHollowed(final Set<BlockVector3> vset) {
        final Set<BlockVector3> returnset = new LocalBlockVectorSet();
        final LocalBlockVectorSet newset = new LocalBlockVectorSet();
        newset.addAll(vset);
        for (final BlockVector3 v : newset) {
            final int x = v.getX();
            final int y = v.getY();
            final int z = v.getZ();
            if (!newset.contains(x + 1, y, z) || !newset.contains(x - 1, y, z) || !newset.contains(x, y + 1, z) || !newset.contains(x, y - 1, z) || !newset.contains(x, y, z + 1) || !newset.contains(x, y, z - 1)) {
                returnset.add(v);
            }
        }
        return returnset;
    }
    
    private void recurseHollow(final Region region, final BlockVector3 origin, final Set<BlockVector3> outside, final Mask mask) {
        final LocalBlockVectorSet queue = new LocalBlockVectorSet();
        queue.add(origin);
        while (!queue.isEmpty()) {
            final Iterator<BlockVector3> iter = queue.iterator();
            while (iter.hasNext()) {
                final BlockVector3 current = iter.next();
                iter.remove();
                if (mask.test(current)) {
                    continue;
                }
                if (!outside.add(current)) {
                    continue;
                }
                if (!region.contains(current)) {
                    continue;
                }
                for (final BlockVector3 recurseDirection : EditSession.recurseDirections) {
                    queue.add(current.add(recurseDirection));
                }
            }
        }
    }
    
    public int makeBiomeShape(final Region region, final Vector3 zero, final Vector3 unit, final BiomeType biomeType, final String expressionString, final boolean hollow) throws ExpressionException {
        return this.makeBiomeShape(region, zero, unit, biomeType, expressionString, hollow, WorldEdit.getInstance().getConfiguration().calculationTimeout);
    }
    
    public int makeBiomeShape(final Region region, final Vector3 zero, final Vector3 unit, final BiomeType biomeType, final String expressionString, final boolean hollow, final int timeout) throws ExpressionException {
        final Expression expression = Expression.compile(expressionString, "x", "y", "z");
        expression.optimize();
        final EditSession editSession = this;
        final WorldEditExpressionEnvironment environment = new WorldEditExpressionEnvironment(editSession, unit, zero);
        expression.setEnvironment(environment);
        final AtomicInteger timedOut = new AtomicInteger();
        final ArbitraryBiomeShape shape = new ArbitraryBiomeShape(region) {
            @Override
            protected BiomeType getBiome(final int x, final int y, final int z, final BiomeType defaultBiomeType) {
                environment.setCurrentBlock(x, y, z);
                final double scaledX = (x - zero.getX()) / unit.getX();
                final double scaledY = (y - zero.getY()) / unit.getY();
                final double scaledZ = (z - zero.getZ()) / unit.getZ();
                try {
                    if (expression.evaluate(new double[] { scaledX, scaledY, scaledZ }, timeout) <= 0.0) {
                        return null;
                    }
                    return defaultBiomeType;
                }
                catch (final ExpressionTimeoutException e) {
                    timedOut.getAndIncrement();
                    return null;
                }
                catch (final Exception e2) {
                    EditSession.LOGGER.warn("Failed to create shape", (Throwable)e2);
                    return null;
                }
            }
        };
        final int changed = shape.generate(this, biomeType, hollow);
        if (timedOut.get() > 0) {
            throw new ExpressionTimeoutException(String.format("%d biomes changed. %d biomes took too long to evaluate (increase time with //timeout)", changed, timedOut.get()));
        }
        return changed;
    }
    
    public boolean regenerate(final Region region) {
        return this.regenerate(region, this);
    }
    
    public boolean regenerate(final Region region, final EditSession session) {
        return session.regenerate(region, null, null);
    }
    
    private void setExistingBlocks(final BlockVector3 pos1, final BlockVector3 pos2) {
        for (int x = pos1.getX(); x <= pos2.getX(); ++x) {
            for (int z = pos1.getBlockZ(); z <= pos2.getBlockZ(); ++z) {
                for (int y = pos1.getY(); y <= pos2.getY(); ++y) {
                    this.setBlock(x, y, z, this.getFullBlock(x, y, z));
                }
            }
        }
    }
    
    public boolean regenerate(final Region region, final BiomeType biome, final Long seed) {
        final AbstractChangeSet fcs = (AbstractChangeSet)this.getChangeSet();
        this.setChangeSet(null);
        final FaweRegionExtent fe = this.getRegionExtent();
        final boolean cuboid = region instanceof CuboidRegion;
        if (fe != null && cuboid) {
            final BlockVector3 max = region.getMaximumPoint();
            final BlockVector3 min = region.getMinimumPoint();
            if (!fe.contains(max.getBlockX(), max.getBlockY(), max.getBlockZ()) && !fe.contains(min.getBlockX(), min.getBlockY(), min.getBlockZ())) {
                throw FaweCache.OUTSIDE_REGION;
            }
        }
        final Set<BlockVector2> chunks = region.getChunks();
        final MutableBlockVector3 mutable = new MutableBlockVector3();
        final MutableBlockVector3 mutable2 = new MutableBlockVector3();
        final MutableBlockVector2 mutable2D = new MutableBlockVector2();
        for (final BlockVector2 chunk : chunks) {
            final int cx = chunk.getBlockX();
            final int cz = chunk.getBlockZ();
            final int bx = cx << 4;
            final int bz = cz << 4;
            final BlockVector3 cmin = BlockVector3.at(bx, 0, bz);
            final BlockVector3 cmax = cmin.add(15, this.maxY, 15);
            final boolean containsBot1 = fe == null || fe.contains(cmin.getBlockX(), cmin.getBlockY(), cmin.getBlockZ());
            final boolean containsBot2 = region.contains(cmin);
            final boolean containsTop1 = fe == null || fe.contains(cmax.getBlockX(), cmax.getBlockY(), cmax.getBlockZ());
            final boolean containsTop2 = region.contains(cmax);
            if (containsBot2 && containsTop2 && !containsBot1 && !containsTop1) {
                continue;
            }
            final boolean conNextX = chunks.contains(mutable2D.setComponents(cx + 1, cz));
            final boolean conNextZ = chunks.contains(mutable2D.setComponents(cx, cz + 1));
            boolean containsAny = false;
            if (cuboid && containsBot1 && containsBot2 && containsTop1 && containsTop2 && conNextX && conNextZ) {
                containsAny = true;
                if (fcs != null) {
                    for (int x = 0; x < 16; ++x) {
                        final int xx = x + bx;
                        for (int z = 0; z < 16; ++z) {
                            final int zz = z + bz;
                            for (int y = this.minY; y < this.maxY + 1; ++y) {
                                final BaseBlock block = this.getFullBlock(mutable.setComponents(xx, y, zz));
                                fcs.add(mutable, block, BlockTypes.AIR.getDefaultState().toBaseBlock());
                            }
                        }
                    }
                }
            }
            else {
                if (!conNextX) {
                    this.setExistingBlocks(mutable.setComponents(bx + 16, 0, bz), mutable2.setComponents(bx + 31, this.maxY, bz + 15));
                }
                if (!conNextZ) {
                    this.setExistingBlocks(mutable.setComponents(bx, 0, bz + 16), mutable2.setComponents(bx + 15, this.maxY, bz + 31));
                }
                if (!chunks.contains(mutable2D.setComponents(cx + 1, cz + 1)) && !conNextX && !conNextZ) {
                    this.setExistingBlocks(mutable.setComponents(bx + 16, 0, bz + 16), mutable2.setComponents(bx + 31, this.maxY, bz + 31));
                }
                for (int x = 0; x < 16; ++x) {
                    final int xx = x + bx;
                    mutable.mutX(xx);
                    for (int z = 0; z < 16; ++z) {
                        final int zz = z + bz;
                        mutable.mutZ(zz);
                        for (int y = this.minY; y < this.maxY + 1; ++y) {
                            mutable.mutY(y);
                            final boolean contains = (fe == null || fe.contains(xx, y, zz)) && region.contains(mutable);
                            if (contains) {
                                containsAny = true;
                                if (fcs != null) {
                                    final BaseBlock block2 = this.getFullBlock(mutable);
                                    fcs.add(mutable, block2, BlockTypes.AIR.getDefaultState().toBaseBlock());
                                }
                            }
                            else {
                                final BaseBlock block2 = this.getFullBlock(mutable);
                                try {
                                    this.setBlock(mutable, block2);
                                }
                                catch (final MaxChangedBlocksException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            }
            if (!containsAny) {
                continue;
            }
            ++this.changes;
            TaskManager.taskManager().sync((RunnableVal<Object>)new RunnableVal<Object>() {
                @Override
                public void run(final Object value) {
                    EditSession.this.regenerateChunk(cx, cz, biome, seed);
                }
            });
        }
        if (this.changes != 0) {
            this.flushQueue();
            return true;
        }
        return false;
    }
    
    @Override
    public List<? extends Entity> getEntities() {
        return this.world.getEntities();
    }
    
    @Override
    public List<? extends Entity> getEntities(final Region region) {
        return this.world.getEntities(region);
    }
    
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        try {
            return this.getExtent().createEntity(location, entity);
        }
        catch (final WorldEditException e) {
            throw new RuntimeException("Unexpected exception", e);
        }
    }
    
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        try {
            return this.getExtent().createEntity(location, entity, uuid);
        }
        catch (final WorldEditException e) {
            throw new RuntimeException("Unexpected exception", e);
        }
    }
    
    @Override
    public void removeEntity(final int x, final int y, final int z, final UUID uuid) {
        try {
            this.getExtent().removeEntity(x, y, z, uuid);
        }
        catch (final WorldEditException e) {
            throw new RuntimeException("Unexpected exception", e);
        }
    }
    
    @Override
    public void generate(final Region region, final GenBase gen) throws WorldEditException {
        for (final BlockVector2 chunkPos : region.getChunks()) {
            gen.generate(chunkPos, new SingleRegionExtent(this, this.getLimit(), region));
        }
    }
    
    @Override
    public void addSchems(final Region region, final Mask mask, final List<ClipboardHolder> clipboards, final int rarity, final boolean rotate) throws WorldEditException {
        this.spawnResource(region, new SchemGen(mask, this, clipboards, rotate), rarity, 1);
    }
    
    @Override
    public void addOre(final Region region, final Mask mask, final Pattern material, final int size, final int frequency, final int rarity, final int minY, final int maxY) throws WorldEditException {
        this.spawnResource(region, new OreGen(this, mask, material, size, minY, maxY), rarity, frequency);
    }
    
    @Override
    public Clipboard lazyCopy(final Region region) {
        final WorldCopyClipboard faweClipboard = new WorldCopyClipboard(() -> this, region);
        faweClipboard.setOrigin(region.getMinimumPoint());
        return faweClipboard;
    }
    
    public int makeBlob(final BlockVector3 position, final Pattern pattern, final double size, final double frequency, final double amplitude, final Vector3 radius, final double sphericity) {
        final double seedX = ThreadLocalRandom.current().nextDouble();
        final double seedY = ThreadLocalRandom.current().nextDouble();
        final double seedZ = ThreadLocalRandom.current().nextDouble();
        final int px = position.getBlockX();
        final int py = position.getBlockY();
        final int pz = position.getBlockZ();
        final double distort = frequency / size;
        final double modX = 1.0 / radius.getX();
        final double modY = 1.0 / radius.getY();
        final double modZ = 1.0 / radius.getZ();
        final int r = (int)size;
        final int radiusSqr = (int)(size * size);
        final int sizeInt = (int)size * 2;
        if (sphericity == 1.0) {
            for (int x = -sizeInt; x <= sizeInt; ++x) {
                final double nx = seedX + x * distort;
                final double d1 = x * x * modX;
                for (int y = -sizeInt; y <= sizeInt; ++y) {
                    final double d2 = d1 + y * y * modY;
                    final double ny = seedY + y * distort;
                    for (int z = -sizeInt; z <= sizeInt; ++z) {
                        final double nz = seedZ + z * distort;
                        final double distance = d2 + z * z * modZ;
                        final double noise = amplitude * SimplexNoise.noise(nx, ny, nz);
                        if (distance + distance * noise < radiusSqr) {
                            this.setBlock(px + x, py + y, pz + z, pattern);
                        }
                    }
                }
            }
        }
        else {
            final AffineTransform transform = new AffineTransform().rotateX(ThreadLocalRandom.current().nextInt(360)).rotateY(ThreadLocalRandom.current().nextInt(360)).rotateZ(ThreadLocalRandom.current().nextInt(360));
            final double manScaleX = 1.25 + seedX * 0.5;
            final double manScaleY = 1.25 + seedY * 0.5;
            final double manScaleZ = 1.25 + seedZ * 0.5;
            final MutableVector3 mutable = new MutableVector3();
            final double roughness = 1.0 - sphericity;
            for (int xr = -sizeInt; xr <= sizeInt; ++xr) {
                for (int yr = -sizeInt; yr <= sizeInt; ++yr) {
                    for (int zr = -sizeInt; zr <= sizeInt; ++zr) {
                        mutable.mutX(xr);
                        mutable.mutY(yr);
                        mutable.mutZ(zr);
                        final Vector3 pt = transform.apply(mutable);
                        final int x2 = MathMan.roundInt(pt.getX());
                        final int y2 = MathMan.roundInt(pt.getY());
                        final int z2 = MathMan.roundInt(pt.getZ());
                        final double xScaled = Math.abs(x2) * modX;
                        final double yScaled = Math.abs(y2) * modY;
                        final double zScaled = Math.abs(z2) * modZ;
                        final double manDist = xScaled + yScaled + zScaled;
                        final double distSqr = x2 * x2 * modX + z2 * z2 * modZ + y2 * y2 * modY;
                        final double distance2 = Math.sqrt(distSqr) * sphericity + MathMan.max(manDist, xScaled * manScaleX, yScaled * manScaleY, zScaled * manScaleZ) * roughness;
                        final double noise2 = amplitude * SimplexNoise.noise(seedX + x2 * distort, seedZ + z2 * distort, seedZ + z2 * distort);
                        if (distance2 + distance2 * noise2 < r) {
                            this.setBlock(px + xr, py + yr, pz + zr, pattern);
                        }
                    }
                }
            }
        }
        return this.changes;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        recurseDirections = new BlockVector3[] { Direction.NORTH.toBlockVector(), Direction.EAST.toBlockVector(), Direction.SOUTH.toBlockVector(), Direction.WEST.toBlockVector(), Direction.UP.toBlockVector(), Direction.DOWN.toBlockVector() };
    }
    
    public enum Stage
    {
        BEFORE_HISTORY, 
        BEFORE_REORDER, 
        BEFORE_CHANGE;
    }
    
    public enum ReorderMode
    {
        MULTI_STAGE("multi"), 
        FAST("fast"), 
        NONE("none");
        
        private final String displayName;
        
        private ReorderMode(final String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return this.displayName;
        }
    }
}
