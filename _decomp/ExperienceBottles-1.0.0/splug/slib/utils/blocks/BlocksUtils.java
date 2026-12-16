// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.blocks;

import lombok.Generated;
import java.util.HashSet;
import org.bukkit.block.Block;
import java.util.Set;
import org.bukkit.Location;

public final class BlocksUtils
{
    public static Set<Block> getNearbyBlocks(final Location center, final int radius) {
        final Set<Block> blocks = new HashSet<Block>();
        for (double y = center.getY() - radius; y <= center.getY() + radius; ++y) {
            for (double z = center.getZ() - radius; z <= center.getZ() + radius; ++z) {
                for (double x = center.getX() - radius; x <= center.getX() + radius; ++x) {
                    final Location loc = new Location(center.getWorld(), x, y, z);
                    blocks.add(loc.getBlock());
                }
            }
        }
        return blocks;
    }
    
    public static Set<Location> getCubeEdges(final Location center, final int radius) {
        final Set<Location> edges = new HashSet<Location>();
        final int cx = center.getBlockX();
        final int cy = center.getBlockY();
        final int cz = center.getBlockZ();
        for (int x = -radius; x <= radius; ++x) {
            for (int y = -radius; y <= radius; ++y) {
                for (int z = -radius; z <= radius; ++z) {
                    if ((Math.abs(x) == radius && Math.abs(y) == radius) || (Math.abs(x) == radius && Math.abs(z) == radius) || (Math.abs(y) == radius && Math.abs(z) == radius)) {
                        edges.add(new Location(center.getWorld(), (double)(cx + x), (double)(cy + y), (double)(cz + z)));
                    }
                }
            }
        }
        return edges;
    }
    
    @Generated
    private BlocksUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
