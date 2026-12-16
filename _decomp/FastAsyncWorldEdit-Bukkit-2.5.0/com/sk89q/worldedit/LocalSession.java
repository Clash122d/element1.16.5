// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.jchronic.utils.Span;
import com.sk89q.jchronic.Chronic;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Time;
import java.util.TimeZone;
import java.util.Calendar;
import com.sk89q.worldedit.internal.cui.SelectionShapeEvent;
import com.sk89q.worldedit.internal.cui.CUIRegion;
import com.sk89q.worldedit.internal.cui.CUIEvent;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.Objects;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.internal.cui.ServerCUIHandler;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.blocks.BaseItemStack;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.command.tool.InvalidToolBindException;
import com.sk89q.worldedit.command.tool.NavigationWand;
import com.sk89q.worldedit.world.item.ItemTypes;
import com.sk89q.worldedit.command.tool.BrushTool;
import com.fastasyncworldedit.core.util.BrushCache;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.util.HandSide;
import com.sk89q.worldedit.command.tool.SelectionWand;
import com.sk89q.worldedit.extension.platform.Locatable;
import javax.annotation.Nonnull;
import com.fastasyncworldedit.core.extent.clipboard.MultiClipboardHolder;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.function.operation.ChangeSetExecutor;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import java.util.ListIterator;
import com.fastasyncworldedit.core.limit.FaweLimit;
import com.sk89q.worldedit.util.Identifiable;
import com.fastasyncworldedit.core.history.DiskStorageHistory;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldedit.history.changeset.ChangeSet;
import java.io.OutputStream;
import com.fastasyncworldedit.core.internal.io.FaweOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import com.fastasyncworldedit.core.internal.io.FaweInputStream;
import java.io.FileInputStream;
import com.fastasyncworldedit.core.util.StringMan;
import com.fastasyncworldedit.core.util.MainUtil;
import java.io.File;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.math.sparsebits.SparseBitSet;
import com.fastasyncworldedit.core.wrappers.WorldWrapper;
import com.fastasyncworldedit.core.configuration.Settings;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldedit.command.tool.SinglePickaxe;
import java.util.concurrent.locks.ReentrantLock;
import java.util.Collections;
import java.util.LinkedList;
import com.sk89q.worldedit.regions.selector.CuboidRegionSelector;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.regions.selector.RegionSelectorType;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.util.Countable;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.UUID;
import java.time.ZoneId;
import com.sk89q.worldedit.util.SideEffectSet;
import com.sk89q.worldedit.world.snapshot.Snapshot;
import com.sk89q.worldedit.command.tool.BlockTool;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.world.World;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.fastasyncworldedit.core.util.TextureUtil;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.command.tool.Tool;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.concurrent.locks.Lock;
import java.util.List;
import com.sk89q.worldedit.regions.RegionSelector;
import java.util.concurrent.atomic.AtomicBoolean;
import com.fastasyncworldedit.core.util.TextureHolder;

public class LocalSession implements TextureHolder
{
    private static final transient int CUI_VERSION_UNINITIALIZED = -1;
    public static transient int MAX_HISTORY_SIZE;
    private transient LocalConfiguration config;
    private final transient AtomicBoolean dirty;
    private transient int failedCuiAttempts;
    private transient boolean hasCUISupport;
    private transient int cuiVersion;
    private transient RegionSelector selector;
    private transient boolean placeAtPos1;
    private final transient List<Object> history;
    private transient volatile Integer historyNegativeIndex;
    private final transient Lock historyWriteLock;
    private final transient Int2ObjectOpenHashMap<Tool> tools;
    private transient Mask sourceMask;
    private transient TextureUtil texture;
    private transient ResettableExtent transform;
    private transient World currentWorld;
    private transient ClipboardHolder clipboard;
    private final transient Object clipboardLock;
    private transient boolean superPickaxe;
    private transient BlockTool pickaxeMode;
    private transient int maxBlocksChanged;
    private transient int maxTimeoutTime;
    private transient boolean useInventory;
    private transient Snapshot snapshot;
    private transient com.sk89q.worldedit.world.snapshot.experimental.Snapshot snapshotExperimental;
    private transient SideEffectSet sideEffectSet;
    private transient Mask mask;
    private transient ZoneId timezone;
    private transient UUID uuid;
    private transient volatile long historySize;
    private transient BlockVector3 cuiTemporaryBlock;
    private final transient EditSession.ReorderMode reorderMode;
    private transient List<Countable<BlockState>> lastDistribution;
    private transient World worldOverride;
    private transient boolean tickingWatchdog;
    private transient boolean hasBeenToldVersion;
    private transient boolean tracingActions;
    private String lastScript;
    private RegionSelectorType defaultSelector;
    private boolean useServerCUI;
    private ItemType wandItem;
    private ItemType navWandItem;
    private transient boolean loadDefaults;
    
    public LocalSession() {
        this.dirty = new AtomicBoolean();
        this.failedCuiAttempts = 0;
        this.hasCUISupport = false;
        this.cuiVersion = -1;
        this.selector = new CuboidRegionSelector();
        this.placeAtPos1 = false;
        this.history = Collections.synchronizedList((List<Object>)new LinkedList<Object>() {
            @Override
            public Object get(final int index) {
                Object value = super.get(index);
                if (value instanceof Integer) {
                    value = LocalSession.this.getChangeSet(value);
                    this.set(index, value);
                }
                return value;
            }
            
            @Override
            public Object remove(final int index) {
                return LocalSession.this.getChangeSet(super.remove(index));
            }
        });
        this.historyWriteLock = new ReentrantLock(true);
        this.tools = new Int2ObjectOpenHashMap<Tool>(0);
        this.transform = null;
        this.clipboardLock = new Object();
        this.superPickaxe = false;
        this.pickaxeMode = new SinglePickaxe();
        this.maxBlocksChanged = -1;
        this.sideEffectSet = SideEffectSet.defaults();
        this.timezone = ZoneId.systemDefault();
        this.historySize = 0L;
        this.reorderMode = EditSession.ReorderMode.MULTI_STAGE;
        this.tickingWatchdog = false;
        this.useServerCUI = false;
        this.loadDefaults = true;
    }
    
