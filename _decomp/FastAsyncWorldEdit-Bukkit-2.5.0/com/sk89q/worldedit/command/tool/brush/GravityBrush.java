// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;

public class GravityBrush implements Brush
{
    private final boolean fullHeight;
    
    public GravityBrush(final boolean fullHeight) {
        this.fullHeight = fullHeight;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final double endY = position.getY() + size;
        final double startPerformY = Math.max(editSession.getMinY(), position.getY() - size);
        final double startCheckY = this.fullHeight ? editSession.getMinY() : startPerformY;
        for (double x = position.getX() + size; x > position.getX() - size; --x) {
            for (double z = position.getZ() + size; z > position.getZ() - size; --z) {
                double freeSpot = startCheckY;
                for (double y = startCheckY; y <= endY; ++y) {
                    final BlockState block = editSession.getBlock((int)x, (int)y, (int)z);
                    if (!block.getBlockType().getMaterial().isAir()) {
                        if (y != freeSpot) {
                            editSession.setBlock((int)x, (int)y, (int)z, BlockTypes.AIR.getDefaultState());
                            editSession.setBlock((int)x, (int)freeSpot, (int)z, block);
                        }
                        freeSpot = y + 1.0;
                    }
                }
            }
        }
    }
}
