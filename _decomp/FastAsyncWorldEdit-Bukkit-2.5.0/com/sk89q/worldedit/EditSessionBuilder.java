// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.Locale;
import com.fastasyncworldedit.core.limit.PropertyRemap;
import java.util.Set;
import com.fastasyncworldedit.core.extent.FaweRegionExtent;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.extent.DisallowedBlocksExtent;
import java.util.Collection;
import java.util.HashSet;
import com.fastasyncworldedit.core.extent.StripNBTExtent;
import com.fastasyncworldedit.core.extent.LimitExtent;
import com.fastasyncworldedit.core.extent.processor.lighting.NullRelighter;
import com.fastasyncworldedit.core.extent.processor.heightmap.HeightmapProcessor;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.core.extent.processor.lighting.RelightProcessor;
import com.sk89q.worldedit.extension.platform.Capability;
import com.fastasyncworldedit.core.extent.SingleRegionExtent;
import com.fastasyncworldedit.core.extent.NullExtent;
import com.fastasyncworldedit.core.extent.MultiRegionExtent;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.core.extent.HistoryExtent;
import com.fastasyncworldedit.core.history.changeset.BlockBagChangeSet;
import com.fastasyncworldedit.core.extent.SlowExtent;
import com.sk89q.worldedit.util.Identifiable;
import com.fastasyncworldedit.core.queue.implementation.ParallelQueueExtent;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.fastasyncworldedit.core.wrappers.WorldWrapper;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.auth.Subject;
import com.fastasyncworldedit.core.util.Permission;
import com.fastasyncworldedit.core.util.MemUtil;
import com.fastasyncworldedit.core.regions.RegionWrapper;
import com.fastasyncworldedit.core.history.MemoryOptimizedHistory;
import com.fastasyncworldedit.core.history.DiskStorageHistory;
import com.fastasyncworldedit.core.history.RollbackOptimizedHistory;
import com.fastasyncworldedit.core.configuration.Settings;
import java.util.UUID;
import com.fastasyncworldedit.core.history.changeset.NullChangeSet;
import javax.annotation.Nonnull;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extension.platform.Locatable;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.extension.platform.Actor;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.extent.processor.lighting.Relighter;
import com.fastasyncworldedit.core.extent.processor.lighting.RelightMode;
import com.sk89q.worldedit.event.extent.EditSessionEvent;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.history.changeset.AbstractChangeSet;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.util.eventbus.EventBus;
import org.apache.logging.log4j.Logger;

public final class EditSessionBuilder
{
    private static final Logger LOGGER;
    private final EventBus eventBus;
    private FaweLimit limit;
    private AbstractChangeSet changeSet;
    private Region[] allowedRegions;
    private Region[] disallowedRegions;
    private Boolean fastMode;
    private Boolean checkMemory;
    private Boolean combineStages;
    private EditSessionEvent event;
    private String command;
    private RelightMode relightMode;
    private Relighter relighter;
    private Boolean wnaMode;
    private AbstractChangeSet changeTask;
    private Extent bypassHistory;
    private Extent bypassAll;
    private Extent extent;
    private boolean compiled;
    private boolean wrapped;
    @Nullable
    private World world;
    private int maxBlocks;
    @Nullable
    private Actor actor;
    @Nullable
    private BlockBag blockBag;
    private boolean tracing;
    
    EditSessionBuilder(final EventBus eventBus) {
        this.maxBlocks = -1;
        this.eventBus = eventBus;
    }
    
    public EditSessionBuilder world(@Nullable final World world) {
        this.world = world;
        return this.setDirty();
    }
    
    @Nullable
    public World getWorld() {
        return this.world;
    }
    
    public int getMaxBlocks() {
        return this.maxBlocks;
    }
    
    public EditSessionBuilder maxBlocks(final int maxBlocks) {
        this.maxBlocks = maxBlocks;
        return this.setDirty();
    }
    
    @Nullable
    public Actor getActor() {
        return this.actor;
    }
    
    public EditSessionBuilder actor(@Nullable final Actor actor) {
        this.actor = actor;
        return this.setDirty();
    }
    
    @Nullable
    public BlockBag getBlockBag() {
        return this.blockBag;
    }
    
