// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util;

import org.bukkit.util.Vector;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.type.Chest;
import java.util.Collections;
import org.bukkit.block.data.type.Bed;
import com.sk89q.worldguard.bukkit.paperlib.PaperLib;
import java.util.List;
import org.bukkit.block.Block;

public final class Blocks
{
    private Blocks() {
    }
    
    public static List<Block> getConnected(final Block block) {
        final BlockState state = PaperLib.getBlockState(block, false).getState();
        final BlockData data = state.getBlockData();
        if (data instanceof Bed) {
            final Bed bed = (Bed)data;
            return Collections.singletonList(block.getRelative((bed.getPart() == Bed.Part.FOOT) ? bed.getFacing() : bed.getFacing().getOppositeFace()));
        }
        if (!(data instanceof Chest)) {
            return Collections.emptyList();
        }
        final Chest chest = (Chest)data;
        final Chest.Type type = chest.getType();
        if (type == Chest.Type.SINGLE) {
            return Collections.emptyList();
        }
        final Vector offset = chest.getFacing().getDirection().rotateAroundY(1.5707963267948966 * ((type == Chest.Type.LEFT) ? -1 : 1));
        return Collections.singletonList(block.getRelative((int)Math.round(offset.getX()), 0, (int)Math.round(offset.getZ())));
    }
}
