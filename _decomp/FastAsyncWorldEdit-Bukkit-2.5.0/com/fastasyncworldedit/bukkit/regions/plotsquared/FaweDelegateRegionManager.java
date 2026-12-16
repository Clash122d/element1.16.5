// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions.plotsquared;

import com.sk89q.worldedit.function.FlatRegionFunction;
import com.sk89q.worldedit.regions.FlatRegion;
import com.sk89q.worldedit.function.visitor.FlatRegionVisitor;
import com.sk89q.worldedit.function.biome.BiomeReplace;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.operation.ForwardExtentCopy;
import java.util.UUID;
import com.plotsquared.core.location.Location;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BlockType;
import java.io.IOException;
import com.sk89q.worldedit.extent.Extent;
import java.io.InputStream;
import java.io.FileInputStream;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import java.io.File;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockTypes;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import com.plotsquared.core.plot.Plot;
import com.plotsquared.core.generator.HybridPlotWorld;
import com.plotsquared.core.plot.PlotAreaTerrainType;
import com.plotsquared.core.plot.PlotAreaType;
import com.plotsquared.core.generator.HybridPlotManager;
import com.plotsquared.core.plot.PlotManager;
import java.util.Iterator;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.fastasyncworldedit.core.queue.IQueueChunk;
import com.fastasyncworldedit.core.queue.IQueueExtent;
import com.fastasyncworldedit.core.FaweAPI;
import com.fastasyncworldedit.core.extent.processor.lighting.RelightMode;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.Bukkit;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.regions.CuboidRegion;
import java.util.Set;
import com.plotsquared.core.plot.PlotArea;

