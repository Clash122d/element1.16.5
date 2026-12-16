// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.convolution.Kernel;
import com.sk89q.worldedit.math.convolution.HeightMapFilter;
import com.sk89q.worldedit.math.convolution.GaussianKernel;
import com.sk89q.worldedit.math.convolution.SnowHeightMap;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import javax.annotation.Nullable;
import com.sk89q.worldedit.function.mask.Mask;

public class SnowSmoothBrush implements Brush
{
    private final Mask mask;
    private final int iterations;
    private final int snowBlockLayer;
    
    public SnowSmoothBrush(final int iterations) {
        this(iterations, null);
    }
    
    public SnowSmoothBrush(final int iterations, @Nullable final Mask mask) {
        this(iterations, 1, mask);
    }
    
    public SnowSmoothBrush(final int iterations, final int snowBlockLayer, @Nullable final Mask mask) {
        this.iterations = iterations;
        this.mask = mask;
        this.snowBlockLayer = snowBlockLayer;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final Vector3 posDouble = position.toVector3();
        final BlockVector3 min = posDouble.subtract(size, size, size).toBlockPoint();
        final BlockVector3 max = posDouble.add(size, size + 10.0, size).toBlockPoint();
        final Region region = new CuboidRegion(editSession.getWorld(), min, max);
        final SnowHeightMap heightMap = new SnowHeightMap(editSession, region, this.mask);
        final HeightMapFilter filter = new HeightMapFilter(new GaussianKernel(10, 1.0));
        final float[] data = heightMap.applyFilter(filter, this.iterations);
        heightMap.applyChanges(data, this.snowBlockLayer);
    }
}
