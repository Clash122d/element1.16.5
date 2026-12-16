// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.MaskTraverser;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.session.ClipboardHolder;
import java.util.List;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.command.tool.brush.Brush;

record PopulateSchem(Mask mask, List<ClipboardHolder> clipboards, int rarity, boolean randomRotate) implements Brush {
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        new MaskTraverser(this.mask).reset(editSession);
        final int size2 = MathMan.roundInt(size);
        final CuboidRegion cuboid = new CuboidRegion(editSession.getWorld(), position.subtract(size2, size2, size2), position.add(size2, size2, size2));
        try {
            editSession.addSchems(cuboid, this.mask, this.clipboards, this.rarity, this.randomRotate);
        }
        catch (final WorldEditException e) {
            throw new RuntimeException(e);
        }
    }
}