    public EditSessionBuilder blockBag(@Nullable final BlockBag blockBag) {
        this.blockBag = blockBag;
        return this.setDirty();
    }
    
    public boolean isTracing() {
        return this.tracing;
    }
    
    public EditSessionBuilder tracing(final boolean tracing) {
        this.tracing = tracing;
        return this.setDirty();
    }
    
    public <A extends Actor & Locatable> EditSessionBuilder locatableActor(final A locatable) {
        final Extent extent = locatable.getExtent();
        Preconditions.checkArgument(extent instanceof World, "%s is not located in a World", (Object)locatable);
        return this.world((World)extent).actor(locatable);
    }
    
    public EditSession build() {
        return new EditSession(this);
    }
    
    private EditSessionBuilder setDirty() {
        this.compiled = false;
        return this;
    }
    
    public EditSessionBuilder event(@Nullable final EditSessionEvent event) {
        this.event = event;
        return this.setDirty();
    }
    
    public EditSessionBuilder limit(@Nullable final FaweLimit limit) {
        this.limit = limit;
        return this.setDirty();
    }
    
    public EditSessionBuilder limitUnlimited() {
        return this.limit(FaweLimit.MAX.copy());
    }
    
    public EditSessionBuilder limitUnprocessed(@Nonnull final Actor player) {
        this.limitUnlimited();
        final FaweLimit tmp = player.getLimit();
        this.limit.INVENTORY_MODE = tmp.INVENTORY_MODE;
        return this.setDirty();
    }
    
    public EditSessionBuilder changeSet(@Nullable final AbstractChangeSet changeSet) {
        this.changeSet = changeSet;
        return this.setDirty();
    }
    
    public EditSessionBuilder changeSetNull() {
        return this.changeSet(new NullChangeSet(this.world));
    }
    
    public EditSessionBuilder command(final String command) {
        this.command = command;
        return this;
    }
    
    public EditSessionBuilder changeSet(final boolean disk, @Nullable final UUID uuid) {
        if (disk) {
            if (Settings.settings().HISTORY.USE_DATABASE) {
                this.changeSet = new RollbackOptimizedHistory(this.world, uuid);
            }
            else {
                this.changeSet = new DiskStorageHistory(this.world, uuid);
            }
        }
        else {
            this.changeSet = new MemoryOptimizedHistory(this.world);
        }
        return this.setDirty();
    }
    
    public EditSessionBuilder allowedRegions(@Nullable final Region[] allowedRegions) {
        this.allowedRegions = allowedRegions;
        return this.setDirty();
    }
    
    @Deprecated
    public EditSessionBuilder allowedRegions(@Nullable final RegionWrapper[] allowedRegions) {
        this.allowedRegions = allowedRegions;
        return this.setDirty();
    }
    
    public EditSessionBuilder allowedRegions(@Nullable final RegionWrapper allowedRegion) {
        this.allowedRegions = (Region[])((allowedRegion == null) ? null : allowedRegion.toArray());
        return this.setDirty();
    }
    
    public EditSessionBuilder disallowedRegions(@Nullable final Region[] disallowedRegions) {
        this.disallowedRegions = disallowedRegions;
        return this.setDirty();
    }
    
    @Deprecated
    public EditSessionBuilder disallowedRegions(@Nullable final RegionWrapper[] disallowedRegions) {
        this.disallowedRegions = disallowedRegions;
        return this.setDirty();
    }
    
    public EditSessionBuilder disallowedRegions(@Nullable final RegionWrapper disallowedRegion) {
        this.disallowedRegions = (Region[])((disallowedRegion == null) ? null : disallowedRegion.toArray());
        return this.setDirty();
    }
    
    public EditSessionBuilder allowedRegionsEverywhere() {
        return this.allowedRegions(new Region[] { RegionWrapper.GLOBAL() });
    }
    
    public EditSessionBuilder fastMode(@Nullable final Boolean fastMode) {
        this.fastMode = fastMode;
        return this.setDirty();
    }
    
    public EditSessionBuilder relightMode(@Nullable final RelightMode relightMode) {
        this.relightMode = relightMode;
        return this.setDirty();
    }
    
