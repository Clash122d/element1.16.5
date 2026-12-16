// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.visitor.BreadthFirstSearch;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;

public class LayerBrushMask extends AbstractExtentMask
{
    private final EditSession editSession;
    private final RecursiveVisitor visitor;
    private final BlockState[] layers;
    private final MutableBlockVector3 mutable;
    private final Mask adjacent;
    
    public LayerBrushMask(final EditSession editSession, final RecursiveVisitor visitor, final BlockState[] layers, final Mask adjacent) {
        super(editSession);
        this.mutable = new MutableBlockVector3();
        this.editSession = editSession;
        this.visitor = visitor;
        this.layers = layers;
        this.adjacent = adjacent;
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        return this.test(vector);
    }
    
    @Override
    public boolean test(final BlockVector3 pos) {
        final int depth = (this.visitor.getDepth() + 1) % this.layers.length;
        if (depth > 1) {
            boolean found = false;
            final BlockState previous = this.layers[depth - 1];
            final BlockState previous2 = this.layers[depth - 2];
            final BlockVector3[] default_DIRECTIONS = BreadthFirstSearch.DEFAULT_DIRECTIONS;
            final int length = default_DIRECTIONS.length;
            int i = 0;
            while (i < length) {
                final BlockVector3 dir = default_DIRECTIONS[i];
                this.mutable.setComponents(pos.getBlockX() + dir.getBlockX(), pos.getBlockY() + dir.getBlockY(), pos.getBlockZ() + dir.getBlockZ());
                if (this.visitor.isVisited(this.mutable) && this.editSession.getBlock(this.mutable.getBlockX(), this.mutable.getBlockY(), this.mutable.getBlockZ()) == previous) {
                    this.mutable.setComponents(pos.getBlockX() + dir.getBlockX() * 2, pos.getBlockY() + dir.getBlockY() * 2, pos.getBlockZ() + dir.getBlockZ() * 2);
                    if (this.visitor.isVisited(this.mutable) && this.editSession.getBlock(this.mutable.getBlockX(), this.mutable.getBlockY(), this.mutable.getBlockZ()) == previous2) {
                        found = true;
                        break;
                    }
                    return false;
                }
                else {
                    ++i;
                }
            }
            if (!found) {
                return false;
            }
        }
        return !this.adjacent.test(pos);
    }
    
    @Override
    public Mask copy() {
        return new LayerBrushMask(this.editSession, this.visitor, this.layers.clone(), this.adjacent.copy());
    }
}
