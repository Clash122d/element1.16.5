// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.function.mask.Mask;
import java.util.Iterator;
import com.sk89q.worldedit.function.visitor.BreadthFirstSearch;
import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.function.mask.SurfaceMask;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import com.sk89q.worldedit.EditSession;
import com.fastasyncworldedit.core.math.MutableBlockVector3;

public class ShatterBrush extends ScatterBrush
{
    private final MutableBlockVector3 mutable;
    
    public ShatterBrush(final int count) {
        super(count, 1);
        this.mutable = new MutableBlockVector3();
    }
    
    @Override
    public void apply(final EditSession editSession, final LocalBlockVectorSet placed, final BlockVector3 position, final Pattern p, final double size) throws MaxChangedBlocksException {
    }
    
    @Override
    public void finish(final EditSession editSession, final LocalBlockVectorSet placed, final BlockVector3 position, final Pattern pattern, final double size) {
        final int radius2 = (int)(size * size);
        final LocalBlockVectorSet[] frontiers = new LocalBlockVectorSet[placed.size()];
        final LocalBlockVectorSet[] frontiersVisited = new LocalBlockVectorSet[placed.size()];
        int i = 0;
        for (final BlockVector3 pos : placed) {
            final LocalBlockVectorSet set = new LocalBlockVectorSet();
            set.add(pos);
            frontiers[i] = set;
            frontiersVisited[i] = set.clone();
            ++i;
        }
        Mask mask = editSession.getMask();
        if (mask == null) {
            mask = Masks.alwaysTrue();
        }
        final Mask finalMask = mask;
        final SurfaceMask surfaceTest = new SurfaceMask(editSession);
        boolean notEmpty = true;
        LocalBlockVectorSet tmp = new LocalBlockVectorSet();
        while (notEmpty) {
            notEmpty = false;
            for (i = 0; i < frontiers.length; ++i) {
                final LocalBlockVectorSet frontier = frontiers[i];
                notEmpty |= !frontier.isEmpty();
                final LocalBlockVectorSet frontierVisited = frontiersVisited[i];
                final LocalBlockVectorSet finalTmp = tmp;
                frontier.forEach((x, y, z, index) -> {
                    if (ThreadLocalRandom.current().nextInt(2) == 0) {
                        finalTmp.add(x, y, z);
                        return;
                    }
                    else {
                        for (int i2 = 0; i2 < BreadthFirstSearch.DIAGONAL_DIRECTIONS.length; ++i2) {
                            final BlockVector3 direction = BreadthFirstSearch.DIAGONAL_DIRECTIONS[i2];
                            final int x2 = x + direction.getBlockX();
                            final int y2 = y + direction.getBlockY();
                            final int z2 = z + direction.getBlockZ();
                            final int dx = position.getBlockX() - x2;
                            final int dy = position.getBlockY() - y2;
                            final int dz = position.getBlockZ() - z2;
                            final int dSqr = dx * dx + dy * dy + dz * dz;
                            if (dSqr <= radius2) {
                                final BlockVector3 bv = this.mutable.setComponents(x2, y2, z2);
                                if (surfaceTest.test(bv) && finalMask.test(bv)) {
                                    if (!placed.add(x2, y2, z2)) {
                                        if (!frontierVisited.contains(x2, y2, z2)) {
                                            editSession.setBlock(x2, y2, z2, pattern);
                                        }
                                    }
                                    else {
                                        finalTmp.add(x2, y2, z2);
                                        frontierVisited.add(x2, y2, z2);
                                    }
                                }
                            }
                        }
                        return;
                    }
                });
                frontiers[i] = tmp;
                tmp = frontier;
                tmp.clear();
            }
        }
    }
}
