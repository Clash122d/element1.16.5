// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.visitor.BreadthFirstSearch;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class SurfaceRandomOffsetPattern extends AbstractPattern
{
    private final Pattern pattern;
    private final int moves;
    private final int minY;
    private final int maxY;
    private final MutableBlockVector3 cur;
    private final MutableBlockVector3[] buffer;
    private final MutableBlockVector3[] allowed;
    
    public SurfaceRandomOffsetPattern(final Pattern pattern, final int distance, final int minY, final int maxY) {
        this.pattern = pattern;
        this.minY = minY;
        this.maxY = maxY;
        this.moves = Math.min(255, distance);
        this.cur = new MutableBlockVector3();
        this.buffer = new MutableBlockVector3[BreadthFirstSearch.DIAGONAL_DIRECTIONS.length];
        for (int i = 0; i < this.buffer.length; ++i) {
            this.buffer[i] = new MutableBlockVector3();
        }
        this.allowed = new MutableBlockVector3[this.buffer.length];
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        return super.apply(extent, get, set);
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        return this.pattern.applyBlock(this.travel(position));
    }
    
    private BlockVector3 travel(final BlockVector3 pos) {
        this.cur.setComponents(pos);
        for (int move = 0; move < this.moves; ++move) {
            int index = 0;
            for (int i = 0; i < this.allowed.length; ++i) {
                final MutableBlockVector3 next = this.buffer[i];
                final BlockVector3 dir = BreadthFirstSearch.DIAGONAL_DIRECTIONS[i];
                next.setComponents(this.cur.getBlockX() + dir.getBlockX(), this.cur.getBlockY() + dir.getBlockY(), this.cur.getBlockZ() + dir.getBlockZ());
                if (this.allowed(next)) {
                    this.allowed[index++] = next;
                }
            }
            if (index == 0) {
                return this.cur;
            }
            final MutableBlockVector3 next = this.allowed[ThreadLocalRandom.current().nextInt(index)];
            this.cur.setComponents(next.getBlockX(), next.getBlockY(), next.getBlockZ());
        }
        return this.cur;
    }
    
    private boolean allowed(final BlockVector3 bv) {
        final MutableBlockVector3 v = new MutableBlockVector3(bv);
        final BaseBlock block = this.pattern.applyBlock(bv);
        if (!block.getBlockType().getMaterial().isMovementBlocker()) {
            return false;
        }
        final int x = v.getBlockX();
        final int y = v.getBlockY();
        final int z = v.getBlockZ();
        v.mutY(y + 1);
        if (y < this.maxY && this.canPassthrough(v)) {
            v.mutY(y);
            return true;
        }
        v.mutY(y - 1);
        if (y > this.minY && this.canPassthrough(v)) {
            v.mutY(y);
            return true;
        }
        v.mutY(y);
        v.mutX(x + 1);
        if (this.canPassthrough(v)) {
            v.mutX(x);
            return true;
        }
        v.mutX(x - 1);
        if (this.canPassthrough(v)) {
            v.mutX(x);
            return true;
        }
        v.mutX(x);
        v.mutZ(z + 1);
        if (this.canPassthrough(v)) {
            v.mutZ(z);
            return true;
        }
        v.mutZ(z - 1);
        if (this.canPassthrough(v)) {
            v.mutZ(z);
            return true;
        }
        v.mutZ(z);
        return false;
    }
    
    private boolean canPassthrough(final BlockVector3 v) {
        final BaseBlock block = this.pattern.applyBlock(v);
        return !block.getBlockType().getMaterial().isMovementBlocker();
    }
}
