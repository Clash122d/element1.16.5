// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.blocks;

import lombok.Generated;
import org.bukkit.Material;
import org.bukkit.Location;

public final class ReplaceBlocks
{
    public static void replaceCubeRadius(final Location center, final int radius, final Material from, final Material to) {
        for (double y = center.getY() - radius; y <= center.getY() + radius; ++y) {
            for (double z = center.getZ() - radius; z <= center.getZ() + radius; ++z) {
                for (double x = center.getX() - radius; x <= center.getX() + radius; ++x) {
                    final Location loc = new Location(center.getWorld(), x, y, z);
                    if (loc.getBlock().getType().equals((Object)from)) {
                        loc.getBlock().setType(to);
                    }
                }
            }
        }
    }
    
    @Generated
    private ReplaceBlocks() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