    public EditSessionBuilder checkMemory(@Nullable final Boolean checkMemory) {
        this.checkMemory = checkMemory;
        return this.setDirty();
    }
    
    public EditSessionBuilder combineStages(@Nullable final Boolean combineStages) {
        this.combineStages = combineStages;
        return this.setDirty();
    }
    
    public EditSessionBuilder compile() {
        if (this.compiled) {
            return this;
        }
        this.compiled = true;
        this.wrapped = false;
        if (this.event == null) {
            this.event = new EditSessionEvent(this.world, this.actor, -1, null);
        }
        if (this.actor == null && this.event.getActor() != null) {
            this.actor = this.event.getActor();
        }
        if (this.limit == null) {
            if (this.actor == null) {
                this.limit = FaweLimit.MAX;
            }
            else {
                this.limit = this.actor.getLimit();
            }
        }
        if (this.fastMode == null) {
            if (this.actor == null) {
                this.fastMode = !Settings.settings().HISTORY.ENABLE_FOR_CONSOLE;
            }
            else {
                this.fastMode = this.actor.getSession().hasFastMode();
            }
        }
        if (this.checkMemory == null) {
            this.checkMemory = (this.actor != null && !this.fastMode);
        }
        if (this.checkMemory && MemUtil.isMemoryLimitedSlow()) {
            if (Permission.hasPermission(this.actor, "worldedit.fast")) {
                this.actor.print(Caption.of("fawe.info.worldedit.oom.admin", new Object[0]));
            }
            throw FaweCache.LOW_MEMORY;
        }
        this.blockBag = ((this.limit.INVENTORY_MODE != 0) ? this.blockBag : null);
        this.limit = this.limit.copy();
        if (this.extent == null) {
            IQueueExtent<IQueueChunk> queue = null;
            final World unwrapped = WorldWrapper.unwrap(this.world);
            final boolean placeChunks = (this.fastMode || this.limit.FAST_PLACEMENT) && (this.wnaMode == null || !this.wnaMode);
            if (placeChunks) {
                this.wnaMode = false;
                if (unwrapped instanceof IQueueExtent) {
                    queue = (IQueueExtent<IQueueChunk>)(this.extent = unwrapped);
                }
                else if (Settings.settings().QUEUE.PARALLEL_THREADS > 1 && !Fawe.isMainThread()) {
                    final ParallelQueueExtent parallel = new ParallelQueueExtent(Fawe.instance().getQueueHandler(), this.world, this.fastMode);
                    queue = parallel.getExtent();
                    this.extent = parallel;
                }
                else {
                    queue = (IQueueExtent<IQueueChunk>)(this.extent = Fawe.instance().getQueueHandler().getQueue(this.world));
                }
            }
            else {
                this.wnaMode = true;
                this.extent = this.world;
            }
            if (this.combineStages == null) {
                this.combineStages = (Settings.settings().HISTORY.COMBINE_STAGES && this.limit.FAST_PLACEMENT && this.blockBag == null);
            }
            final Extent wrapExtent = this.wrapExtent(this.extent, this.eventBus, this.event, EditSession.Stage.BEFORE_CHANGE);
            this.bypassAll = wrapExtent;
            this.extent = wrapExtent;
            final Extent wrapExtent2 = this.wrapExtent(this.bypassAll, this.eventBus, this.event, EditSession.Stage.BEFORE_REORDER);
            this.extent = wrapExtent2;
            this.bypassHistory = wrapExtent2;
            if (!this.fastMode || this.changeSet != null) {
                if (this.changeSet == null) {
                    if (Settings.settings().HISTORY.USE_DISK) {
                        final UUID uuid = (this.actor == null) ? Identifiable.CONSOLE : this.actor.getUniqueId();
                        if (Settings.settings().HISTORY.USE_DATABASE) {
                            this.changeSet = new RollbackOptimizedHistory(this.world, uuid);
                        }
                        else {
                            this.changeSet = new DiskStorageHistory(this.world, uuid);
                        }
                    }
                    else {
                        if (!this.combineStages || Settings.settings().HISTORY.COMPRESSION_LEVEL == 0) {}
                        this.changeSet = new MemoryOptimizedHistory(this.world);
                    }
                }
                if (this.limit.SPEED_REDUCTION > 0) {
                    final SlowExtent slowExtent = new SlowExtent(this.bypassHistory, this.limit.SPEED_REDUCTION);
                    this.bypassHistory = slowExtent;
                    this.extent = slowExtent;
                }
                if (this.command != null && this.changeSet instanceof RollbackOptimizedHistory) {
                    ((RollbackOptimizedHistory)this.changeSet).setCommand(this.command);
                }
                if (!(this.changeSet instanceof NullChangeSet)) {
                    if (this.blockBag != null) {
                        this.changeSet = new BlockBagChangeSet(this.changeSet, this.blockBag, this.limit.INVENTORY_MODE == 1);
                    }
                    if (this.combineStages) {
                        this.changeTask = this.changeSet;
                        this.extent = this.extent.enableHistory(this.changeSet);
                    }
                    else {
                        this.extent = new HistoryExtent(this.extent, this.changeSet);
                    }
                }
            }
            if (this.allowedRegions == null && Settings.settings().REGION_RESTRICTIONS && this.actor != null && !this.actor.hasPermission("fawe.bypass") && !this.actor.hasPermission("fawe.bypass.regions") && this.actor instanceof Player) {
                final Player player = (Player)this.actor;
                this.allowedRegions = player.getAllowedRegions();
            }
            if (this.disallowedRegions == null && Settings.settings().REGION_RESTRICTIONS && Settings.settings().REGION_RESTRICTIONS_OPTIONS.ALLOW_BLACKLISTS && this.actor != null && !this.actor.hasPermission("fawe.bypass") && !this.actor.hasPermission("fawe.bypass.regions") && this.actor instanceof Player) {
                final Player player = (Player)this.actor;
                this.disallowedRegions = player.getDisallowedRegions();
            }
            FaweRegionExtent regionExtent = null;
            if (this.disallowedRegions != null) {
                regionExtent = new MultiRegionExtent(this.extent, this.limit, this.allowedRegions, this.disallowedRegions);
            }
            else if (this.allowedRegions == null) {
                this.allowedRegions = new Region[] { RegionWrapper.GLOBAL() };
            }
            else if (this.allowedRegions.length == 0) {
                regionExtent = new NullExtent(this.extent, FaweCache.NO_REGION);
            }
            else if (this.allowedRegions.length == 1) {
                regionExtent = new SingleRegionExtent(this.extent, this.limit, this.allowedRegions[0]);
            }
            else {
                regionExtent = new MultiRegionExtent(this.extent, this.limit, this.allowedRegions, null);
            }
            if (placeChunks) {
                if ((this.relightMode != null && this.relightMode != RelightMode.NONE) || (this.relightMode == null && Settings.settings().LIGHTING.MODE > 0)) {
                    this.relighter = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).getRelighterFactory().createRelighter(this.relightMode, this.world, queue);
                    queue.addProcessor(new RelightProcessor(this.relighter));
                }
                queue.addProcessor(new HeightmapProcessor(this.world.getMinY(), this.world.getMaxY()));
                final IBatchProcessor platformProcessor = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).getPlatformProcessor(this.fastMode);
                if (platformProcessor != null) {
                    queue.addProcessor(platformProcessor);
                }
                final IBatchProcessor platformPostProcessor = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).getPlatformPostProcessor(this.fastMode);
                if (platformPostProcessor != null) {
                    queue.addPostProcessor(platformPostProcessor);
                }
            }
            else {
                this.relighter = NullRelighter.INSTANCE;
            }
            if (this.limit != null && !this.limit.isUnlimited() && regionExtent != null) {
                this.extent = new LimitExtent(regionExtent, this.limit);
            }
            else if (this.limit != null && !this.limit.isUnlimited()) {
                this.extent = new LimitExtent(this.extent, this.limit);
            }
            else if (regionExtent != null) {
                this.extent = regionExtent;
            }
            if (this.limit != null && this.limit.STRIP_NBT != null && !this.limit.STRIP_NBT.isEmpty()) {
                if (placeChunks) {
                    queue.addProcessor(new StripNBTExtent(this.extent, this.limit.STRIP_NBT));
                }
                else {
                    this.extent = new StripNBTExtent(this.extent, this.limit.STRIP_NBT);
                }
            }
            if (this.limit != null && !this.limit.isUnlimited()) {
                final Set<String> limitBlocks = new HashSet<String>();
                if ((this.getActor() == null || this.getActor().hasPermission("worldedit.anyblock")) && this.limit.UNIVERSAL_DISALLOWED_BLOCKS) {
                    limitBlocks.addAll(WorldEdit.getInstance().getConfiguration().disallowedBlocks);
                }
                if (this.limit.DISALLOWED_BLOCKS != null && !this.limit.DISALLOWED_BLOCKS.isEmpty()) {
                    limitBlocks.addAll(this.limit.DISALLOWED_BLOCKS);
                }
                final Set<PropertyRemap<?>> remaps = this.limit.REMAP_PROPERTIES;
                if (!limitBlocks.isEmpty() || (remaps != null && !remaps.isEmpty())) {
                    if (placeChunks) {
                        queue.addProcessor(new DisallowedBlocksExtent(this.extent, limitBlocks, remaps));
                    }
                    else {
                        this.extent = new DisallowedBlocksExtent(this.extent, limitBlocks, remaps);
                    }
                }
            }
            this.extent = this.wrapExtent(this.extent, this.eventBus, this.event, EditSession.Stage.BEFORE_HISTORY);
        }
        return this;
    }
    
    public Relighter getRelighter() {
        return this.relighter;
    }
    
    public boolean isWNAMode() {
        return this.wnaMode;
    }
    
    @Nullable
    public Region[] getAllowedRegions() {
        return this.allowedRegions;
    }
    
    public EditSessionBuilder forceWNA() {
        this.wnaMode = true;
        return this.setDirty();
    }
    
    public boolean isWrapped() {
        return this.wrapped;
    }
    
    public Extent getBypassHistory() {
        return this.bypassHistory;
    }
    
    public Extent getBypassAll() {
        return this.bypassAll;
    }
    
    @Nonnull
    public FaweLimit getLimit() {
        return this.limit;
    }
    
    public AbstractChangeSet getChangeTask() {
        return this.changeTask;
    }
    
    public Extent getExtent() {
        return (this.extent != null) ? this.extent : this.world;
    }
    
    private Extent wrapExtent(final Extent extent, final EventBus eventBus, EditSessionEvent event, final EditSession.Stage stage) {
        event = event.clone(stage);
        event.setExtent(extent);
        eventBus.post(event);
        if (event.isCancelled()) {
            return new NullExtent(extent, FaweCache.MANUAL);
        }
        final Extent toReturn = event.getExtent();
        if (toReturn instanceof com.sk89q.worldedit.extent.NullExtent) {
            return new NullExtent(toReturn, FaweCache.MANUAL);
        }
        if (toReturn != extent) {
            final String className = toReturn.getClass().getName().toLowerCase(Locale.ROOT);
            for (final String allowed : Settings.settings().EXTENT.ALLOWED_PLUGINS) {
                if (className.contains(allowed.toLowerCase(Locale.ROOT))) {
                    this.wrapped = true;
                    return toReturn;
                }
            }
            if (Settings.settings().EXTENT.DEBUG) {
                if (event.getActor() != null) {
                    event.getActor().printDebug(TextComponent.of("Potentially unsafe extent blocked: " + toReturn.getClass().getName()));
                    event.getActor().print(TextComponent.of("- For area restrictions and block logging, it is recommended that third party plugins use the FAWE API"));
                    event.getActor().print(TextComponent.of("- Add the following line to the `allowed-plugins` list in the FAWE config.yml to let FAWE recognize the extent:"));
                    event.getActor().print(toReturn.getClass().getName());
                }
                else {
                    EditSessionBuilder.LOGGER.warn("Potentially unsafe extent blocked: {}", (Object)toReturn.getClass().getName());
                    EditSessionBuilder.LOGGER.warn(" - For area restrictions and block logging, it is recommended that third party plugins use the FAWE API");
                    EditSessionBuilder.LOGGER.warn(" - Add the following classpath to the `allowed-plugins` list in the FAWE config.yml to let FAWE recognize the extent:");
                    EditSessionBuilder.LOGGER.warn(toReturn.getClass().getName());
                }
            }
        }
        return extent;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
