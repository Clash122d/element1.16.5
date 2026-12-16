// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.util.formatting.component.TextUtils;
import com.sk89q.worldedit.world.registry.LegacyMapper;
import java.io.IOException;
import com.sk89q.worldedit.world.snapshot.experimental.fs.FileSystemSnapshotDatabase;
import com.sk89q.worldedit.util.io.file.ArchiveNioSupports;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.io.File;
import java.util.Iterator;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.NullExtent;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.function.mask.BlockMaskBuilder;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import java.util.List;
import java.util.function.Function;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.function.Predicate;
import java.util.Objects;
import com.google.common.collect.Lists;
import java.util.HashSet;
import java.util.Locale;
import com.sk89q.worldedit.world.snapshot.experimental.SnapshotDatabase;
import com.sk89q.worldedit.world.snapshot.SnapshotRepository;
import com.sk89q.worldedit.function.mask.BlockMask;
import java.util.Set;
import org.apache.logging.log4j.Logger;

public abstract class LocalConfiguration
{
    private static final Logger LOGGER;
    public boolean profile;
    public boolean traceUnflushedSessions;
    public Set<String> disallowedBlocks;
    protected BlockMask disallowedBlocksMask;
    public int defaultChangeLimit;
    public int maxChangeLimit;
    public int defaultVerticalHeight;
    public int defaultMaxPolygonalPoints;
    public int maxPolygonalPoints;
    public int defaultMaxPolyhedronPoints;
    public int maxPolyhedronPoints;
    public String shellSaveType;
    public boolean snapshotsConfigured;
    public SnapshotRepository snapshotRepo;
    public SnapshotDatabase snapshotDatabase;
    public int maxRadius;
    public int maxSuperPickaxeSize;
    public int maxBrushRadius;
    public boolean logCommands;
    public String logFile;
    public String logFormat;
    public boolean registerHelp;
    public String wandItem;
    public boolean superPickaxeDrop;
    public boolean superPickaxeManyDrop;
    public boolean useInventory;
    public boolean useInventoryOverride;
    public boolean useInventoryCreativeOverride;
    public boolean navigationUseGlass;
    public String navigationWand;
    public int navigationWandMaxDistance;
    public int scriptTimeout;
    public int calculationTimeout;
    public int maxCalculationTimeout;
    public Set<String> allowedDataCycleBlocks;
    public String saveDir;
    public String scriptsDir;
    public boolean showHelpInfo;
    public int butcherDefaultRadius;
    public int butcherMaxRadius;
    public boolean allowSymlinks;
    public boolean serverSideCUI;
    public boolean extendedYLimit;
    public String defaultLocaleName;
    public Locale defaultLocale;
    
    public LocalConfiguration() {
        this.profile = false;
        this.traceUnflushedSessions = true;
        this.disallowedBlocks = new HashSet<String>();
        this.defaultChangeLimit = -1;
        this.maxChangeLimit = -1;
        this.defaultVerticalHeight = 256;
        this.defaultMaxPolygonalPoints = -1;
        this.maxPolygonalPoints = 20;
        this.defaultMaxPolyhedronPoints = -1;
        this.maxPolyhedronPoints = 20;
        this.shellSaveType = "";
        this.snapshotsConfigured = false;
        this.snapshotRepo = null;
        this.snapshotDatabase = null;
        this.maxRadius = -1;
        this.maxSuperPickaxeSize = 5;
        this.maxBrushRadius = 6;
        this.logCommands = false;
        this.logFile = "";
        this.logFormat = "[%1$tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS %4$s]: %5$s%6$s%n";
        this.registerHelp = true;
        this.wandItem = "minecraft:wooden_axe";
        this.superPickaxeDrop = true;
        this.superPickaxeManyDrop = true;
        this.useInventory = false;
        this.useInventoryOverride = false;
        this.useInventoryCreativeOverride = false;
        this.navigationUseGlass = true;
        this.navigationWand = "minecraft:compass";
        this.navigationWandMaxDistance = 50;
        this.scriptTimeout = 3000;
        this.calculationTimeout = 100;
        this.maxCalculationTimeout = 300;
        this.allowedDataCycleBlocks = new HashSet<String>();
        this.saveDir = "schematics";
        this.scriptsDir = "craftscripts";
        this.showHelpInfo = true;
        this.butcherDefaultRadius = -1;
        this.butcherMaxRadius = -1;
        this.allowSymlinks = false;
        this.serverSideCUI = true;
        this.extendedYLimit = false;
        this.defaultLocaleName = "default";
        this.defaultLocale = Locale.getDefault();
    }
    
    protected String[] getDefaultDisallowedBlocks() {
        final List<BlockType> blockTypes = Lists.newArrayList();
        return blockTypes.stream().filter(Objects::nonNull).map((Function<? super Object, ?>)BlockType::getId).toArray(String[]::new);
    }
    
    public abstract void load();
    
    public boolean checkDisallowedBlocks(final BlockStateHolder holder) {
        if (this.disallowedBlocks.isEmpty()) {
            return false;
        }
        if (this.disallowedBlocksMask == null) {
            final BlockMaskBuilder builder = new BlockMaskBuilder();
            for (final String blockRegex : this.disallowedBlocks) {
                try {
                    builder.addRegex(blockRegex);
                }
                catch (final InputParseException e) {
                    e.printStackTrace();
                }
            }
            this.disallowedBlocksMask = builder.build(new NullExtent());
        }
        return this.disallowedBlocksMask.test(holder.toImmutableState());
    }
    
    @Deprecated
    public File getWorkingDirectory() {
        return this.getWorkingDirectoryPath().toFile();
    }
    
    public Path getWorkingDirectoryPath() {
        return Paths.get(".", new String[0]);
    }
    
    public void initializeSnapshotConfiguration(final String directory, final boolean experimental) {
        this.snapshotRepo = null;
        this.snapshotDatabase = null;
        this.snapshotsConfigured = false;
        if (!directory.isEmpty()) {
            if (experimental) {
                try {
                    this.snapshotDatabase = FileSystemSnapshotDatabase.maybeCreate(Paths.get(directory, new String[0]), ArchiveNioSupports.combined());
                    this.snapshotsConfigured = true;
                }
                catch (final IOException e) {
                    LocalConfiguration.LOGGER.warn("Failed to open snapshotDatabase", (Throwable)e);
                }
            }
            else {
                this.snapshotRepo = new SnapshotRepository(directory);
                this.snapshotsConfigured = true;
            }
        }
    }
    
    public String convertLegacyItem(final String legacy) {
        String item = legacy;
        try {
            final String[] splitter = item.split(":", 2);
            int id = 0;
            byte data = 0;
            if (splitter.length == 1) {
                id = Integer.parseInt(item);
            }
            else {
                id = Integer.parseInt(splitter[0]);
                data = Byte.parseByte(splitter[1]);
            }
            item = LegacyMapper.getInstance().getItemFromLegacy(id, data).getId();
        }
        catch (final Throwable t) {}
        return item;
    }
    
    public void setDefaultLocaleName(final String localeName) {
        this.defaultLocaleName = localeName;
        if (localeName.equals("default")) {
            this.defaultLocale = Locale.getDefault();
        }
        else {
            this.defaultLocale = TextUtils.getLocaleByMinecraftTag(localeName);
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
