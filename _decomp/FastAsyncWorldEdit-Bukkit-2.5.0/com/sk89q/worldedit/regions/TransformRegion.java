// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import java.util.Iterator;
import java.util.ArrayList;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.List;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.transform.Identity;
import javax.annotation.Nullable;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.math.transform.Transform;

public class TransformRegion extends AbstractRegion
{
    private final Region region;
    private Transform transform;
    
    public TransformRegion(final Region region, final Transform transform) {
        this(null, region, transform);
    }
    
    public TransformRegion(@Nullable final World world, final Region region, final Transform transform) {
        super(world);
        this.transform = new Identity();
        Preconditions.checkNotNull((Object)region);
        Preconditions.checkNotNull((Object)transform);
        this.region = region;
        this.transform = transform;
    }
    
    public Region getRegion() {
        return this.region;
    }
    
    public Transform getTransform() {
        return this.transform;
    }
    
    public void setTransform(final Transform transform) {
        Preconditions.checkNotNull((Object)transform);
        this.transform = transform;
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return this.transform.apply(this.region.getMinimumPoint().toVector3()).toBlockPoint();
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return this.transform.apply(this.region.getMaximumPoint().toVector3()).toBlockPoint();
    }
    
    @Override
    public Vector3 getCenter() {
        return this.transform.apply(this.region.getCenter());
    }
    
    @Override
    public long getVolume() {
        return this.region.getVolume();
    }
    
    @Override
    public int getWidth() {
        return this.getMaximumPoint().subtract(this.getMinimumPoint()).getBlockX() + 1;
    }
    
    @Override
    public int getHeight() {
        return this.getMaximumPoint().subtract(this.getMinimumPoint()).getBlockY() + 1;
    }
    
    @Override
    public int getLength() {
        return this.getMaximumPoint().subtract(this.getMinimumPoint()).getBlockZ() + 1;
    }
    
    @Override
    public void expand(final BlockVector3... changes) throws RegionOperationException {
        throw new RegionOperationException(Caption.of("worldedit.selection.transform.error.cannot-expand", new Object[0]));
    }
    
    @Override
    public void contract(final BlockVector3... changes) throws RegionOperationException {
        throw new RegionOperationException(Caption.of("worldedit.selection.transform.error.cannot-contract", new Object[0]));
    }
    
    @Override
    public void shift(final BlockVector3 change) throws RegionOperationException {
        throw new RegionOperationException(Caption.of("worldedit.selection.transform.error.cannot-change", new Object[0]));
    }
    
    @Override
    public boolean contains(final BlockVector3 position) {
        return this.region.contains(this.transform.inverse().apply(position.toVector3()).toBlockPoint());
    }
    
    @Override
    public List<BlockVector2> polygonize(final int maxPoints) {
        final List<BlockVector2> origPoints = this.region.polygonize(maxPoints);
        final List<BlockVector2> transformedPoints = new ArrayList<BlockVector2>();
        for (final BlockVector2 vector : origPoints) {
            transformedPoints.add(this.transform.apply(vector.toVector3(0.0)).toVector2().toBlockPoint());
        }
        return transformedPoints;
    }
    
    @Override
    public Iterator<BlockVector3> iterator() {
        final Iterator<BlockVector3> it = this.region.iterator();
        return new Iterator<BlockVector3>() {
            @Override
            public boolean hasNext() {
                return it.hasNext();
            }
            
            @Override
            public BlockVector3 next() {
                final BlockVector3 next = it.next();
                if (next != null) {
                    return TransformRegion.this.transform.apply(next.toVector3()).toBlockPoint();
                }
                return null;
            }
            
            @Override
            public void remove() {
                it.remove();
            }
        };
    }
}
