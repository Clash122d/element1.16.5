// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions.plotsquared;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.extent.clipboard.io.MCEditSchematicReader;
import com.sk89q.worldedit.extent.clipboard.io.SpongeSchematicReader;
import java.io.EOFException;
import com.fastasyncworldedit.core.extent.clipboard.io.FastSchematicReader;
import com.sk89q.jnbt.NBTInputStream;
import java.util.zip.GZIPInputStream;
import java.io.BufferedInputStream;
import javax.annotation.Nonnull;
import com.plotsquared.core.util.SchematicHandler;
import com.sk89q.worldedit.extent.clipboard.io.BuiltInClipboardFormat;
import com.fastasyncworldedit.core.FaweCache;
import java.net.URL;
import java.util.UUID;
import java.util.Map;
import net.jpountz.lz4.LZ4BlockInputStream;
import java.io.File;
import java.io.IOException;
import java.io.FileNotFoundException;
import com.sk89q.jnbt.Tag;
import java.io.InputStream;
import com.fastasyncworldedit.core.util.IOUtil;
import com.fastasyncworldedit.core.extent.clipboard.io.FastSchematicWriter;
import com.sk89q.jnbt.NBTOutputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import com.fastasyncworldedit.core.internal.io.parallelgzip.ParallelGZIPOutputStream;
import java.io.FileOutputStream;
import com.fastasyncworldedit.core.jnbt.CompressedSchematicTag;
import com.fastasyncworldedit.core.jnbt.CompressedCompoundTag;
import com.plotsquared.core.util.FileUtils;
import com.plotsquared.core.PlotSquared;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.plotsquared.core.plot.PlotArea;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;
import com.plotsquared.core.generator.ClassicPlotWorld;
import com.fastasyncworldedit.core.FaweAPI;
import com.sk89q.worldedit.WorldEdit;
import com.plotsquared.core.configuration.caption.Caption;
import com.fastasyncworldedit.core.adventure.adventure.text.minimessage.Template;
import com.plotsquared.core.configuration.caption.TranslatableCaption;
import com.plotsquared.core.configuration.Settings;
import com.plotsquared.core.util.task.TaskManager;
import com.plotsquared.core.player.PlotPlayer;
import com.plotsquared.core.util.task.RunnableVal;
import com.plotsquared.core.plot.Plot;
import com.plotsquared.core.plot.schematic.Schematic;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.logging.log4j.Logger;

public class FaweDelegateSchematicHandler
{
    private static final Logger LOGGER;
    private static final AtomicBoolean exportingAll;
    
    @Deprecated
    public void paste(final Schematic schematic, final Plot plot, final int xOffset, final int yOffset, final int zOffset, final boolean autoHeight, final RunnableVal<Boolean> whenDone) {
        this.paste(schematic, plot, xOffset, yOffset, zOffset, autoHeight, null, whenDone);
    }
    
    public void paste(final Schematic schematic, final Plot plot, final int xOffset, final int yOffset, final int zOffset, final boolean autoHeight, final PlotPlayer<?> actor, final RunnableVal<Boolean> whenDone) {
        final Runnable r = () -> {
            if (whenDone != null) {
                whenDone.value = false;
            }
            if (schematic == null) {
                if (whenDone != null) {
                    TaskManager.runTask((Runnable)whenDone);
                }
                return;
            }
            else {
                final BlockVector3 dimension = schematic.getClipboard().getDimensions();
                final int WIDTH = dimension.getX();
                final int LENGTH = dimension.getZ();
                final int HEIGHT = dimension.getY();
                final int worldHeight = plot.getArea().getMaxGenHeight() - plot.getArea().getMinGenHeight() + 1;
                final CuboidRegion region = plot.getLargestRegion();
                final boolean sizeMismatch = region.getMaximumPoint().getX() - region.getMinimumPoint().getX() + xOffset + 1 < WIDTH || region.getMaximumPoint().getZ() - region.getMinimumPoint().getZ() + zOffset + 1 < LENGTH || HEIGHT > worldHeight;
                if (!Settings.Schematics.PASTE_MISMATCHES && sizeMismatch) {
                    if (actor != null) {
                        actor.sendMessage((Caption)TranslatableCaption.of("schematics.schematic_size_mismatch"), new Template[0]);
                    }
                    TaskManager.runTask((Runnable)whenDone);
                    return;
                }
                else if (region.getMaximumPoint().getX() - region.getMinimumPoint().getX() + xOffset + 1 < WIDTH || region.getMaximumPoint().getZ() - region.getMinimumPoint().getZ() + zOffset + 1 < LENGTH || HEIGHT > worldHeight) {
                    if (whenDone != null) {
                        TaskManager.runTask((Runnable)whenDone);
                    }
                    return;
                }
                else {
                    try (final EditSession editSession = WorldEdit.getInstance().newEditSessionBuilder().world(FaweAPI.getWorld(plot.getWorldName())).checkMemory(false).fastMode(true).limitUnlimited().changeSetNull().build()) {
                        int y_offset_actual;
                        if (autoHeight) {
                            if (HEIGHT >= worldHeight) {
                                y_offset_actual = yOffset;
                            }
                            else {
                                final PlotArea pw = plot.getArea();
                                if (pw instanceof final ClassicPlotWorld classicPlotWorld) {
                                    y_offset_actual = yOffset + pw.getMinBuildHeight() + classicPlotWorld.PLOT_HEIGHT;
                                }
                                else {
                                    y_offset_actual = yOffset + pw.getMinBuildHeight() + editSession.getHighestTerrainBlock(region.getMinimumPoint().getX() + 1, region.getMinimumPoint().getZ() + 1, pw.getMinGenHeight(), pw.getMaxGenHeight());
                                }
                            }
                        }
                        else {
                            y_offset_actual = yOffset;
                        }
                        final BlockVector3 to = BlockVector3.at(region.getMinimumPoint().getX() + xOffset, y_offset_actual, region.getMinimumPoint().getZ() + zOffset);
                        final Clipboard clipboard = schematic.getClipboard();
                        clipboard.paste(editSession, to, true, false, true);
                        if (whenDone != null) {
                            whenDone.value = true;
                            TaskManager.runTask((Runnable)whenDone);
                        }
                    }
                    return;
                }
            }
        };
        if (Fawe.isMainThread()) {
            com.fastasyncworldedit.core.util.TaskManager.taskManager().async(r);
        }
        else {
            r.run();
        }
    }
    
