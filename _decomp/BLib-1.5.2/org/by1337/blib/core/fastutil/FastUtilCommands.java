// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.fastutil;

import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import org.by1337.blib.command.CommandSyntaxError;
import java.util.Optional;
import org.by1337.blib.block.custom.CustomBlock;
import java.util.function.Function;
import org.by1337.blib.block.replacer.type.impl.CustomBlockReplace;
import org.by1337.blib.block.custom.registry.BlockRegistry;
import org.by1337.blib.util.SpacedNameKey;
import org.by1337.blib.block.replacer.type.impl.MaterialBlock;
import org.bukkit.Material;
import java.util.Locale;
import org.by1337.blib.command.argument.ArgumentIntegerAllowedMath;
import java.util.Collections;
import java.util.HashMap;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentSetList;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardReader;
import org.bukkit.Location;
import java.io.InputStream;
import java.io.FileInputStream;
import java.util.Objects;
import com.sk89q.worldedit.extent.clipboard.io.BuiltInClipboardFormat;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import java.io.File;
import org.by1337.blib.command.CommandException;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Iterator;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.bukkit.BukkitPlayer;
import com.sk89q.worldedit.IncompleteRegionException;
import org.by1337.blib.BLib;
import java.util.List;
import java.util.ArrayList;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.geom.IntAABB;
import org.by1337.blib.geom.Sphere;
import com.sk89q.worldedit.regions.EllipsoidRegion;
import org.by1337.blib.block.replacer.BlockReplaceTask;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.entity.Player;
import org.by1337.blib.block.replacer.type.ReplaceBlock;
import org.by1337.blib.command.argument.ArgumentMap;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;
import java.util.Map;

public class FastUtilCommands
{
    private static final Map<String, Integer> replaceFlags;
    public static final Command<CommandSender> SET;
    public static final Command<CommandSender> SHEM_PASTE;
    
