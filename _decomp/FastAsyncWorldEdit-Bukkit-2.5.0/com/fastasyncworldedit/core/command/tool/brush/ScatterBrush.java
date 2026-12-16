// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.fastasyncworldedit.core.math.BlockVectorSet;
import java.util.concurrent.ThreadLocalRandom;
import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import java.util.Collection;
import java.util.Arrays;
import com.sk89q.worldedit.function.visitor.BreadthFirstSearch;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import com.fastasyncworldedit.core.function.mask.RadiusMask;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.function.mask.SurfaceMask;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.fastasyncworldedit.core.function.mask.AdjacentAnyMask;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class ScatterBrush implements Brush
{
    private final int count;
    private final int distance;
    private Mask mask;
    private AdjacentAnyMask surface;
    
    public ScatterBrush(final int count, final int distance) {
        this.count = count;
        this.distance = distance;
    }
    
    public int getDistance() {
        return this.distance;
    }
    
    public int getCount() {
        return this.count;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        this.mask = editSession.getMask();
        if (this.mask == null) {
            this.mask = Masks.alwaysTrue();
        }
        this.surface = new SurfaceMask(editSession);
        final RadiusMask radius = new RadiusMask(0, (int)size);
        final int distance = Math.min((int)size, this.distance);
        final RecursiveVisitor visitor = new RecursiveVisitor(new MaskIntersection(new Mask[] { radius, this.surface }), function -> true, Integer.MAX_VALUE, editSession.getMinY(), editSession.getMaxY());
        visitor.visit(position);
        visitor.setDirections(Arrays.asList(BreadthFirstSearch.DIAGONAL_DIRECTIONS));
        Operations.completeBlindly(visitor);
        final BlockVectorSet visited = visitor.getVisited();
        int length = visited.size();
        if (size == 0.0) {
            length = 1;
            visited.add(position);
        }
        final LocalBlockVectorSet placed = new LocalBlockVectorSet();
        placed.setOffset(position.getX(), position.getZ());
        int maxFails = 1000;
        for (int i = 0; i < this.count; ++i) {
            final int index = ThreadLocalRandom.current().nextInt(length);
            final BlockVector3 pos = visited.get(index);
            if (pos != null && this.canApply(pos)) {
                final int x = pos.getBlockX();
                final int y = pos.getBlockY();
                final int z = pos.getBlockZ();
                if (placed.containsRadius(x, y, z, distance)) {
                    if (maxFails-- <= 0) {
                        break;
                    }
                    --i;
                }
                else {
                    placed.add(x, y, z);
                    this.apply(editSession, placed, pos, pattern, size);
                }
            }
        }
        this.finish(editSession, placed, position, pattern, size);
    }
    
    public void finish(final EditSession editSession, final LocalBlockVectorSet placed, final BlockVector3 pos, final Pattern pattern, final double size) {
    }
    
    public boolean canApply(final BlockVector3 pos) {
        return this.mask.test(pos);
    }
    
    public BlockVector3 getDirection(final BlockVector3 pt) {
        return this.surface.direction(pt);
    }
    
    public void apply(final EditSession editSession, final LocalBlockVectorSet placed, final BlockVector3 pt, final Pattern p, final double size) throws MaxChangedBlocksException {
        editSession.setBlock(pt, p);
    }
}