    public boolean save(final CompoundTag tag, final String path) {
        if (tag == null) {
            FaweDelegateSchematicHandler.LOGGER.warn("Cannot save empty tag");
            return false;
        }
        try {
            final File tmp = FileUtils.getFile(PlotSquared.platform().getDirectory(), path);
            tmp.getParentFile().mkdirs();
            if (tag instanceof final CompressedCompoundTag cTag) {
                if (cTag instanceof CompressedSchematicTag) {
                    final Clipboard clipboard = cTag.getSource();
                    try (final OutputStream stream = new FileOutputStream(tmp);
                         final NBTOutputStream output = new NBTOutputStream(new BufferedOutputStream(new ParallelGZIPOutputStream(stream)))) {
                        new FastSchematicWriter(output).write(clipboard);
                    }
                }
                else {
                    try (final OutputStream stream2 = new FileOutputStream(tmp);
                         final BufferedOutputStream output2 = new BufferedOutputStream(new ParallelGZIPOutputStream(stream2))) {
                        final LZ4BlockInputStream is = cTag.adapt(cTag.getSource());
                        IOUtil.copy(is, output2);
                    }
                }
            }
            else {
                try (final OutputStream stream3 = new FileOutputStream(tmp);
                     final NBTOutputStream output3 = new NBTOutputStream(new ParallelGZIPOutputStream(stream3))) {
                    final Map<String, Tag> map = tag.getValue();
                    output3.writeNamedTag("Schematic", map.getOrDefault("Schematic", tag));
                }
            }
        }
        catch (final FileNotFoundException e) {
            e.printStackTrace();
        }
        catch (final IOException e2) {
            e2.printStackTrace();
            return false;
        }
        return true;
    }
    
    public void upload(final CompoundTag tag, final UUID uuid, final String file, final RunnableVal<URL> whenDone) {
        if (tag == null) {
            FaweDelegateSchematicHandler.LOGGER.warn("Cannot save empty tag");
            if (whenDone != null) {
                TaskManager.runTask((Runnable)whenDone);
            }
            return;
        }
        final CompoundTag weTag = (CompoundTag)FaweCache.INSTANCE.asTag(tag);
        SchematicHandler.upload(uuid, file, "schem", (RunnableVal)new RunnableVal<OutputStream>() {
            public void run(final OutputStream output) {
                if (weTag instanceof final CompressedSchematicTag compressedSchematicTag) {
                    final Clipboard clipboard = compressedSchematicTag.getSource();
                    BuiltInClipboardFormat.FAST.write(output, clipboard);
                }
                try (final ParallelGZIPOutputStream gzip = new ParallelGZIPOutputStream(output);
                     final NBTOutputStream nos = new NBTOutputStream(gzip)) {
                    final Map<String, Tag> map = weTag.getValue();
                    nos.writeNamedTag("Schematic", map.getOrDefault("Schematic", weTag));
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
        }, (RunnableVal)whenDone);
    }
    
    public Schematic getSchematic(@Nonnull final InputStream is) {
        try {
            final FastSchematicReader schematicReader = new FastSchematicReader(new NBTInputStream(new BufferedInputStream(new GZIPInputStream(new BufferedInputStream(is)))));
            final Clipboard clip = schematicReader.read();
            return new Schematic(clip);
        }
        catch (final IOException e) {
            if (e instanceof EOFException) {
                e.printStackTrace();
                return null;
            }
            try {
                final SpongeSchematicReader schematicReader2 = new SpongeSchematicReader(new NBTInputStream(new GZIPInputStream(is)));
                final Clipboard clip2 = schematicReader2.read();
                return new Schematic(clip2);
            }
            catch (final IOException e2) {
                if (e2 instanceof EOFException) {
                    e.printStackTrace();
                    return null;
                }
                try {
                    final MCEditSchematicReader schematicReader3 = new MCEditSchematicReader(new NBTInputStream(new GZIPInputStream(is)));
                    final Clipboard clip3 = schematicReader3.read();
                    return new Schematic(clip3);
                }
                catch (final IOException e3) {
                    FaweDelegateSchematicHandler.LOGGER.warn("{} | {} : {}", (Object)is, (Object)is.getClass().getCanonicalName(), (Object)e.getMessage());
                    e.printStackTrace();
                    return null;
                }
            }
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        exportingAll = new AtomicBoolean();
    }
}
