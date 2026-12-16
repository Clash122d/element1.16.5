// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.block;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import java.util.Iterator;
import java.util.ArrayList;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import java.util.List;

public class BlockUtils
{
    static List<Vector> directions;
    
    public static List<Location> neighboringLocations(final Location location) {
        final List<Location> ret = new ArrayList<Location>();
        for (final Vector direction : BlockUtils.directions) {
            ret.add(location.clone().add(direction));
        }
        return ret;
    }
    
    public static List<Block> neighboringBlocks(final Block block) {
        final List<Block> ret = new ArrayList<Block>();
        for (final Vector direction : BlockUtils.directions) {
            ret.add(block.getLocation().add(direction).getBlock());
        }
        return ret;
    }
    
    public static Location getCenter(final Block block) {
        return block.getLocation().add(0.5, 0.5, 0.5);
    }
    
    static {
        BlockUtils.directions = Arrays.stream(BlockFace.values()).filter(BlockFace::isCartesian).map((Function<? super BlockFace, ?>)BlockFace::getDirection).collect((Collector<? super Object, ?, List<Vector>>)Collectors.toList());
    }
}