public class FaweDelegateRegionManager
{
    public boolean setCuboids(final PlotArea area, final Set<CuboidRegion> regions, final Pattern blocks, final int minY, final int maxY, final Runnable whenDone) {
        TaskManager.taskManager().async(() -> {
            synchronized (FaweDelegateRegionManager.class) {
                final World world = BukkitAdapter.adapt(Bukkit.getWorld(area.getWorldName()));
                final EditSession session = WorldEdit.getInstance().newEditSessionBuilder().world(world).checkMemory(false).fastMode(true).limitUnlimited().changeSetNull().build();
                regions.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final CuboidRegion region = iterator.next();
                    region.setPos1(region.getPos1().withY(minY));
                    region.setPos2(region.getPos2().withY(maxY));
                    session.setBlocks((Region)region, blocks);
                }
                try {
                    session.flushQueue();
                    regions.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final CuboidRegion region2 = iterator2.next();
                        FaweAPI.fixLighting(world, region2, null, RelightMode.valueOf(Settings.settings().LIGHTING.MODE));
                    }
                }
                catch (final MaxChangedBlocksException e) {
                    e.printStackTrace();
                }
                finally {
                    if (whenDone != null) {
                        TaskManager.taskManager().task(whenDone);
                    }
                }
            }
            return;
        });
        return true;
    }
    
    public boolean notifyClear(final PlotManager manager) {
        final HybridPlotWorld hpw = ((HybridPlotManager)manager).getHybridPlotWorld();
        return hpw.getType() != PlotAreaType.AUGMENTED || hpw.getTerrain() == PlotAreaTerrainType.NONE;
    }
    
    public boolean handleClear(@Nonnull final Plot plot, @Nullable final Runnable whenDone, @Nonnull final PlotManager manager) {
        TaskManager.taskManager().async(() -> {
            synchronized (FaweDelegateRegionManager.class) {
                final HybridPlotWorld hybridPlotWorld = ((HybridPlotManager)manager).getHybridPlotWorld();
                final World world = BukkitAdapter.adapt(Bukkit.getWorld(hybridPlotWorld.getWorldName()));
                final EditSession editSession = WorldEdit.getInstance().newEditSessionBuilder().world(world).checkMemory(false).fastMode(true).limitUnlimited().changeSetNull().build();
                if (!hybridPlotWorld.PLOT_SCHEMATIC || !com.plotsquared.core.configuration.Settings.Schematics.PASTE_ON_TOP) {
                    final BlockType air = BlockTypes.AIR;
                    BlockType bedrock;
                    if (hybridPlotWorld.PLOT_BEDROCK) {
                        bedrock = BlockTypes.BEDROCK;
                    }
                    else {
                        bedrock = air;
                    }
                    final Pattern filling = hybridPlotWorld.MAIN_BLOCK.toPattern();
                    final Pattern plotfloor = hybridPlotWorld.TOP_BLOCK.toPattern();
                    final BiomeType biome = hybridPlotWorld.getPlotBiome();
                    final BlockVector3 pos1 = plot.getBottomAbs().getBlockVector3();
                    final BlockVector3 pos2 = pos1.add(BlockVector3.at(hybridPlotWorld.PLOT_WIDTH - 1, hybridPlotWorld.getMaxGenHeight(), hybridPlotWorld.PLOT_WIDTH - 1));
                    if (hybridPlotWorld.PLOT_BEDROCK) {
                        final Region bedrockRegion = new CuboidRegion(pos1, pos2.withY(hybridPlotWorld.getMinGenHeight()));
                        editSession.setBlocks(bedrockRegion, (Pattern)bedrock);
                    }
                    final Region fillingRegion = new CuboidRegion(pos1.withY(hybridPlotWorld.getMinGenHeight() + 1), pos2.withY(hybridPlotWorld.PLOT_HEIGHT - 1));
                    final Region floorRegion = new CuboidRegion(pos1.withY(hybridPlotWorld.PLOT_HEIGHT), pos2.withY(hybridPlotWorld.PLOT_HEIGHT));
                    final Region airRegion = new CuboidRegion(pos1.withY(hybridPlotWorld.PLOT_HEIGHT + 1), pos2.withY(hybridPlotWorld.getMaxGenHeight()));
                    editSession.setBlocks(fillingRegion, filling);
                    editSession.setBlocks(floorRegion, plotfloor);
                    editSession.setBlocks(airRegion, (Pattern)air);
                }
                if (hybridPlotWorld.PLOT_SCHEMATIC) {
                    final EditSession scheditsession = com.plotsquared.core.configuration.Settings.Schematics.PASTE_ON_TOP ? WorldEdit.getInstance().newEditSessionBuilder().world(world).checkMemory(false).fastMode(true).limitUnlimited().changeSetNull().build() : editSession;
                    File schematicFile = new File(hybridPlotWorld.getRoot(), "plot.schem");
                    if (!schematicFile.exists()) {
                        schematicFile = new File(hybridPlotWorld.getRoot(), "plot.schematic");
                    }
                    final BlockVector3 to = plot.getBottomAbs().getBlockVector3().withY(com.plotsquared.core.configuration.Settings.Schematics.PASTE_ON_TOP ? hybridPlotWorld.SCHEM_Y : hybridPlotWorld.getMinBuildHeight());
                    try {
                        final Clipboard clip = ClipboardFormats.findByFile(schematicFile).getReader(new FileInputStream(schematicFile)).read();
                        clip.paste(scheditsession, to, true, true, true);
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                    scheditsession.flushQueue();
                }
                editSession.flushQueue();
                FaweAPI.fixLighting(world, new CuboidRegion(plot.getBottomAbs().getBlockVector3(), plot.getTopAbs().getBlockVector3()), null, RelightMode.valueOf(Settings.settings().LIGHTING.MODE));
                if (whenDone != null) {
                    TaskManager.taskManager().task(whenDone);
                }
            }
            return;
        });
        return true;
    }
    
    public void swap(final Location pos1, final Location pos2, final Location swapPos, final Runnable whenDone) {
        TaskManager.taskManager().async(() -> {
            synchronized (FaweDelegateRegionManager.class) {
                final World pos1World = BukkitAdapter.adapt(Bukkit.getWorld(pos1.getWorldName()));
                final World pos3World = BukkitAdapter.adapt(Bukkit.getWorld(swapPos.getWorldName()));
                final EditSession sessionA = WorldEdit.getInstance().newEditSessionBuilder().world(pos1World).checkMemory(false).fastMode(true).limitUnlimited().changeSetNull().build();
                final EditSession sessionB = WorldEdit.getInstance().newEditSessionBuilder().world(pos3World).checkMemory(false).fastMode(true).limitUnlimited().changeSetNull().build();
                final CuboidRegion regionA = new CuboidRegion(pos1World, pos1.getBlockVector3(), pos2.getBlockVector3());
                final CuboidRegion regionB = new CuboidRegion(pos3World, swapPos.getBlockVector3(), swapPos.getBlockVector3().add(pos2.getBlockVector3()).subtract(pos1.getBlockVector3()));
                final Clipboard clipA = Clipboard.create(regionA, UUID.randomUUID());
                final Clipboard clipB = Clipboard.create(regionB, UUID.randomUUID());
                final ForwardExtentCopy copyA = new ForwardExtentCopy(sessionA, regionA, clipA, clipA.getMinimumPoint());
                final ForwardExtentCopy copyB = new ForwardExtentCopy(sessionB, regionB, clipB, clipB.getMinimumPoint());
                copyA.setCopyingBiomes(true);
                copyB.setCopyingBiomes(true);
                try {
                    Operations.completeLegacy(copyA);
                    Operations.completeLegacy(copyB);
                    clipA.flush();
                    clipB.flush();
                    clipA.paste(sessionB, swapPos.getBlockVector3(), true, true, true);
                    clipB.paste(sessionA, pos1.getBlockVector3(), true, true, true);
                }
                catch (final MaxChangedBlocksException e) {
                    e.printStackTrace();
                }
                finally {
                    sessionA.close();
                    sessionB.close();
                }
                FaweAPI.fixLighting(pos1World, new CuboidRegion(pos1.getBlockVector3(), pos2.getBlockVector3()), null, RelightMode.valueOf(Settings.settings().LIGHTING.MODE));
                FaweAPI.fixLighting(pos1World, new CuboidRegion(swapPos.getBlockVector3(), BlockVector3.at(swapPos.getX() + pos2.getX() - pos1.getX(), 0, swapPos.getZ() + pos2.getZ() - pos1.getZ())), null, RelightMode.valueOf(Settings.settings().LIGHTING.MODE));
                if (whenDone != null) {
                    TaskManager.taskManager().task(whenDone);
                }
            }
        });
    }
    
    public void setBiome(final CuboidRegion region, final int extendBiome, final BiomeType biome, final String world, final Runnable whenDone) {
        region.expand(BlockVector3.at(extendBiome, 0, extendBiome));
        region.expand(BlockVector3.at(-extendBiome, 0, -extendBiome));
        TaskManager.taskManager().async(() -> {
            synchronized (FaweDelegateRegionManager.class) {
                final EditSession editSession = WorldEdit.getInstance().newEditSessionBuilder().world(BukkitAdapter.adapt(Bukkit.getWorld(world))).checkMemory(false).fastMode(true).limitUnlimited().changeSetNull().build();
                final FlatRegionFunction replace = new BiomeReplace(editSession, biome);
                final FlatRegionVisitor visitor = new FlatRegionVisitor(region, replace, editSession);
                try {
                    Operations.completeLegacy(visitor);
                    editSession.flushQueue();
                }
                catch (final MaxChangedBlocksException e) {
                    e.printStackTrace();
                }
                if (whenDone != null) {
                    TaskManager.taskManager().task(whenDone);
                }
            }
        });
    }
    
    public boolean copyRegion(final Location pos1, final Location pos2, final Location pos3, final Runnable whenDone) {
        TaskManager.taskManager().async(() -> {
            synchronized (FaweDelegateRegionManager.class) {
                final World pos1World = BukkitAdapter.adapt(Bukkit.getWorld(pos1.getWorldName()));
                final World pos3World = BukkitAdapter.adapt(Bukkit.getWorld(pos3.getWorldName()));
                final EditSession from = WorldEdit.getInstance().newEditSessionBuilder().world(pos1World).checkMemory(false).fastMode(true).limitUnlimited().changeSetNull().build();
                final EditSession to = WorldEdit.getInstance().newEditSessionBuilder().world(pos3World).checkMemory(false).fastMode(true).limitUnlimited().changeSetNull().build();
                final CuboidRegion region = new CuboidRegion(BlockVector3.at(pos1.getX(), pos1.getY(), pos1.getZ()), BlockVector3.at(pos2.getX(), pos2.getY(), pos2.getZ()));
                final ForwardExtentCopy copy = new ForwardExtentCopy(from, region, to, BlockVector3.at(pos3.getX(), pos3.getY(), pos3.getZ()));
                try {
                    Operations.completeLegacy(copy);
                    to.flushQueue();
                    FaweAPI.fixLighting(pos1World, new CuboidRegion(pos3.getBlockVector3(), pos3.getBlockVector3().add(pos2.getBlockVector3().subtract(pos1.getBlockVector3()))), null, RelightMode.valueOf(Settings.settings().LIGHTING.MODE));
                }
                catch (final MaxChangedBlocksException e) {
                    e.printStackTrace();
                }
            }
            if (whenDone != null) {
                TaskManager.taskManager().task(whenDone);
            }
            return;
        });
        return true;
    }
    
    public boolean regenerateRegion(final Location pos1, final Location pos2, final boolean ignore, final Runnable whenDone) {
        TaskManager.taskManager().async(() -> {
            synchronized (FaweDelegateRegionManager.class) {
                final World pos1World = BukkitAdapter.adapt(Bukkit.getWorld(pos1.getWorldName()));
                try (final EditSession editSession = WorldEdit.getInstance().newEditSessionBuilder().world(pos1World).checkMemory(false).fastMode(true).limitUnlimited().changeSetNull().build()) {
                    final CuboidRegion region = new CuboidRegion(BlockVector3.at(pos1.getX(), pos1.getY(), pos1.getZ()), BlockVector3.at(pos2.getX(), pos2.getY(), pos2.getZ()));
                    editSession.regenerate(region);
                    editSession.flushQueue();
                }
                if (whenDone != null) {
                    TaskManager.taskManager().task(whenDone);
                }
            }
            return;
        });
        return true;
    }
}
