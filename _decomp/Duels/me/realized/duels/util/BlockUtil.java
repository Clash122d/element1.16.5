// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util;

import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.BlockIterator;
import org.bukkit.block.BlockState;
import org.bukkit.entity.Player;

public final class BlockUtil
{
    private BlockUtil() {
    }
    
    public static <T extends BlockState> T getTargetBlock(final Player player, final Class<T> type, final int range) {
        final BlockIterator iterator = new BlockIterator((LivingEntity)player, range);
        while (iterator.hasNext()) {
            final Block block = iterator.next();
            if (type.isInstance(block.getState())) {
                return type.cast(block.getState());
            }
        }
        return null;
    }
    
    public static boolean near(final Player player, final Block block, final int hDiff, final int vDiff) {
        final int pX = player.getLocation().getBlockX();
        final int pY = player.getLocation().getBlockY();
        final int pZ = player.getLocation().getBlockZ();
        final int bX = block.getLocation().getBlockX();
        final int bY = block.getLocation().getBlockY();
        final int bZ = block.getLocation().getBlockZ();
        return Math.abs(pX - bX) <= hDiff && Math.abs(pY - bY) <= vDiff && Math.abs(pZ - bZ) <= hDiff;
    }
}
