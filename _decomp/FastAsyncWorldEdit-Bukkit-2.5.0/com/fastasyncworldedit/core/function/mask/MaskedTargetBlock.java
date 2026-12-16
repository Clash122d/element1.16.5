// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.util.TargetBlock;

public class MaskedTargetBlock extends TargetBlock
{
    private final Mask mask;
    private final World world;
    
    public MaskedTargetBlock(final Mask mask, final Player player, final int maxDistance, final double checkDistance) {
        super(player, maxDistance, checkDistance);
        this.mask = mask;
        this.world = player.getWorld();
    }
    
    public Location getMaskedTargetBlock(final boolean useLastBlock) {
        boolean searchForLastBlock = true;
        Location lastBlock = null;
        while (this.getNextBlock() != null) {
            final Location current = this.getCurrentBlock();
            if (this.mask.test(current.toBlockPoint())) {
                break;
            }
            if (searchForLastBlock) {
                lastBlock = current;
                if (lastBlock.getBlockY() > this.world.getMinY() && lastBlock.getBlockY() < this.world.getMaxY()) {
                    continue;
                }
                searchForLastBlock = false;
            }
            else {
                if (current.getBlockY() <= this.world.getMinY()) {
                    break;
                }
                continue;
            }
        }
        final Location currentBlock = this.getCurrentBlock();
        return (currentBlock != null || !useLastBlock) ? currentBlock : lastBlock;
    }
}
