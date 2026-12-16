// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.PaperMethods;

import org.bukkit.block.Block;

public class BlockStateSnapshotBeforeSnapshots implements BlockStateSnapshot
{
    @Override
    public BlockStateSnapshotResult getBlockState(final Block block, final boolean useSnapshot) {
        return new BlockStateSnapshotResult(false, block.getState());
    }
}
