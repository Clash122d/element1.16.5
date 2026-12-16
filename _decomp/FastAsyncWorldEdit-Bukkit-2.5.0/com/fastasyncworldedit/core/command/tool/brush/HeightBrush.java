// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.mask.Masks;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import java.util.concurrent.ThreadLocalRandom;
import com.fastasyncworldedit.core.math.heightmap.RotatableHeightMap;
import java.io.IOException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.math.heightmap.ScalableHeightMap;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.io.InputStream;
import com.fastasyncworldedit.core.math.heightmap.HeightMap;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class HeightBrush implements Brush
{
    private HeightMap heightMap;
    private boolean randomRotate;
    public final int rotation;
    public final double yscale;
    public final boolean layers;
    public final boolean smooth;
    
    public HeightBrush(final InputStream stream, final int rotation, final double yscale, final boolean layers, final boolean smooth, final Clipboard clipboard, final int minY, final int maxY) {
        this(stream, rotation, yscale, layers, smooth, clipboard, ScalableHeightMap.Shape.CONE, minY, maxY);
    }
    
    public HeightBrush(final InputStream stream, final int rotation, final double yscale, final boolean layers, final boolean smooth, final Clipboard clipboard, final ScalableHeightMap.Shape shape, final int minY, final int maxY) {
        this.rotation = rotation / 90 % 4;
        this.yscale = yscale;
        this.layers = layers;
        this.smooth = smooth;
        if (stream != null) {
            try {
                this.heightMap = ScalableHeightMap.fromPNG(stream);
                return;
            }
            catch (final IOException e) {
                throw new FaweException(Caption.of("fawe.worldedit.brush.brush.height.invalid", new Object[0]));
            }
        }
        if (clipboard != null) {
            this.heightMap = ScalableHeightMap.fromClipboard(clipboard, minY, maxY);
        }
        else {
            this.heightMap = ScalableHeightMap.fromShape(shape);
        }
    }
    
    public HeightMap getHeightMap() {
        if (this.randomRotate) {
            if (!(this.heightMap instanceof RotatableHeightMap)) {
                this.heightMap = new RotatableHeightMap(this.heightMap);
            }
            final RotatableHeightMap rotatable = (RotatableHeightMap)this.heightMap;
            rotatable.rotate(ThreadLocalRandom.current().nextInt(360));
        }
        return this.heightMap;
    }
    
    public void setRandomRotate(final boolean randomRotate) {
        this.randomRotate = randomRotate;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double sizeDouble) throws MaxChangedBlocksException {
        final int size = (int)sizeDouble;
        final HeightMap map = this.getHeightMap();
        map.setSize(size);
        Mask mask = editSession.getMask();
        if (mask == Masks.alwaysTrue() || mask == Masks.alwaysTrue2D()) {
            mask = null;
        }
        map.perform(editSession, mask, position, size, this.rotation, this.yscale, this.smooth, false, this.layers);
    }
}
