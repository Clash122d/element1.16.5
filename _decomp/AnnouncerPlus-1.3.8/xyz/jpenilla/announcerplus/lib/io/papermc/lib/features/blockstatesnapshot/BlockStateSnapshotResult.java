// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.blockstatesnapshot;

import org.bukkit.block.BlockState;

public class BlockStateSnapshotResult
{
    private final boolean isSnapshot;
    private final BlockState state;
    
    public BlockStateSnapshotResult(final boolean isSnapshot, final BlockState state) {
        this.isSnapshot = isSnapshot;
        this.state = state;
    }
    
    public boolean isSnapshot() {
        return this.isSnapshot;
    }
    
    public BlockState getState() {
        return this.state;
    }
}
