// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.rtree;

import java.util.Arrays;

final class DefaultSpatial implements Spatial
{
    private final long id;
    private final float[] minMax;
    
    public DefaultSpatial(final long id, final float... minMax) {
        this.id = id;
        this.minMax = minMax;
    }
    
    private DefaultSpatial(final long id, final DefaultSpatial defaultSpatial) {
        this.id = id;
        this.minMax = defaultSpatial.minMax.clone();
    }
    
    @Override
    public float min(final int n) {
        return this.minMax[n + n];
    }
    
    @Override
    public void setMin(final int n, final float n2) {
        this.minMax[n + n] = n2;
    }
    
    @Override
    public float max(final int n) {
        return this.minMax[n + n + 1];
    }
    
    @Override
    public void setMax(final int n, final float n2) {
        this.minMax[n + n + 1] = n2;
    }
    
    @Override
    public Spatial clone(final long n) {
        return new DefaultSpatial(n, this);
    }
    
    @Override
    public long getId() {
        return this.id;
    }
    
    @Override
    public boolean isNull() {
        return this.minMax.length == 0;
    }
    
    @Override
    public boolean equalsIgnoringId(final Spatial spatial) {
        return Arrays.equals(this.minMax, ((DefaultSpatial)spatial).minMax);
    }
}
