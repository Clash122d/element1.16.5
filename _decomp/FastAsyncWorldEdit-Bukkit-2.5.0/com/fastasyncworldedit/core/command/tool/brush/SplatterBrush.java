// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import java.util.Collection;
import java.util.Arrays;
import com.sk89q.worldedit.function.visitor.BreadthFirstSearch;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.function.mask.SplatterBrushMask;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.function.mask.SurfaceMask;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import com.sk89q.worldedit.EditSession;

public class SplatterBrush extends ScatterBrush
{
    private final boolean solid;
    private final int recursion;
    
    public SplatterBrush(final int count, final int distance, final boolean solid) {
        super(count, 1);
        this.recursion = distance;
        this.solid = solid;
    }
    
    @Override
    public void apply(final EditSession editSession, final LocalBlockVectorSet placed, final BlockVector3 position, final Pattern p, final double size) throws MaxChangedBlocksException {
        Pattern finalPattern;
        if (this.solid) {
            finalPattern = p.applyBlock(position);
        }
        else {
            finalPattern = p;
        }
        final int size2 = (int)(size * size);
        final SurfaceMask surface = new SurfaceMask(editSession);
        final RecursiveVisitor visitor = new RecursiveVisitor(new SplatterBrushMask(editSession, position, size2, surface, placed), vector -> editSession.setBlock(vector, finalPattern), this.recursion, editSession.getMinY(), editSession.getMaxY());
        visitor.setMaxBranch(2);
        visitor.setDirections(Arrays.asList(BreadthFirstSearch.DIAGONAL_DIRECTIONS));
        visitor.visit(position);
        Operations.completeBlindly(visitor);
    }
}
