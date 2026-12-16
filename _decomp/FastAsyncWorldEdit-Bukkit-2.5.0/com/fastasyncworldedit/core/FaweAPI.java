// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.Map;
import com.fastasyncworldedit.core.extent.processor.lighting.Relighter;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.queue.implementation.ParallelQueueExtent;
import com.fastasyncworldedit.core.extent.processor.lighting.RelightMode;
import javax.annotation.Nullable;
import com.fastasyncworldedit.core.history.changeset.SimpleChangeSetSummary;
import com.sk89q.worldedit.extent.Extent;
import com.google.common.collect.Sets;
import com.fastasyncworldedit.core.regions.RegionWrapper;
import java.util.ArrayList;
import com.fastasyncworldedit.core.util.MainUtil;
import com.sk89q.worldedit.util.Location;
import java.util.UUID;
import java.util.Locale;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.history.DiskStorageHistory;
import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.core.util.MemUtil;
import java.util.Collection;
import java.util.HashSet;
import com.fastasyncworldedit.core.util.WEManager;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import java.util.Set;
import java.io.IOException;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import java.io.File;
import java.net.URL;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.util.Iterator;
import java.util.List;
import com.sk89q.worldedit.extension.platform.Platform;
import com.fastasyncworldedit.core.wrappers.WorldWrapper;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.sk89q.worldedit.world.World;
import com.fastasyncworldedit.core.util.TaskManager;
import org.apache.logging.log4j.Logger;

public class FaweAPI
{
    private static final Logger LOGGER;
    
    public static TaskManager getTaskManager() {
        return TaskManager.taskManager();
    }
    
    public static IQueueExtent<IQueueChunk> createQueue(final World world, final boolean autoQueue) {
        final IQueueExtent<IQueueChunk> queue = Fawe.instance().getQueueHandler().getQueue(world);
        if (!autoQueue) {
            queue.disableQueue();
        }
        return queue;
    }
    
