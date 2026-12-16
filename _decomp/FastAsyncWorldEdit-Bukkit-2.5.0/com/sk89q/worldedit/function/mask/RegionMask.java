// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector3;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.regions.Region;

public class RegionMask extends AbstractMask
{
    private Region region;
    
    public RegionMask(final Region region) {
        this.setRegion(region);
    }
    
    public Region getRegion() {
        return this.region;
    }
    
    public void setRegion(final Region region) {
        Preconditions.checkNotNull((Object)region);
        this.region = region;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return this.region.contains(vector);
    }
    
    @Nullable
    @Override
    public Mask2D toMask2D() {
        return null;
    }
    
    @Override
    public Mask copy() {
        return new RegionMask(this.region.clone());
    }
    
    @Override
    public Mask optimize() {
        if (this.region.isGlobal()) {
            return Masks.alwaysTrue();
        }
        return this;
    }
}
