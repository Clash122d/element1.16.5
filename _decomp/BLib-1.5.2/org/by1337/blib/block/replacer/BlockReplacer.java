// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer;

import org.by1337.blib.block.custom.data.CustomBlockData;
import org.bukkit.block.data.BlockData;
import org.by1337.blib.block.custom.registry.WorldRegistry;
import org.by1337.blib.block.replacer.type.impl.CustomBlockReplace;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.by1337.blib.block.replacer.type.impl.WeBlockStateBlock;
import org.by1337.blib.block.replacer.type.impl.MaterialBlock;
import org.by1337.blib.block.replacer.type.impl.BlockDataBlock;
import org.bukkit.block.Block;
import org.bukkit.World;
import org.by1337.blib.block.replacer.type.ReplaceBlock;
import org.by1337.blib.geom.Vec3i;

public interface BlockReplacer
{
    default Block replace(final Vec3i pos, final ReplaceBlock replaceBlock, final ReplaceTask task, final World world) {
        final int flag = (replaceBlock.getFlag() == -1) ? task.getFlag() : replaceBlock.getFlag();
        BlockData data;
        if (replaceBlock instanceof final BlockDataBlock dataBlock) {
            data = dataBlock.blockData;
        }
        else if (replaceBlock instanceof final MaterialBlock materialBlock) {
            data = materialBlock.material.createBlockData();
        }
        else if (replaceBlock instanceof final WeBlockStateBlock weBlockStateBlock) {
            data = BukkitAdapter.adapt((BlockStateHolder)weBlockStateBlock.blockState);
        }
        else {
            if (replaceBlock instanceof final CustomBlockReplace customBlockReplace) {
                final Block block = this.replace(pos, customBlockReplace.customBlock.createBlockData(), task, world, flag);
                if (block != null) {
                    final CustomBlockData customBlockData = customBlockReplace.customBlock.doPlace(world, pos.x, pos.y, pos.z);
                    WorldRegistry.CUSTOM_BLOCK_REGISTRY.add(world.getName(), pos.x, pos.y, pos.z, customBlockData);
                }
                return block;
            }
            throw new UnsupportedOperationException("Unsupported type " + String.valueOf(replaceBlock.getClass()));
        }
        return this.replace(pos, data, task, world, flag);
    }
    
    Block replace(final Vec3i p0, final BlockData p1, final ReplaceTask p2, final World p3, final int p4);
}
