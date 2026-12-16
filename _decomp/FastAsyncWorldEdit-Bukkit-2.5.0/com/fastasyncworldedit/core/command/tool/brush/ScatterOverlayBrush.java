// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import com.sk89q.worldedit.EditSession;

public class ScatterOverlayBrush extends ScatterBrush
{
    public ScatterOverlayBrush(final int count, final int distance) {
        super(count, distance);
    }
    
    @Override
    public void apply(final EditSession editSession, final LocalBlockVectorSet placed, final BlockVector3 pt, final Pattern p, final double size) throws MaxChangedBlocksException {
        final int x = pt.getBlockX();
        final int y = pt.getBlockY();
        final int z = pt.getBlockZ();
        BlockVector3 dir = this.getDirection(pt);
        Label_0124: {
            if (dir == null) {
                final MutableBlockVector3 mut = new MutableBlockVector3(pt);
                for (int yy = 0; yy < size; ++yy) {
                    if ((dir = this.getDirection(mut.mutY(y + yy))) != null) {
                        break Label_0124;
                    }
                }
                for (int yy = 0; yy > -size; --yy) {
                    if ((dir = this.getDirection(mut.mutY(y - yy))) != null) {
                        break Label_0124;
                    }
                }
                return;
            }
        }
        editSession.setBlock(x + dir.getBlockX(), y + dir.getBlockY(), z + dir.getBlockZ(), p);
    }
}
