// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.paperlib.features.blockstatesnapshot;

import org.bukkit.block.Block;

public class BlockStateSnapshotOptionalSnapshots implements BlockStateSnapshot
{
    @Override
    public BlockStateSnapshotResult getBlockState(final Block block, final boolean useSnapshot) {
        return new BlockStateSnapshotResult(useSnapshot, block.getState(useSnapshot));
    }
}
