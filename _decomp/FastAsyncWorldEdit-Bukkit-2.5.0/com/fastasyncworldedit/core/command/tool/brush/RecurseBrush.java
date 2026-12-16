// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.RegionFunction;
import com.fastasyncworldedit.core.function.visitor.DFSRecursiveVisitor;
import com.fastasyncworldedit.core.function.mask.RadiusMask;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.block.BlockReplace;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.command.tool.brush.Brush;

record RecurseBrush(boolean dfs) implements Brush {
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern to, final double size) throws MaxChangedBlocksException {
        Mask mask = editSession.getMask();
        if (mask == null) {
            mask = Masks.alwaysTrue();
        }
        final int radius = (int)size;
        final BlockState block = editSession.getBlock(position);
        if (block.getBlockType().getMaterial().isAir()) {
            return;
        }
        final BlockReplace replace = new BlockReplace(editSession, to);
        editSession.setMask(null);
        final int maxY = editSession.getMaxY();
        if (this.dfs) {
            final Mask radMask = new RadiusMask(0, (int)size);
            final DFSRecursiveVisitor visitor = new DFSRecursiveVisitor(mask, replace, Integer.MAX_VALUE, Integer.MAX_VALUE) {
                @Override
                public boolean isVisitable(final BlockVector3 from, final BlockVector3 to) {
                    final int y = to.getBlockY();
                    return y < maxY && radMask.test(to) && super.isVisitable(from, to);
                }
            };
            visitor.visit(position);
            Operations.completeBlindly(visitor);
        }
        else {
            final RecursiveVisitor visitor2 = new RecursiveVisitor(mask, replace, radius, editSession.getMinY(), editSession.getMaxY()) {
                public boolean isVisitable(final BlockVector3 from, final BlockVector3 to) {
                    final int y = to.getBlockY();
                    return y < this.maxY && super.isVisitable(from, to);
                }
            };
            visitor2.visit(position);
            Operations.completeBlindly(visitor2);
        }
    }
}
