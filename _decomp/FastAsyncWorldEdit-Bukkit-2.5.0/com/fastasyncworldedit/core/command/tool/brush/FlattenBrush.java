// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.fastasyncworldedit.core.math.heightmap.HeightMap;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.fastasyncworldedit.core.math.heightmap.ScalableHeightMap;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.io.InputStream;

public class FlattenBrush extends HeightBrush
{
    public FlattenBrush(final InputStream stream, final int rotation, final double yscale, final boolean layers, final boolean smooth, final Clipboard clipboard, final ScalableHeightMap.Shape shape, final int minY, final int maxY) {
        super(stream, rotation, yscale, layers, smooth, clipboard, shape, minY, maxY);
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double sizeDouble) throws MaxChangedBlocksException {
        final int size = (int)sizeDouble;
        Mask mask = editSession.getMask();
        if (mask == Masks.alwaysTrue() || mask == Masks.alwaysTrue2D()) {
            mask = null;
        }
        final HeightMap map = this.getHeightMap();
        map.setSize(size);
        map.perform(editSession, mask, position, size, this.rotation, this.yscale, this.smooth, true, this.layers);
    }
}
