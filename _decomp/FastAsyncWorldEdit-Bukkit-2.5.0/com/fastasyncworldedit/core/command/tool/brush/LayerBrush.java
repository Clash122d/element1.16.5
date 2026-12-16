// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.MaxChangedBlocksException;
import java.util.Iterator;
import com.fastasyncworldedit.core.math.BlockVectorSet;
import com.fastasyncworldedit.core.function.mask.LayerBrushMask;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import java.util.Collection;
import com.sk89q.worldedit.function.visitor.BreadthFirstSearch;
import com.sk89q.worldedit.function.mask.MaskIntersection;
import com.fastasyncworldedit.core.function.mask.RadiusMask;
import com.sk89q.worldedit.function.mask.SolidBlockMask;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.function.mask.AdjacentAnyMask;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.BlockMask;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Arrays;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class LayerBrush implements Brush
{
    private final BlockState[] layers;
    private RecursiveVisitor visitor;
    
    public LayerBrush(final Pattern[] layers) {
        this.layers = Arrays.stream(layers).map(p -> p.applyBlock(BlockVector3.ZERO).toBlockState()).toArray(BlockState[]::new);
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern ignore, final double size) throws MaxChangedBlocksException {
        final AdjacentAnyMask adjacent = new AdjacentAnyMask(new BlockMask(editSession).add(BlockTypes.AIR, BlockTypes.CAVE_AIR, BlockTypes.VOID_AIR), editSession.getMinY(), editSession.getMaxY());
        final SolidBlockMask solid = new SolidBlockMask(editSession);
        final RadiusMask radius = new RadiusMask(0, (int)size);
        (this.visitor = new RecursiveVisitor(new MaskIntersection(new Mask[] { adjacent, solid, radius }), funcion -> true, Integer.MAX_VALUE, editSession.getMinY(), editSession.getMaxY())).visit(position);
        this.visitor.setDirections(Arrays.asList(BreadthFirstSearch.DIAGONAL_DIRECTIONS));
        Operations.completeBlindly(this.visitor);
        final BlockVectorSet visited = this.visitor.getVisited();
        BlockVector3 pos = null;
        this.visitor = new RecursiveVisitor(new LayerBrushMask(editSession, this.visitor, this.layers, adjacent), pos -> {
            final int depth = this.visitor.getDepth();
            final Pattern currentPattern = this.layers[depth];
            return currentPattern.apply(editSession, pos, pos);
        }, this.layers.length - 1, editSession.getMinY(), editSession.getMaxY());
        final Iterator<BlockVector3> iterator = visited.iterator();
        while (iterator.hasNext()) {
            pos = iterator.next();
            this.visitor.visit(pos);
        }
        Operations.completeBlindly(this.visitor);
        this.visitor = null;
    }
}
