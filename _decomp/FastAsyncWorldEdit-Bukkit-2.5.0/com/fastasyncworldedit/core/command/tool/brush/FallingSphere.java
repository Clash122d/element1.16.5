// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class FallingSphere implements Brush
{
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final int px = position.getBlockX();
        final int py = position.getBlockY();
        final int pz = position.getBlockZ();
        final int maxY = editSession.getMaxY();
        final int minY = editSession.getMinY();
        final int radius = (int)Math.round(size);
        final int radiusSqr = (int)Math.round(size * size);
        for (int z = -radius; z <= radius; ++z) {
            final int zz = z * z;
            final int az = pz + z;
            final int remaining = radiusSqr - zz;
            for (int xRadius = MathMan.usqrt(remaining), x = -xRadius; x <= xRadius; ++x) {
                final int xx = x * x;
                final int ax = px + x;
                final int remainingY = remaining - xx;
                if (remainingY >= 0) {
                    final int yRadius = MathMan.usqrt(remainingY);
                    int startY = Math.max(minY, py - yRadius);
                    int endY = Math.min(maxY, py + yRadius);
                    final int heightY = editSession.getHighestTerrainBlock(ax, az, editSession.getMinY(), endY);
                    if (heightY < startY) {
                        final int diff = startY - heightY;
                        startY -= diff;
                        endY -= diff;
                    }
                    for (int y = startY; y <= heightY; ++y) {
                        editSession.setBlock(ax, y, az, pattern);
                    }
                    for (int y = heightY + 1; y <= endY; ++y) {
                        editSession.setBlock(ax, y, az, pattern);
                    }
                }
            }
        }
    }
}
