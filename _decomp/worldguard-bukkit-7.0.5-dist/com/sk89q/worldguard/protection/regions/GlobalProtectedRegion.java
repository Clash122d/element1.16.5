// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.regions;

import java.awt.geom.Area;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.List;
import com.sk89q.worldedit.math.BlockVector3;

public class GlobalProtectedRegion extends ProtectedRegion
{
    public GlobalProtectedRegion(final String id) {
        this(id, false);
    }
    
    public GlobalProtectedRegion(final String id, final boolean transientRegion) {
        super(id, transientRegion);
        this.min = BlockVector3.ZERO;
        this.max = BlockVector3.ZERO;
    }
    
    @Override
    public boolean isPhysicalArea() {
        return false;
    }
    
    @Override
    public List<BlockVector2> getPoints() {
        final List<BlockVector2> pts = new ArrayList<BlockVector2>();
        pts.add(BlockVector2.at(this.min.getBlockX(), this.min.getBlockZ()));
        return pts;
    }
    
    @Override
    public int volume() {
        return 0;
    }
    
    @Override
    public boolean contains(final BlockVector3 pt) {
        return false;
    }
    
    @Override
    public RegionType getType() {
        return RegionType.GLOBAL;
    }
    
    @Override
    public List<ProtectedRegion> getIntersectingRegions(final Collection<ProtectedRegion> regions) {
        return Collections.emptyList();
    }
    
    @Override
    Area toArea() {
        return null;
    }
}
