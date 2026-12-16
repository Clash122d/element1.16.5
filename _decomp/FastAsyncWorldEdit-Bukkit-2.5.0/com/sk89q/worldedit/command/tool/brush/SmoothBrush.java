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
import com.sk89q.worldedit.math.convolution.HeightMap;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import javax.annotation.Nullable;
import com.sk89q.worldedit.function.mask.Mask;

public class SmoothBrush implements Brush
{
    private final Mask mask;
    private final int iterations;
    
    public SmoothBrush(final int iterations) {
        this(iterations, null);
    }
    
    public SmoothBrush(final int iterations, @Nullable final Mask mask) {
        this.iterations = iterations;
        this.mask = mask;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final Vector3 posDouble = position.toVector3();
        final Location min = new Location(editSession.getWorld(), posDouble.subtract(size, size, size));
        final BlockVector3 max = posDouble.add(size, size + 10.0, size).toBlockPoint();
        final Region region = new CuboidRegion(editSession.getWorld(), min.toVector().toBlockPoint(), max);
        final HeightMap heightMap = new HeightMap(editSession, region, this.mask);
        final HeightMapFilter filter = new HeightMapFilter(new GaussianKernel(5, 1.0));
        heightMap.applyFilter(filter, this.iterations);
    }
}