    static {
        SHEM_PASTE = new Command<CommandSender>("shem").requires(new RequiresPermission<CommandSender>("blib.shem")).requires(sender -> sender instanceof Player).argument(new ArgumentSetList<CommandSender>("shem", () -> {
            final File file = new File(String.valueOf(org.by1337.blib.core.BLib.getInstance().getDataFolder().getParentFile()) + "/WorldEdit/schematics");
            final List<String> result = new ArrayList<String>();
            file.listFiles();
            final File[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final File listFile = array[i];
                result.add(listFile.getName());
            }
            return result;
        })).executor((sender, args) -> {
            final Player player = (Player)sender;
            final Location location = player.getLocation();
            final String shem = args.getOrThrow("shem", "/.shem <shem file>");
            final File file2 = new File(String.valueOf(org.by1337.blib.core.BLib.getInstance().getDataFolder().getParentFile()) + "/WorldEdit/schematics/" + shem);
            if (!file2.exists()) {
                throw new CommandException("file isn't exist!");
            }
            else {
                final ClipboardFormat format = Objects.requireNonNullElse(ClipboardFormats.findByFile(file2), BuiltInClipboardFormat.SPONGE_SCHEMATIC);
                final BlockReplaceTask task = new BlockReplaceTask();
                try (final ClipboardReader reader = format.getReader((InputStream)new FileInputStream(file2))) {
                    final Clipboard clipboard = reader.read();
                    final BlockVector3 minPoint = clipboard.getMinimumPoint();
                    for (int y = minPoint.getY(); y <= clipboard.getMaximumPoint().getY(); ++y) {
                        for (int x = minPoint.getX(); x <= clipboard.getMaximumPoint().getX(); ++x) {
                            for (int z = minPoint.getZ(); z <= clipboard.getMaximumPoint().getZ(); ++z) {
                                final BlockState block = clipboard.getBlock(BlockVector3.at(x, y, z));
                                final int finalX = x + location.getBlockX() - minPoint.getX();
                                final int finalY = y + location.getBlockY() - minPoint.getY();
                                final int finalZ = z + location.getBlockZ() - minPoint.getZ();
                                task.addToReplace(new Vec3i(finalX, finalY, finalZ), block);
                            }
                        }
                    }
                    task.start(player.getWorld());
                }
                catch (final Throwable t2) {
                    BLib.getApi().getMessage().error(t2);
                }
                return;
            }
        });
        final Map<String, Integer> replaceFlags2 = new HashMap<String, Integer>();
        replaceFlags = Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)replaceFlags2);
        replaceFlags2.put("UPDATE_NEIGHBORS", 1);
        replaceFlags2.put("UPDATE_CLIENTS", 2);
        replaceFlags2.put("UPDATE_INVISIBLE", 4);
        replaceFlags2.put("UPDATE_IMMEDIATE", 8);
        replaceFlags2.put("UPDATE_KNOWN_SHAPE", 16);
        replaceFlags2.put("UPDATE_SUPPRESS_DROPS", 32);
        replaceFlags2.put("UPDATE_MOVE_BY_PISTON", 64);
        replaceFlags2.put("UPDATE_SUPPRESS_LIGHT", 128);
        replaceFlags2.put("UPDATE_NONE", 4);
        replaceFlags2.put("UPDATE_ALL", 3);
        replaceFlags2.put("UPDATE_ALL_IMMEDIATE", 11);
        replaceFlags2.put("DONT_PLACE", 1024);
        SET = new Command<CommandSender>("set").requires(new RequiresPermission<CommandSender>("blib.set")).requires(sender -> sender instanceof Player).argument(new ArgumentReplaceBlockValue<CommandSender>("block")).argument(new ArgumentIntegerAllowedMath<CommandSender>("flags", 0)).executor((sender, args) -> {
            final ReplaceBlock replaceBlock = args.getOrThrow("block", "use /bset <block>");
            final Player player2 = (Player)sender;
            final BukkitPlayer bPlayer = BukkitAdapter.adapt(player2);
            try {
                final Region region = WorldEdit.getInstance().getSessionManager().get((SessionOwner)bPlayer).getSelection(bPlayer.getWorld());
                final BlockReplaceTask task2 = new BlockReplaceTask();
                if (region instanceof final EllipsoidRegion ellipsoidRegion) {
                    final Sphere sphere = new Sphere(ellipsoidRegion.getCenter().getX(), ellipsoidRegion.getCenter().getY(), ellipsoidRegion.getCenter().getZ(), ellipsoidRegion.getRadius().getY());
                    final IntAABB aabb = IntAABB.fromAABB(sphere.toAABB());
                    aabb.getAllPointsInAABB().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Vec3i vec3i = iterator.next();
                        if (sphere.intersects(vec3i.toVec3d())) {
                            task2.addToReplace(vec3i, replaceBlock);
                        }
                    }
                }
                else {
                    final BlockVector3 min = region.getMinimumPoint();
                    final BlockVector3 max = region.getMaximumPoint();
                    final IntAABB aabb2 = new IntAABB(min.getX(), min.getY(), min.getZ(), max.getX(), max.getY(), max.getZ());
                    task2.addToReplace(aabb2, replaceBlock);
                }
                final Object flags = args.getOrDefault("flags", new ArrayList());
                if (flags instanceof List) {
                    final List<?> list = (List<?>)flags;
                    if (list.isEmpty()) {
                        task2.setFlag(35);
                    }
                    else {
                        int flag = 0;
                        list.iterator();
                        final Iterator iterator2;
                        while (iterator2.hasNext()) {
                            final Object s = iterator2.next();
                            flag += FastUtilCommands.replaceFlags.getOrDefault(String.valueOf(s), 0);
                        }
                        task2.setFlag(flag);
                    }
                }
                else if (flags instanceof final Integer integer) {
                    task2.setFlag(integer);
                }
                else {
                    task2.setFlag(35);
                }
                final long time = System.currentTimeMillis();
                task2.start(player2.getWorld()).whenComplete((s, t) -> BLib.getApi().getMessage().sendTranslatable(sender, "fast-util-complete", System.currentTimeMillis() - time));
            }
            catch (final IncompleteRegionException e) {
                BLib.getApi().getMessage().sendTranslatable(sender, "fast-util-select-region", new Object[0]);
            }
        });
    }
    
    public static class ArgumentReplaceBlockValue<T> extends ArgumentSetList<T>
    {
        public ArgumentReplaceBlockValue(final String name) {
            super(name, Collections.emptyList());
        }
        
        @Override
        public Object process(final T sender, final String str) throws CommandSyntaxError {
            if (str.isEmpty()) {
                return null;
            }
            try {
                return new MaterialBlock(Material.valueOf(str.toUpperCase(Locale.ENGLISH)));
            }
            catch (final Throwable ignore) {
                if (str.startsWith("{cb:")) {
                    final String[] params = str.substring(1, str.length() - 1).split(":");
                    final SpacedNameKey spacedNameKey = new SpacedNameKey(params[1], params[2]);
                    final Optional<CustomBlock> customBlock = BlockRegistry.get().getCustomBlockOptional(spacedNameKey);
                    return customBlock.map((Function<? super CustomBlock, ?>)CustomBlockReplace::new).orElse(null);
                }
                return null;
            }
        }
        
        @Override
        public List<String> tabCompleter(final T sender, final String str) throws CommandSyntaxError {
            if (str.isEmpty()) {
                return this.blocks();
            }
            return this.blocks().stream().filter(s -> s.startsWith(str)).toList();
        }
        
        private List<String> blocks() {
            final List<String> list = Arrays.stream(Material.values()).filter(Material::isBlock).map(material -> material.name().toLowerCase(Locale.ENGLISH)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            final Collection<CustomBlock> customBlocks = BlockRegistry.get().getAll();
            for (CustomBlock customBlock : customBlocks) {
                list.add("{cb:" + String.valueOf(customBlock.getId()));
            }
            return list;
        }
    }
}
