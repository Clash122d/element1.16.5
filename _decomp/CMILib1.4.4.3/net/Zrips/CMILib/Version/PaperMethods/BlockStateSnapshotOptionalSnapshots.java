// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.PaperMethods;

import org.bukkit.block.BlockState;
import org.bukkit.block.Block;
import java.lang.reflect.Method;

public class BlockStateSnapshotOptionalSnapshots implements BlockStateSnapshot
{
    private static Method met;
    
    @Override
    public BlockStateSnapshotResult getBlockState(final Block block, final boolean useSnapshot) {
        try {
            if (BlockStateSnapshotOptionalSnapshots.met == null) {
                BlockStateSnapshotOptionalSnapshots.met = block.getClass().getMethod("getState", Boolean.TYPE);
            }
            return new BlockStateSnapshotResult(useSnapshot, (BlockState)BlockStateSnapshotOptionalSnapshots.met.invoke(block, useSnapshot));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            return new BlockStateSnapshotResult(useSnapshot, null);
        }
    }
    
    static {
        BlockStateSnapshotOptionalSnapshots.met = null;
    }
}