    public LocalSession(@Nullable final LocalConfiguration config) {
        this.dirty = new AtomicBoolean();
        this.failedCuiAttempts = 0;
        this.hasCUISupport = false;
        this.cuiVersion = -1;
        this.selector = new CuboidRegionSelector();
        this.placeAtPos1 = false;
        this.history = Collections.synchronizedList((List<Object>)new LinkedList<Object>() {
            @Override
            public Object get(final int index) {
                Object value = super.get(index);
                if (value instanceof Integer) {
                    value = LocalSession.this.getChangeSet(value);
                    this.set(index, value);
                }
                return value;
            }
            
            @Override
            public Object remove(final int index) {
                return LocalSession.this.getChangeSet(super.remove(index));
            }
        });
        this.historyWriteLock = new ReentrantLock(true);
        this.tools = new Int2ObjectOpenHashMap<Tool>(0);
        this.transform = null;
        this.clipboardLock = new Object();
        this.superPickaxe = false;
        this.pickaxeMode = new SinglePickaxe();
        this.maxBlocksChanged = -1;
        this.sideEffectSet = SideEffectSet.defaults();
        this.timezone = ZoneId.systemDefault();
        this.historySize = 0L;
        this.reorderMode = EditSession.ReorderMode.MULTI_STAGE;
        this.tickingWatchdog = false;
        this.useServerCUI = false;
        this.loadDefaults = true;
        this.config = config;
    }
    
    public void setConfiguration(final LocalConfiguration config) {
        Preconditions.checkNotNull((Object)config);
        this.config = config;
    }
    
    public void postLoad() {
        if (this.defaultSelector != null) {
            this.selector = this.defaultSelector.createSelector();
        }
        if (this.worldOverride != null) {
            this.selector.setWorld(this.worldOverride);
        }
        else {
            this.selector.setWorld(this.currentWorld);
        }
    }
    
    public boolean loadSessionHistoryFromDisk(final UUID uuid, World world) {
        if (world == null || uuid == null) {
            return false;
        }
        if (Settings.settings().HISTORY.USE_DISK) {
            LocalSession.MAX_HISTORY_SIZE = Integer.MAX_VALUE;
        }
        world = WorldWrapper.unwrap(world);
        if (!world.equals(this.currentWorld)) {
            this.saveHistoryNegativeIndex(this.uuid = uuid, this.currentWorld);
            this.history.clear();
            this.currentWorld = world;
            if (this.loadHistoryChangeSets(uuid, this.currentWorld)) {
                this.loadHistoryNegativeIndex(uuid, this.currentWorld);
                return true;
            }
            this.historyNegativeIndex = 0;
        }
        return false;
    }
    
