// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.worldEdit;

import java.util.Arrays;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardReader;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import java.io.InputStream;
import java.io.FileInputStream;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.FileOutputStream;
import com.sk89q.worldedit.extent.clipboard.io.BuiltInClipboardFormat;
import com.google.common.io.Files;
import com.sk89q.worldedit.function.operation.ForwardExtentCopy;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import org.bukkit.World;
import com.sk89q.worldedit.regions.Region;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import java.nio.file.Path;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Iterator;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.math.BlockVector3;
import org.bukkit.block.Block;
import org.bukkit.Material;
import java.util.Set;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.EditSession;
import java.util.function.Consumer;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import org.bukkit.Location;
import java.util.logging.Logger;
import com.sk89q.worldedit.util.Direction;
import java.util.List;

public class WorldEditUtils
{
    public static final List<Direction> CARDINAL_DIRECTIONS;
    static Logger log;
    
    public static BlockVector3 pasteClipboard(final Location loc, final Clipboard clipboard, final boolean ignoreAirBlocks, final Consumer<EditSession> customizeEditSession, final Consumer<ClipboardHolder> customizeClipboardHolder, final Set<Material> iterateMaterials, final Consumer<Block> blockIterate) {
        try (final EditSession editSession = WorldEdit.getInstance().newEditSession(BukkitAdapter.adapt(loc.getWorld()))) {
            final ClipboardHolder holder = new ClipboardHolder(clipboard);
            if (customizeEditSession != null) {
                customizeEditSession.accept(editSession);
            }
            if (customizeClipboardHolder != null) {
                customizeClipboardHolder.accept(holder);
            }
            final Operation operation = holder.createPaste((Extent)editSession).ignoreAirBlocks(ignoreAirBlocks).to(BukkitAdapter.adapt(loc).toVector().toBlockPoint()).build();
            Operations.complete(operation);
            editSession.close();
            if (blockIterate != null) {
                final BlockVector3 origin = clipboard.getOrigin();
                final Transform transform = holder.getTransform();
                for (final BlockVector3 blockVector3 : clipboard.getRegion()) {
                    final BlockType material = clipboard.getBlock(blockVector3).getBlockType();
                    final Material bukkitMaterial = BukkitAdapter.adapt(material);
                    if (!ignoreAirBlocks || !material.getMaterial().isAir()) {
                        if (iterateMaterials != null && !iterateMaterials.contains(bukkitMaterial)) {
                            continue;
                        }
                        final Vector3 relativePosition = blockVector3.subtract(origin).toVector3();
                        final Vector3 transformedRelative = transform.apply(relativePosition);
                        final Location worldLocation = loc.clone().add(transformedRelative.getX(), transformedRelative.getY(), transformedRelative.getZ());
                        blockIterate.accept(worldLocation.getBlock());
                    }
                }
            }
            return clipboard.getDimensions();
        }
        catch (final WorldEditException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static BlockVector3 pasteClipboard(final Location loc, final Clipboard clipboard, final boolean ignoreAirBlocks) {
        return pasteClipboard(loc, clipboard, ignoreAirBlocks, null, null, null, null);
    }
    
    public static Clipboard saveSelection(final Player player, final Path path) {
        try {
            final WorldEditPlugin worldEditPlugin = (WorldEditPlugin)Bukkit.getServer().getPluginManager().getPlugin("WorldEdit");
            final Region selection = worldEditPlugin.getSession(player).getSelection(BukkitAdapter.adapt(player.getWorld()));
            return saveRegion(player.getWorld(), selection, path);
        }
        catch (final WorldEditException e) {
            throw new RuntimeException((Throwable)e);
        }
    }
    
    public static Clipboard saveRegion(final World world, final Region region, final Path path) {
        try {
            final BlockArrayClipboard clipboard = new BlockArrayClipboard(region);
            clipboard.setOrigin(BlockVector3.at(clipboard.getMinimumPoint().getX(), clipboard.getMinimumPoint().getY(), clipboard.getMinimumPoint().getZ()));
            try (final EditSession editSession = WorldEdit.getInstance().getEditSessionFactory().getEditSession(BukkitAdapter.adapt(world), -1)) {
                final ForwardExtentCopy forwardExtentCopy = new ForwardExtentCopy((Extent)editSession, region, (Extent)clipboard, region.getMinimumPoint());
                Operations.complete((Operation)forwardExtentCopy);
            }
            catch (final WorldEditException e) {
                e.printStackTrace();
            }
            final File file = path.toFile();
            Files.createParentDirs(file);
            try (final ClipboardWriter writer = BuiltInClipboardFormat.SPONGE_SCHEMATIC.getWriter((OutputStream)new FileOutputStream(file))) {
                writer.write((Clipboard)clipboard);
            }
            catch (final IOException e2) {
                e2.printStackTrace();
                return null;
            }
            return (Clipboard)clipboard;
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    public static Clipboard loadSchematic(final Path path) {
        final File file = path.toFile();
        final ClipboardFormat format = ClipboardFormats.findByFile(file);
        Clipboard clipboard;
        try (final ClipboardReader reader = format.getReader((InputStream)new FileInputStream(file))) {
            clipboard = reader.read();
        }
        catch (final Exception e) {
            WorldEditUtils.log.warning("\u041d\u0435 \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0441\u044f \u043f\u0440\u043e\u0447\u0435\u0441\u0442\u044c \u0441\u0445\u0435\u043c\u0430\u0442\u0438\u043a\u0443 " + path + ": " + e.getMessage());
            return null;
        }
        clipboard.setOrigin(clipboard.getMinimumPoint());
        return clipboard;
    }
    
    public static AffineTransform cardinalDirectionToTransform(final Direction direction) {
        if (direction == null) {
            return null;
        }
        AffineTransform transform = new AffineTransform();
        switch (direction) {
            case NORTH: {
                break;
            }
            case EAST: {
                transform = transform.rotateY(90.0);
                break;
            }
            case SOUTH: {
                transform = transform.rotateY(180.0);
                break;
            }
            case WEST: {
                transform = transform.rotateY(270.0);
                break;
            }
            default: {
                throw new IllegalArgumentException("Direction %s is not cardinal".formatted(direction.name()));
            }
        }
        return transform;
    }
    
    static {
        CARDINAL_DIRECTIONS = Arrays.asList(Direction.EAST, Direction.NORTH, Direction.SOUTH, Direction.WEST);
        WorldEditUtils.log = Logger.getLogger("WorldEditUtils");
    }
}
