// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.block.data.BlockData;
import org.bukkit.Material;
import org.bukkit.block.Block;

public interface kZ
{
    void bo(final Block p0);
    
    boolean d(final Block p0, final Material p1);
    
    default boolean a(final Block block, final Material material, final boolean b) {
        final boolean d = this.d(block, material);
        if (d && b) {
            this.b(block.getLocation(), block.getBlockData());
        }
        return d;
    }
    
    boolean setBlockData(final Block p0, final BlockData p1);
    
    default boolean a(final Block block, final BlockData blockData, final boolean b) {
        final boolean setBlockData = this.setBlockData(block, blockData);
        if (setBlockData && b) {
            this.b(block.getLocation(), blockData);
        }
        return setBlockData;
    }
    
    boolean bp(final Block p0);
    
    default boolean m(final Block block, final boolean b) {
        final boolean bp = this.bp(block);
        if (bp && b) {
            this.b(block.getLocation(), block.getBlockData());
        }
        return bp;
    }
    
    default void b(final Location location, final BlockData blockData) {
        final Iterator<Player> iterator = rs.J(location).iterator();
        while (iterator.hasNext()) {
            iterator.next().sendBlockChange(location, blockData);
        }
    }
}