    public static World getWorld(final String worldName) {
        final Platform platform = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING);
        final List<? extends World> worlds = platform.getWorlds();
        for (final World current : worlds) {
            if (current.getName().equals(worldName)) {
                return WorldWrapper.wrap(current);
            }
        }
        return null;
    }
    
    public static URL upload(final Clipboard clipboard, final ClipboardFormat format) {
        return format.upload(clipboard);
    }
    
    public static Clipboard load(final File file) throws IOException {
        return ClipboardFormats.findByFile(file).load(file);
    }
    
    public static Set<FaweMaskManager> getMaskManagers() {
        return new HashSet<FaweMaskManager>(WEManager.weManager().getManagers());
    }
    
    public static boolean isMemoryLimited() {
        return MemUtil.isMemoryLimited();
    }
    
    public static Region[] getRegions(final Player player) {
        return WEManager.weManager().getMask(player);
    }
    
    public static Region[] getRegions(final Player player, final FaweMaskManager.MaskType type, final boolean isWhiteList) {
        return WEManager.weManager().getMask(player, type, isWhiteList);
    }
    
    public static void cancelEdit(final AbstractDelegateExtent extent, final Component reason) {
        try {
            WEManager.weManager().cancelEdit(extent, new FaweException(reason));
        }
        catch (final WorldEditException ex) {}
    }
    
    public static void addMaskManager(final FaweMaskManager maskMan) {
        WEManager.weManager().addManager(maskMan);
    }
    
    public static DiskStorageHistory getChangeSetFromFile(final File file) {
        if (!file.exists() || file.isDirectory()) {
            throw new IllegalArgumentException("Not a file!");
        }
        if (Settings.settings().HISTORY.USE_DISK) {
            throw new IllegalArgumentException("History on disk not enabled!");
        }
        if (!file.getName().toLowerCase(Locale.ROOT).endsWith(".bd")) {
            throw new IllegalArgumentException("Not a BD file!");
        }
        final String[] path = file.getPath().split((File.separatorChar == '\\') ? "\\\\" : File.separator);
        if (path.length < 3) {
            throw new IllegalArgumentException("Not in history directory!");
        }
        final String worldName = path[path.length - 3];
        final String uuidString = path[path.length - 2];
        final World world = getWorld(worldName);
        if (world == null) {
            throw new IllegalArgumentException("Corresponding world does not exist: " + worldName);
        }
        UUID uuid;
        try {
            uuid = UUID.fromString(uuidString);
        }
        catch (final IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID from file path: " + uuidString);
        }
        return new DiskStorageHistory(world, uuid, Integer.parseInt(file.getName().split("\\.")[0]));
    }
    
    public static List<DiskStorageHistory> getBDFiles(final Location origin, final UUID user, final int radius, final long timediff, final boolean shallow) {
        final Extent extent = origin.getExtent();
        if (!(extent instanceof World)) {
            throw new IllegalArgumentException("Origin is not a valid world");
        }
        final World world = (World)extent;
        final File history = MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.HISTORY + File.separator + world.getName());
        if (!history.exists()) {
            return new ArrayList<DiskStorageHistory>();
        }
        final long now = System.currentTimeMillis();
        final ArrayList<File> files = new ArrayList<File>();
        for (final File userFile : history.listFiles()) {
            Label_0276: {
                if (userFile.isDirectory()) {
                    UUID userUUID;
                    try {
                        userUUID = UUID.fromString(userFile.getName());
                    }
                    catch (final IllegalArgumentException e) {
                        break Label_0276;
                    }
                    if (user == null || userUUID.equals(user)) {
                        final ArrayList<Integer> ids = new ArrayList<Integer>();
                        for (final File file : userFile.listFiles()) {
                            if (file.getName().endsWith(".bd") && (timediff >= 2147483647L || now - file.lastModified() <= timediff)) {
                                files.add(file);
                                if (files.size() > 2048) {
                                    return null;
                                }
                            }
                        }
                    }
                }
            }
        }
        files.sort((a, b) -> {
            final String aName = a.getName();
            final String bName = b.getName();
            final int aI = Integer.parseInt(aName.substring(0, aName.length() - 3));
            final int bI = Integer.parseInt(bName.substring(0, bName.length() - 3));
            final long value = aI - bI;
            return (value == 0L) ? 0 : ((value < 0L) ? -1 : 1);
        });
        final RegionWrapper bounds = new RegionWrapper(origin.getBlockX() - radius, origin.getBlockX() + radius, extent.getMinY(), extent.getMaxY(), origin.getBlockZ() - radius, origin.getBlockZ() + radius);
        final RegionWrapper boundsPlus = new RegionWrapper(bounds.minX - 64, bounds.maxX + 512, bounds.minY, bounds.maxY, bounds.minZ - 64, bounds.maxZ + 512);
        final HashSet<RegionWrapper> regionSet = Sets.newHashSet((Object[])new RegionWrapper[] { bounds });
        final ArrayList<DiskStorageHistory> result = new ArrayList<DiskStorageHistory>();
        for (final File file2 : files) {
            final UUID uuid = UUID.fromString(file2.getParentFile().getName());
            final DiskStorageHistory dsh = new DiskStorageHistory(world, uuid, Integer.parseInt(file2.getName().split("\\.")[0]));
            final SimpleChangeSetSummary summary = dsh.summarize(boundsPlus, shallow);
            final RegionWrapper region = new RegionWrapper(summary.minX, summary.maxX, extent.getMinY(), extent.getMaxY(), summary.minZ, summary.maxZ);
            boolean encompassed = false;
            boolean isIn = false;
            for (final RegionWrapper allowed : regionSet) {
                isIn = (isIn || allowed.intersects(region));
                if (encompassed = (allowed.isIn(region.minX, region.maxX) && allowed.isIn(region.minZ, region.maxZ))) {
                    break;
                }
            }
            if (isIn) {
                result.add(0, dsh);
                if (!encompassed) {
                    regionSet.add(region);
                }
                if (shallow && result.size() > 64) {
                    return result;
                }
                continue;
            }
        }
        return result;
    }
    
    public static DiskStorageHistory getChangeSetFromDisk(final World world, final UUID uuid, final int index) {
        return new DiskStorageHistory(world, uuid, index);
    }
    
    public static int fixLighting(final World world, final Region selection, @Nullable IQueueExtent<IQueueChunk> queue, final RelightMode mode) {
        final BlockVector3 bot = selection.getMinimumPoint();
        final BlockVector3 top = selection.getMaximumPoint();
        final int minX = bot.getBlockX() >> 4;
        final int minZ = bot.getBlockZ() >> 4;
        final int maxX = top.getBlockX() >> 4;
        final int maxZ = top.getBlockZ() >> 4;
        int count = 0;
        if (queue == null) {
            final World unwrapped = WorldWrapper.unwrap(world);
            if (unwrapped instanceof final IQueueExtent queueExtent) {
                queue = queueExtent;
            }
            else if (Settings.settings().QUEUE.PARALLEL_THREADS > 1) {
                final ParallelQueueExtent parallel = new ParallelQueueExtent(Fawe.instance().getQueueHandler(), world, true);
                queue = parallel.getExtent();
            }
            else {
                queue = Fawe.instance().getQueueHandler().getQueue(world);
            }
        }
        try (final Relighter relighter = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).getRelighterFactory().createRelighter(mode, world, queue)) {
            for (int x = minX; x <= maxX; ++x) {
                for (int z = minZ; z <= maxZ; ++z) {
                    relighter.addChunk(x, z, null, 65535);
                    ++count;
                }
            }
            if (mode != RelightMode.NONE) {
                if (Settings.settings().LIGHTING.REMOVE_FIRST) {
                    relighter.removeAndRelight(true);
                }
                else {
                    relighter.fixSkyLighting();
                    relighter.fixBlockLighting();
                }
            }
            else {
                relighter.removeLighting();
            }
        }
        catch (final Exception e) {
            FaweAPI.LOGGER.error("Error occurred on fix lighting", (Throwable)e);
        }
        return count;
    }
    
    public static void addMemoryLimitedTask(final Runnable run) {
        MemUtil.addMemoryLimitedTask(run);
    }
    
    public static void addMemoryPlentifulTask(final Runnable run) {
        MemUtil.addMemoryPlentifulTask(run);
    }
    
    public static Map<String, String> getTranslations(final Locale locale) {
        return WorldEdit.getInstance().getTranslationManager().getTranslationMap(locale);
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
