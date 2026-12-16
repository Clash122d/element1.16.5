// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.util;

import lombok.Generated;
import java.util.Set;
import org.bukkit.block.BlockFace;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import org.bukkit.block.Block;
import java.util.function.Predicate;
import org.bukkit.Location;

public final class BlocksUtils
{
    public static Queue<Block> findSurroundBlocks(final Location origin, final Predicate<Block> predicate) {
        final Queue<Block> possibleBlocks = new LinkedList<Block>();
        possibleBlocks.add(origin.getBlock());
        final Queue<Block> found = new LinkedList<Block>();
        final Set<Block> visited = new HashSet<Block>();
        Block block;
        while ((block = possibleBlocks.poll()) != null) {
            if (visited.contains(block)) {
                continue;
            }
            if (!predicate.test(block)) {
                continue;
            }
            visited.add(block);
            found.add(block);
            findBlocksAround(block, possibleBlocks);
            findBlocksAround(block.getRelative(BlockFace.UP), possibleBlocks);
            findBlocksAround(block.getRelative(BlockFace.DOWN), possibleBlocks);
        }
        return found;
    }
    
    private static void findBlocksAround(final Block block, final Queue<Block> possibleBlocks) {
        for (final BlockFace blockFace : BlockFace.values()) {
            possibleBlocks.add(block.getRelative(blockFace));
        }
    }
    
    @Generated
    private BlocksUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