    private boolean loadHistoryChangeSets(final UUID uuid, final World world) {
        final SparseBitSet set = new SparseBitSet();
        final File folder = MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.HISTORY + File.separator + world.getName() + File.separator + uuid);
        if (folder.isDirectory()) {
            folder.listFiles(pathname -> {
                final String name = pathname.getName();
                Integer val = null;
                if (pathname.isDirectory()) {
                    val = StringMan.toInteger(name, 0, name.length());
                }
                else {
                    final int i = name.lastIndexOf(46);
                    if (i != -1) {
                        val = StringMan.toInteger(name, 0, i);
                    }
                }
                if (val != null) {
                    set.set(val);
                }
                return false;
            });
        }
        if (!set.isEmpty()) {
            this.historySize = MainUtil.getTotalSize(folder.toPath());
            for (int index = set.nextSetBit(0); index != -1; index = set.nextSetBit(index + 1)) {
                this.history.add(index);
            }
        }
        else {
            this.historySize = 0L;
        }
        return !set.isEmpty();
    }
    
    private void loadHistoryNegativeIndex(final UUID uuid, final World world) {
        if (!Settings.settings().HISTORY.USE_DISK) {
            return;
        }
        final File file = MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.HISTORY + File.separator + world.getName() + File.separator + uuid + File.separator + "index");
        if (file.exists()) {
            try (final FaweInputStream is = new FaweInputStream(new FileInputStream(file))) {
                this.historyNegativeIndex = Math.min(Math.max(0, is.readInt()), this.history.size());
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        else {
            this.historyNegativeIndex = 0;
        }
    }
    
    private void saveHistoryNegativeIndex(final UUID uuid, final World world) {
        if (world == null || !Settings.settings().HISTORY.USE_DISK) {
            return;
        }
        final File file = MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.HISTORY + File.separator + world.getNameUnsafe() + File.separator + uuid + File.separator + "index");
        if (this.getHistoryNegativeIndex() != 0) {
            try {
                if (!file.exists()) {
                    file.getParentFile().mkdirs();
                    file.createNewFile();
                }
                try (final FaweOutputStream os = new FaweOutputStream(new FileOutputStream(file))) {
                    os.writeInt(this.getHistoryNegativeIndex());
                }
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        else if (file.exists()) {
            file.delete();
        }
    }
    
    public boolean isDirty() {
        return this.dirty.get();
    }
    
    private void setDirty() {
        this.dirty.set(true);
    }
    
    public int getHistoryIndex() {
        return this.history.size() - 1 - ((this.historyNegativeIndex == null) ? 0 : this.historyNegativeIndex);
    }
    
    public int getHistoryNegativeIndex() {
        return (this.historyNegativeIndex == null) ? (this.historyNegativeIndex = 0) : this.historyNegativeIndex;
    }
    
    public List<ChangeSet> getHistory() {
        return this.history.stream().map((Function<? super Object, ?>)this::getChangeSet).collect((Collector<? super Object, ?, List<ChangeSet>>)Collectors.toList());
    }
    
    public boolean save() {
        this.saveHistoryNegativeIndex(this.uuid, this.currentWorld);
        if (this.defaultSelector == RegionSelectorType.CUBOID) {
            this.defaultSelector = null;
        }
        return this.lastScript != null || this.defaultSelector != null;
    }
    
    public boolean compareAndResetDirty() {
        return this.dirty.compareAndSet(true, false);
    }
    
    public ZoneId getTimeZone() {
        return this.timezone;
    }
    
    public void setTimezone(final ZoneId timezone) {
        Preconditions.checkNotNull((Object)timezone);
        this.timezone = timezone;
    }
    
    public void clearHistory() {
        this.historyWriteLock.lock();
        try {
            for (final Object item : this.history) {
                this.getChangeSet(item).delete();
            }
            this.history.clear();
        }
        finally {
            this.historyWriteLock.unlock();
        }
        this.historyNegativeIndex = 0;
        this.save();
        this.historySize = 0L;
        this.currentWorld = null;
    }
    
    public void remember(final EditSession editSession) {
        Preconditions.checkNotNull((Object)editSession);
        if (editSession.size() == 0) {
            return;
        }
        final Actor actor = editSession.getActor();
        final int limit = (actor == null) ? Integer.MAX_VALUE : actor.getLimit().MAX_HISTORY;
        this.remember(editSession, true, limit);
    }
    
    private ChangeSet getChangeSet(final Object o) {
        if (o instanceof final ChangeSet cs) {
            try {
                cs.close();
            }
            catch (final IOException e) {
                e.printStackTrace();
                return null;
            }
            return cs;
        }
        if (o instanceof Integer) {
            final File folder = MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.HISTORY + File.separator + this.currentWorld.getName() + File.separator + this.uuid);
            final File specific = new File(folder, o.toString());
            if (!specific.isDirectory()) {
                return new DiskStorageHistory(this.currentWorld, this.uuid, (int)o);
            }
        }
        return null;
    }
    
    public void remember(final Identifiable player, final World world, final ChangeSet changeSet, final FaweLimit limit) {
        this.historyWriteLock.lock();
        try {
            if (Settings.settings().HISTORY.USE_DISK) {
                LocalSession.MAX_HISTORY_SIZE = Integer.MAX_VALUE;
            }
            if (changeSet.size() == 0) {
                return;
            }
            this.loadSessionHistoryFromDisk(player.getUniqueId(), world);
            if (changeSet instanceof ChangeSet) {
                final ListIterator<Object> iter = this.history.listIterator();
                int i = 0;
                final int cutoffIndex = this.history.size() - this.getHistoryNegativeIndex();
                while (iter.hasNext()) {
                    final Object item = iter.next();
                    if (++i > cutoffIndex) {
                        ChangeSet oldChangeSet;
                        if (item instanceof final ChangeSet set) {
                            oldChangeSet = set;
                        }
                        else {
                            oldChangeSet = this.getChangeSet(item);
                        }
                        this.historySize -= MainUtil.getSize(oldChangeSet);
                        iter.remove();
                    }
                }
            }
            this.historySize += MainUtil.getSize(changeSet);
            this.history.add(changeSet);
            if (this.getHistoryNegativeIndex() != 0) {
                this.setDirty();
                this.historyNegativeIndex = 0;
            }
            if (limit != null) {
                final int limitMb = limit.MAX_HISTORY;
                while (((!Settings.settings().HISTORY.USE_DISK && this.history.size() > LocalSession.MAX_HISTORY_SIZE) || this.historySize >> 20 > limitMb) && this.history.size() > 1) {
                    final ChangeSet item2 = this.history.remove(0);
                    item2.delete();
                    final long size = MainUtil.getSize(item2);
                    this.historySize -= size;
                }
            }
        }
        finally {
            this.historyWriteLock.unlock();
        }
    }
    
    public void remember(final EditSession editSession, final boolean append, final int limitMb) {
        this.historyWriteLock.lock();
        try {
            if (Settings.settings().HISTORY.USE_DISK) {
                LocalSession.MAX_HISTORY_SIZE = Integer.MAX_VALUE;
            }
            editSession.flushQueue();
            if (editSession.getChangeSet() == null || limitMb == 0 || (this.historySize >> 20 > limitMb && !append)) {
                return;
            }
            final ChangeSet changeSet = editSession.getChangeSet();
            if (changeSet.isEmpty()) {
                return;
            }
            final Actor actor = editSession.getActor();
            if (actor != null) {
                this.loadSessionHistoryFromDisk(actor.getUniqueId(), editSession.getWorld());
            }
            if (append) {
                final ListIterator<Object> iter = this.history.listIterator();
                int i = 0;
                final int cutoffIndex = this.history.size() - this.getHistoryNegativeIndex();
                while (iter.hasNext()) {
                    final Object item = iter.next();
                    if (++i > cutoffIndex) {
                        ChangeSet oldChangeSet;
                        if (item instanceof final ChangeSet set) {
                            oldChangeSet = set;
                        }
                        else {
                            oldChangeSet = this.getChangeSet(item);
                        }
                        this.historySize -= MainUtil.getSize(oldChangeSet);
                        iter.remove();
                    }
                }
            }
            this.historySize += MainUtil.getSize(changeSet);
            if (append) {
                this.history.add(changeSet);
                if (this.getHistoryNegativeIndex() != 0) {
                    this.setDirty();
                    this.historyNegativeIndex = 0;
                }
            }
            else {
                this.history.add(0, changeSet);
            }
            while (((!Settings.settings().HISTORY.USE_DISK && this.history.size() > LocalSession.MAX_HISTORY_SIZE) || this.historySize >> 20 > limitMb) && this.history.size() > 1) {
                final ChangeSet item2 = this.history.remove(0);
                item2.delete();
                final long size = MainUtil.getSize(item2);
                this.historySize -= size;
            }
        }
        finally {
            this.historyWriteLock.unlock();
        }
    }
    
    public EditSession undo(@Nullable final BlockBag newBlockBag, final Actor actor) {
        Preconditions.checkNotNull((Object)actor);
        final World world = (actor instanceof Player) ? ((Player)actor).getWorldForEditing() : this.getWorldOverride();
        if (world == null) {
            throw new MissingWorldException();
        }
        this.loadSessionHistoryFromDisk(actor.getUniqueId(), world);
        if (this.getHistoryNegativeIndex() < this.history.size()) {
            final ChangeSet changeSet = this.getChangeSet(this.history.get(this.getHistoryIndex()));
            EditSessionBuilder builder = WorldEdit.getInstance().newEditSessionBuilder().world(world).checkMemory(false).changeSetNull().fastMode(false).limitUnprocessed(actor).actor(actor);
            if (actor instanceof final Player player) {
                builder = builder.blockBag(this.getBlockBag(player));
            }
            if (!actor.getLimit().RESTRICT_HISTORY_TO_REGIONS) {
                builder = builder.allowedRegionsEverywhere();
            }
            try (final EditSession newEditSession = builder.build()) {
                newEditSession.setBlocks(changeSet, ChangeSetExecutor.Type.UNDO);
                this.setDirty();
                final Integer historyNegativeIndex = this.historyNegativeIndex;
                ++this.historyNegativeIndex;
                return newEditSession;
            }
        }
        final int size = this.history.size();
        if (this.getHistoryNegativeIndex() != size) {
            this.historyNegativeIndex = this.history.size();
            this.setDirty();
        }
        return null;
    }
    
    public EditSession redo(@Nullable final BlockBag newBlockBag, final Actor actor) {
        Preconditions.checkNotNull((Object)actor);
        final World world = (actor instanceof Player) ? ((Player)actor).getWorldForEditing() : this.getWorldOverride();
        if (world == null) {
            throw new MissingWorldException();
        }
        this.loadSessionHistoryFromDisk(actor.getUniqueId(), world);
        if (this.getHistoryNegativeIndex() > 0) {
            this.setDirty();
            final Integer historyNegativeIndex = this.historyNegativeIndex;
            --this.historyNegativeIndex;
            final ChangeSet changeSet = this.getChangeSet(this.history.get(this.getHistoryIndex()));
            EditSessionBuilder builder = WorldEdit.getInstance().newEditSessionBuilder().world(world).checkMemory(false).changeSetNull().fastMode(false).limitUnprocessed(actor).actor(actor);
            if (actor instanceof final Player player) {
                builder = builder.blockBag(this.getBlockBag(player));
            }
            if (!actor.getLimit().RESTRICT_HISTORY_TO_REGIONS) {
                builder = builder.allowedRegionsEverywhere();
            }
            try (final EditSession newEditSession = builder.build()) {
                newEditSession.setBlocks(changeSet, ChangeSetExecutor.Type.REDO);
                return newEditSession;
            }
        }
        return null;
    }
    
    public boolean hasWorldOverride() {
        return this.worldOverride != null;
    }
    
    @Nullable
    public World getWorldOverride() {
        return this.worldOverride;
    }
    
    public void setWorldOverride(@Nullable final World worldOverride) {
        this.worldOverride = worldOverride;
    }
    
    public boolean isTickingWatchdog() {
        return this.tickingWatchdog;
    }
    
    public void setTickingWatchdog(final boolean tickingWatchdog) {
        this.tickingWatchdog = tickingWatchdog;
    }
    
    public boolean isTracingActions() {
        return this.tracingActions;
    }
    
    public void setTracingActions(final boolean tracingActions) {
        this.tracingActions = tracingActions;
    }
    
    public RegionSelectorType getDefaultRegionSelector() {
        return this.defaultSelector;
    }
    
    public void setDefaultRegionSelector(final RegionSelectorType defaultSelector) {
        Preconditions.checkNotNull((Object)defaultSelector);
        this.defaultSelector = defaultSelector;
        this.setDirty();
    }
    
    public RegionSelector getRegionSelector(final World world) {
        Preconditions.checkNotNull((Object)world);
        if (this.selector.getWorld() == null || !this.selector.getWorld().equals(world)) {
            this.selector.setWorld(world);
            this.selector.clear();
            if (this.hasWorldOverride() && !world.equals(this.getWorldOverride())) {
                this.setWorldOverride(null);
            }
        }
        return this.selector;
    }
    
    public void setRegionSelector(final World world, final RegionSelector selector) {
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)selector);
        selector.setWorld(world);
        this.selector = selector;
        if (this.hasWorldOverride() && !world.equals(this.getWorldOverride())) {
            this.setWorldOverride(null);
        }
    }
    
    public boolean isSelectionDefined(final World world) {
        Preconditions.checkNotNull((Object)world);
        return this.selector.getIncompleteRegion().getWorld() != null && this.selector.getIncompleteRegion().getWorld().equals(world) && this.selector.isDefined();
    }
    
    public Region getSelection() throws IncompleteRegionException {
        return this.getSelection(this.getSelectionWorld());
    }
    
    public Region getSelection(@Nullable final World world) throws IncompleteRegionException {
        if (world == null || this.selector.getIncompleteRegion().getWorld() == null || !this.selector.getIncompleteRegion().getWorld().equals(world)) {
            throw new IncompleteRegionException() {
                @Override
                public synchronized Throwable fillInStackTrace() {
                    return this;
                }
            };
        }
        return this.selector.getRegion();
    }
    
    @Nullable
    public World getSelectionWorld() {
        final World world = this.selector.getIncompleteRegion().getWorld();
        if (world instanceof final WorldWrapper worldWrapper) {
            return worldWrapper.getParent();
        }
        return world;
    }
    
    public ClipboardHolder getClipboard() throws EmptyClipboardException {
        synchronized (this.clipboardLock) {
            if (this.clipboard == null) {
                throw new EmptyClipboardException();
            }
            return this.clipboard;
        }
    }
    
    @Nullable
    public ClipboardHolder getExistingClipboard() {
        synchronized (this.clipboardLock) {
            if (this.clipboard == null) {
                return null;
            }
            return this.clipboard;
        }
    }
    
    public void addClipboard(@Nonnull final MultiClipboardHolder toAppend) {
        Preconditions.checkNotNull((Object)toAppend);
        final ClipboardHolder existing = this.getExistingClipboard();
        MultiClipboardHolder multi;
        if (existing instanceof final MultiClipboardHolder multiClipboardHolder) {
            multi = multiClipboardHolder;
            for (final ClipboardHolder holder : toAppend.getHolders()) {
                multi.add(holder);
            }
        }
        else {
            multi = toAppend;
            if (existing != null) {
                multi.add(existing);
            }
        }
        this.setClipboard(multi);
    }
    
    public void flushClipboard() {
        synchronized (this.clipboardLock) {
            if (this.clipboard != null) {
                try {
                    this.clipboard.flush();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    public void setClipboard(@Nullable final ClipboardHolder clipboard) {
        synchronized (this.clipboardLock) {
            if (this.clipboard == clipboard) {
                return;
            }
            if (this.clipboard != null && (clipboard == null || !clipboard.contains(this.clipboard.getClipboard()))) {
                this.clipboard.close();
            }
            this.clipboard = clipboard;
        }
    }
    
    @Deprecated
    public boolean isToolControlEnabled() {
        return true;
    }
    
    @Deprecated
    public void setToolControl(final boolean toolControl) {
    }
    
    public int getBlockChangeLimit() {
        return this.maxBlocksChanged;
    }
    
    public void setBlockChangeLimit(final int maxBlocksChanged) {
        this.maxBlocksChanged = maxBlocksChanged;
    }
    
    public int getTimeout() {
        return this.maxTimeoutTime;
    }
    
    public void setTimeout(final int timeout) {
        this.maxTimeoutTime = timeout;
    }
    
    public boolean hasSuperPickAxe() {
        return this.superPickaxe;
    }
    
    public void enableSuperPickAxe() {
        this.superPickaxe = true;
    }
    
    public void disableSuperPickAxe() {
        this.superPickaxe = false;
    }
    
    public boolean toggleSuperPickAxe() {
        return this.superPickaxe = !this.superPickaxe;
    }
    
    public BlockVector3 getPlacementPosition(final Actor actor) throws IncompleteRegionException {
        Preconditions.checkNotNull((Object)actor);
        if (this.placeAtPos1) {
            return this.selector.getPrimaryPosition();
        }
        if (actor instanceof final Locatable locatable) {
            return locatable.getBlockLocation().toVector().toBlockPoint();
        }
        throw new IncompleteRegionException();
    }
    
    public void setPlaceAtPos1(final boolean placeAtPos1) {
        this.placeAtPos1 = placeAtPos1;
    }
    
    public boolean isPlaceAtPos1() {
        return this.placeAtPos1;
    }
    
    public boolean togglePlacementPosition() {
        return this.placeAtPos1 = !this.placeAtPos1;
    }
    
    @Nullable
    public BlockBag getBlockBag(final Player player) {
        Preconditions.checkNotNull((Object)player);
        if (!this.useInventory && player.getLimit().INVENTORY_MODE == 0) {
            return null;
        }
        return player.getInventoryBlockBag();
    }
    
    @Nullable
    public Snapshot getSnapshot() {
        return this.snapshot;
    }
    
    public void setSnapshot(@Nullable final Snapshot snapshot) {
        this.snapshot = snapshot;
    }
    
    @Nullable
    public com.sk89q.worldedit.world.snapshot.experimental.Snapshot getSnapshotExperimental() {
        return this.snapshotExperimental;
    }
    
    public void setSnapshotExperimental(@Nullable final com.sk89q.worldedit.world.snapshot.experimental.Snapshot snapshotExperimental) {
        this.snapshotExperimental = snapshotExperimental;
    }
    
    public BlockTool getSuperPickaxe() {
        return this.pickaxeMode;
    }
    
    public void setSuperPickaxe(final BlockTool tool) {
        Preconditions.checkNotNull((Object)tool);
        this.pickaxeMode = tool;
    }
    
    @Nullable
    @Deprecated
    public Tool getTool(final ItemType item, final Player player) {
        final Tool tool;
        synchronized (this.tools) {
            tool = this.tools.get(item.getInternalId());
        }
        if (tool == SelectionWand.INSTANCE && !SelectionWand.INSTANCE.canUse(player)) {
            this.tools.remove(this.wandItem.getInternalId());
            this.loadDefaults(player, true);
            return null;
        }
        return tool;
    }
    
    @Nullable
    @Deprecated
    public Tool getTool(final ItemType item) {
        synchronized (this.tools) {
            return this.tools.get(item.getInternalId());
        }
    }
    
    @Nullable
    public Tool getTool(final Player player) {
        this.loadDefaults(player, false);
        if (!Settings.settings().EXPERIMENTAL.PERSISTENT_BRUSHES && this.tools.isEmpty()) {
            return null;
        }
        final BaseItem item = player.getItemInHand(HandSide.MAIN_HAND);
        return this.getTool(item, player);
    }
    
    public Tool getTool(final BaseItem item, final Player player) {
        this.loadDefaults(player, false);
        if (Settings.settings().EXPERIMENTAL.PERSISTENT_BRUSHES && item.getNativeItem() != null) {
            final BrushTool tool = BrushCache.getTool(player, this, item);
            if (tool != null) {
                return tool;
            }
        }
        return this.getTool(item.getType(), player);
    }
    
    public void loadDefaults(final Actor actor, final boolean force) {
        if (this.loadDefaults || force) {
            this.loadDefaults = false;
            final LocalConfiguration config = WorldEdit.getInstance().getConfiguration();
            if (this.wandItem == null) {
                this.wandItem = ItemTypes.parse(config.wandItem);
            }
            if (this.navWandItem == null) {
                this.navWandItem = ItemTypes.parse(config.navigationWand);
            }
            synchronized (this.tools) {
                if (this.tools.get(this.navWandItem.getInternalId()) == null && NavigationWand.INSTANCE.canUse(actor)) {
                    this.tools.put(this.navWandItem.getInternalId(), NavigationWand.INSTANCE);
                }
                if (this.tools.get(this.wandItem.getInternalId()) == null && SelectionWand.INSTANCE.canUse(actor)) {
                    this.tools.put(this.wandItem.getInternalId(), SelectionWand.INSTANCE);
                }
            }
        }
    }
    
    @Deprecated
    public BrushTool getBrushTool(final ItemType item) throws InvalidToolBindException {
        return this.getBrushTool(item.getDefaultState(), null, true);
    }
    
    public BrushTool getBrushTool(final Player player) throws InvalidToolBindException {
        return this.getBrushTool(player, true);
    }
    
    public BrushTool getBrushTool(final Player player, final boolean create) throws InvalidToolBindException {
        final BaseItem item = player.getItemInHand(HandSide.MAIN_HAND);
        return this.getBrushTool(item, player, create);
    }
    
    public BrushTool getBrushTool(final BaseItem item, final Player player, final boolean create) throws InvalidToolBindException {
        if (item.getType().hasBlockType()) {
            throw new InvalidToolBindException(item.getType(), Caption.of("worldedit.error.blocks-cant-be-used", new Object[0]));
        }
        Tool tool = this.getTool(item, player);
        if (!(tool instanceof BrushTool)) {
            if (!create) {
                return null;
            }
            tool = new BrushTool();
            this.setTool(item, tool, player);
        }
        return (BrushTool)tool;
    }
    
    @Nullable
    public BrushTool getBrush(final ItemType item) {
        final Tool tool2 = this.getTool(item);
        BrushTool brushTool;
        if (tool2 instanceof final BrushTool brushTool2) {
            final BrushTool tool = brushTool = brushTool2;
        }
        else {
            brushTool = null;
        }
        return brushTool;
    }
    
    public void setTool(final ItemType item, @Nullable final Tool tool) throws InvalidToolBindException {
        if (item.hasBlockType()) {
            throw new InvalidToolBindException(item, Caption.of("worldedit.error.blocks-cant-be-used", new Object[0]));
        }
        if (tool instanceof SelectionWand) {
            this.changeTool(this.wandItem, this.wandItem = item, tool);
            this.setDirty();
            return;
        }
        if (tool instanceof NavigationWand) {
            this.changeTool(this.navWandItem, this.navWandItem = item, tool);
            this.setDirty();
            return;
        }
        this.setTool(item.getDefaultState(), tool, null);
    }
    
    public void setTool(final Player player, @Nullable final Tool tool) throws InvalidToolBindException {
        final BaseItemStack item = player.getItemInHand(HandSide.MAIN_HAND);
        this.setTool(item, tool, player);
    }
    
    private void changeTool(final ItemType oldType, final ItemType newType, final Tool newTool) {
        if (oldType != null) {
            synchronized (this.tools) {
                this.tools.remove(oldType.getInternalId());
            }
        }
        synchronized (this.tools) {
            if (newTool == null) {
                this.tools.remove(newType.getInternalId());
            }
            else {
                this.tools.put(newType.getInternalId(), newTool);
            }
        }
    }
    
    public void setTool(final BaseItem item, @Nullable final Tool tool, final Player player) throws InvalidToolBindException {
        final ItemType type = item.getType();
        if (type.hasBlockType() && type.getBlockType().getMaterial().isAir()) {
            throw new InvalidToolBindException(type, Caption.of("worldedit.error.blocks-cant-be-used", new Object[0]));
        }
        if (tool instanceof SelectionWand) {
            this.changeTool(this.wandItem, this.wandItem = item.getType(), tool);
            this.setDirty();
            return;
        }
        if (tool instanceof NavigationWand) {
            this.changeTool(this.navWandItem, this.navWandItem = item.getType(), tool);
            this.setDirty();
            return;
        }
        if (player != null && (tool instanceof BrushTool || tool == null) && Settings.settings().EXPERIMENTAL.PERSISTENT_BRUSHES && item.getNativeItem() != null) {
            final Tool previous = BrushCache.getCachedTool(item);
            BrushCache.setTool(item, (BrushTool)tool);
            if (tool != null) {
                ((BrushTool)tool).setHolder(item);
            }
            else {
                synchronized (this.tools) {
                    this.tools.remove(type.getInternalId());
                }
            }
        }
        else {
            synchronized (this.tools) {
                final Tool previous = this.tools.get(type.getInternalId());
                if (tool != null) {
                    this.tools.put(type.getInternalId(), tool);
                }
                else {
                    this.tools.remove(type.getInternalId());
                }
            }
        }
    }
    
    public boolean isUsingInventory() {
        return this.useInventory;
    }
    
    public void setUseInventory(final boolean useInventory) {
        this.useInventory = useInventory;
    }
    
    @Nullable
    public String getLastScript() {
        return this.lastScript;
    }
    
    public void setLastScript(@Nullable final String lastScript) {
        this.lastScript = lastScript;
        this.setDirty();
    }
    
    public void tellVersion(final Actor actor) {
        if (this.hasBeenToldVersion) {
            return;
        }
        this.hasBeenToldVersion = true;
        actor.sendAnnouncements();
    }
    
    public boolean shouldUseServerCUI() {
        return this.useServerCUI;
    }
    
    public void setUseServerCUI(final boolean useServerCUI) {
        this.useServerCUI = useServerCUI;
        this.setDirty();
    }
    
    public void updateServerCUI(final Actor actor) {
        if (!actor.isPlayer()) {
            return;
        }
        if (!this.config.serverSideCUI) {
            return;
        }
        final Player player = (Player)actor;
        if (!this.useServerCUI || this.hasCUISupport) {
            if (this.cuiTemporaryBlock != null) {
                player.sendFakeBlock(this.cuiTemporaryBlock, (BlockStateHolder)null);
                this.cuiTemporaryBlock = null;
            }
            return;
        }
        final BaseBlock block = ServerCUIHandler.createStructureBlock(player);
        if (block != null) {
            final CompoundBinaryTag tags = Objects.requireNonNull(block.getNbt(), "createStructureBlock should return nbt");
            final BlockVector3 tempCuiTemporaryBlock = BlockVector3.at(tags.getInt("x"), tags.getInt("y"), tags.getInt("z"));
            if (this.cuiTemporaryBlock != null && !tempCuiTemporaryBlock.equals(this.cuiTemporaryBlock)) {
                player.sendFakeBlock(this.cuiTemporaryBlock, (BlockStateHolder)null);
            }
            player.sendFakeBlock(this.cuiTemporaryBlock = tempCuiTemporaryBlock, block);
        }
        else if (this.cuiTemporaryBlock != null) {
            player.sendFakeBlock(this.cuiTemporaryBlock, (BlockStateHolder)null);
            this.cuiTemporaryBlock = null;
        }
    }
    
    public void dispatchCUIEvent(final Actor actor, final CUIEvent event) {
        Preconditions.checkNotNull((Object)actor);
        Preconditions.checkNotNull((Object)event);
        if (this.hasCUISupport) {
            actor.dispatchCUIEvent(event);
        }
        else if (this.useServerCUI) {
            this.updateServerCUI(actor);
        }
    }
    
    public void dispatchCUISetup(final Actor actor) {
        if (this.selector != null) {
            this.dispatchCUISelection(actor);
        }
    }
    
    public void dispatchCUISelection(final Actor actor) {
        Preconditions.checkNotNull((Object)actor);
        if (!this.hasCUISupport && this.useServerCUI) {
            this.updateServerCUI(actor);
            return;
        }
        if (this.selector instanceof final CUIRegion tempSel) {
            if (tempSel.getProtocolVersion() > this.cuiVersion) {
                actor.dispatchCUIEvent(new SelectionShapeEvent(tempSel.getLegacyTypeID()));
                tempSel.describeLegacyCUI(this, actor);
            }
            else {
                actor.dispatchCUIEvent(new SelectionShapeEvent(tempSel.getTypeID()));
                tempSel.describeCUI(this, actor);
            }
        }
    }
    
    public void describeCUI(final Actor actor) {
        Preconditions.checkNotNull((Object)actor);
        if (!this.hasCUISupport) {
            return;
        }
        if (this.selector instanceof final CUIRegion tempSel) {
            if (tempSel.getProtocolVersion() > this.cuiVersion) {
                tempSel.describeLegacyCUI(this, actor);
            }
            else {
                tempSel.describeCUI(this, actor);
            }
        }
    }
    
    public void handleCUIInitializationMessage(final String text, final Actor actor) {
        Preconditions.checkNotNull((Object)text);
        if (this.hasCUISupport) {
            this.dispatchCUISelection(actor);
            return;
        }
        if (this.failedCuiAttempts > 3) {
            return;
        }
        final String[] split = text.split("\\|", 2);
        if (split.length > 1 && split[0].equalsIgnoreCase("v")) {
            if (split[1].length() > 4) {
                ++this.failedCuiAttempts;
                return;
            }
            int version;
            try {
                version = Integer.parseInt(split[1]);
            }
            catch (final NumberFormatException e) {
                WorldEdit.logger.warn("Error while reading CUI init message: " + e.getMessage());
                ++this.failedCuiAttempts;
                return;
            }
            this.setCUISupport(true);
            this.setCUIVersion(version);
            this.dispatchCUISelection(actor);
        }
    }
    
    public boolean hasCUISupport() {
        return this.hasCUISupport;
    }
    
    public void setCUISupport(final boolean support) {
        this.hasCUISupport = support;
    }
    
    public int getCUIVersion() {
        return this.cuiVersion;
    }
    
    public void setCUIVersion(final int cuiVersion) {
        if (cuiVersion < 0) {
            throw new IllegalArgumentException("CUI protocol version must be non-negative, but '" + cuiVersion + "' was received.");
        }
        this.cuiVersion = cuiVersion;
    }
    
    @Nullable
    public Calendar detectDate(final String input) {
        Preconditions.checkNotNull((Object)input);
        final TimeZone tz = TimeZone.getTimeZone(this.getTimeZone());
        Time.setTimeZone(tz);
        final Options opt = new Options();
        opt.setNow(Calendar.getInstance(tz));
        final Span date = Chronic.parse(input, opt);
        if (date == null) {
            return null;
        }
        return date.getBeginCalendar();
    }
    
    public EditSession createEditSession(final Actor actor) {
        return this.createEditSession(actor, null);
    }
    
    public EditSession createEditSession(final Actor actor, final String command) {
        Preconditions.checkNotNull((Object)actor);
        World world = null;
        if (this.hasWorldOverride()) {
            world = this.getWorldOverride();
        }
        else if (actor instanceof Locatable && ((Locatable)actor).getExtent() instanceof World) {
            world = (World)((Locatable)actor).getExtent();
        }
        final EditSessionBuilder builder = WorldEdit.getInstance().newEditSessionBuilder().world(world);
        if (actor.isPlayer() && actor instanceof Player) {
            final BlockBag blockBag = this.getBlockBag((Player)actor);
            builder.actor(actor);
            builder.blockBag(blockBag);
        }
        builder.command(command);
        builder.fastMode(!this.sideEffectSet.doesApplyAny());
        final EditSession editSession = builder.build();
        if (this.mask != null) {
            editSession.setMask(this.mask);
        }
        if (this.sourceMask != null) {
            editSession.setSourceMask(this.sourceMask);
        }
        if (this.transform != null) {
            editSession.addTransform(this.transform);
        }
        editSession.setTickingWatchdog(this.tickingWatchdog);
        return editSession;
    }
    
    private void prepareEditingExtents(final EditSession editSession, final Actor actor) {
        editSession.setSideEffectApplier(this.sideEffectSet);
        editSession.setReorderMode(this.reorderMode);
        if (editSession.getSurvivalExtent() != null) {
            editSession.getSurvivalExtent().setStripNbt(!actor.hasPermission("worldedit.setnbt"));
        }
        editSession.setTickingWatchdog(this.tickingWatchdog);
    }
    
    public SideEffectSet getSideEffectSet() {
        return this.sideEffectSet;
    }
    
    public void setSideEffectSet(final SideEffectSet sideEffectSet) {
        this.sideEffectSet = sideEffectSet;
    }
    
    @Deprecated
    public boolean hasFastMode() {
        return !this.sideEffectSet.doesApplyAny();
    }
    
    @Deprecated
    public void setFastMode(final boolean fastMode) {
        this.sideEffectSet = (fastMode ? SideEffectSet.none() : SideEffectSet.defaults());
    }
    
    public EditSession.ReorderMode getReorderMode() {
        return EditSession.ReorderMode.FAST;
    }
    
    public void setReorderMode(final EditSession.ReorderMode reorderMode) {
    }
    
    public Mask getMask() {
        return this.mask;
    }
    
    public Mask getSourceMask() {
        return this.sourceMask;
    }
    
    public void setMask(final Mask mask) {
        this.mask = mask;
    }
    
    public void setSourceMask(final Mask mask) {
        this.sourceMask = mask;
    }
    
    public synchronized void setTextureUtil(final TextureUtil texture) {
        this.texture = texture;
    }
    
    @Override
    public TextureUtil getTextureUtil() {
        TextureUtil tmp = this.texture;
        if (tmp == null) {
            synchronized (this) {
                tmp = Fawe.instance().getCachedTextureUtil(true, 0, 100);
                this.texture = tmp;
            }
        }
        return tmp;
    }
    
    public String getWandItem() {
        return this.wandItem.getId();
    }
    
    public String getNavWandItem() {
        return this.navWandItem.getId();
    }
    
    public List<Countable<BlockState>> getLastDistribution() {
        return (this.lastDistribution == null) ? null : Collections.unmodifiableList((List<? extends Countable<BlockState>>)this.lastDistribution);
    }
    
    public void setLastDistribution(final List<Countable<BlockState>> dist) {
        this.lastDistribution = dist;
    }
    
    public ResettableExtent getTransform() {
        return this.transform;
    }
    
    public void setTransform(final ResettableExtent transform) {
        this.transform = transform;
    }
    
    public void onIdle() {
        this.cuiVersion = -1;
        this.hasCUISupport = false;
        this.failedCuiAttempts = 0;
    }
    
    static {
        LocalSession.MAX_HISTORY_SIZE = 15;
    }
}
