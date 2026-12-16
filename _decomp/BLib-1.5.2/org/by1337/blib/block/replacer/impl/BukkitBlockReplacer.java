// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer.impl;

import org.bukkit.block.Block;
import org.bukkit.World;
import org.by1337.blib.block.replacer.ReplaceTask;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.block.replacer.BlockReplacer;

public class BukkitBlockReplacer implements BlockReplacer
{
    @Override
    public Block replace(final Vec3i pos, final BlockData blockData, final ReplaceTask task, final World world, final int flag) {
        final Block block = world.getBlockAt(pos.getX(), pos.getY(), pos.getZ());
        block.setBlockData(blockData, (flag & 0x10) == 0x0);
        return block;
    }
}
