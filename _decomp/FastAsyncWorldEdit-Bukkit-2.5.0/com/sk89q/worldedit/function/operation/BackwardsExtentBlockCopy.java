// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.operation;

import java.util.List;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.WorldEditException;
import java.util.Iterator;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.function.visitor.RegionVisitor;

public class BackwardsExtentBlockCopy extends RegionVisitor implements Operation
{
    private final Region region;
    private final Transform transform;
    private final RegionFunction function;
    private final BlockVector3 origin;
    private int affected;
    private final MutableBlockVector3 mutBV3;
    private final MutableVector3 mutV3;
    
    BackwardsExtentBlockCopy(final Region region, final BlockVector3 origin, final Transform transform, final RegionFunction function) {
        super(region, function);
        this.affected = 0;
        this.mutBV3 = new MutableBlockVector3();
        this.mutV3 = new MutableVector3();
        this.region = region;
        this.transform = transform;
        this.function = function;
        this.origin = origin;
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        final CuboidRegion destRegion = this.transform(this.transform, this.region);
        final Transform inverse = this.transform.inverse();
        for (final BlockVector3 pt : destRegion) {
            final BlockVector3 copyFrom = this.transform(inverse, pt);
            if (this.region.contains(copyFrom) && this.function.apply(pt)) {
                ++this.affected;
            }
        }
        return null;
    }
    
    private CuboidRegion transform(final Transform transform, final Region region) {
        BlockVector3 min = BlockVector3.at(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
        BlockVector3 max = BlockVector3.at(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        final BlockVector3 pos1 = region.getMinimumPoint();
        final BlockVector3 pos2 = region.getMaximumPoint();
        for (final int x : new int[] { pos1.getBlockX(), pos2.getBlockX() }) {
            for (final int y : new int[] { pos1.getBlockY(), pos2.getBlockY() }) {
                for (final int z : new int[] { pos1.getBlockZ(), pos2.getBlockZ() }) {
                    final BlockVector3 pt = this.transform(transform, BlockVector3.at(x, y, z));
                    min = min.getMinimum(pt);
                    max = max.getMaximum(pt);
                }
            }
        }
        return new CuboidRegion(min, max);
    }
    
    private BlockVector3 transform(final Transform transform, final BlockVector3 pt) {
        this.mutV3.mutX(pt.getBlockX() - this.origin.getBlockX());
        this.mutV3.mutY(pt.getBlockY() - this.origin.getBlockY());
        this.mutV3.mutZ(pt.getBlockZ() - this.origin.getBlockZ());
        final Vector3 tmp = transform.apply(this.mutV3);
        this.mutBV3.mutX(tmp.getBlockX() + this.origin.getBlockX());
        this.mutBV3.mutY(tmp.getBlockY() + this.origin.getBlockY());
        this.mutBV3.mutZ(tmp.getBlockZ() + this.origin.getBlockZ());
        return this.mutBV3;
    }
    
    @Override
    public int getAffected() {
        return this.affected;
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public void addStatusMessages(final List<String> messages) {
    }
}
