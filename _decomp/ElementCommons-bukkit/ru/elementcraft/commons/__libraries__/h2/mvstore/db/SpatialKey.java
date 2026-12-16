// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.mvstore.rtree.Spatial;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public class SpatialKey extends Value implements Spatial
{
    private final long id;
    private final float[] minMax;
    
    public SpatialKey(final long id, final float... minMax) {
        this.id = id;
        this.minMax = minMax;
    }
    
    public SpatialKey(final long id, final SpatialKey spatialKey) {
        this.id = id;
        this.minMax = spatialKey.minMax.clone();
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
        return new SpatialKey(n, this);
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
    public String toString() {
        return this.getString();
    }
    
    @Override
    public int hashCode() {
        return (int)(this.id >>> 32 ^ this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SpatialKey)) {
            return false;
        }
        final SpatialKey spatialKey = (SpatialKey)o;
        return this.id == spatialKey.id && this.equalsIgnoringId(spatialKey);
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean equalsIgnoringId(final Spatial spatial) {
        return Arrays.equals(this.minMax, ((SpatialKey)spatial).minMax);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        sb.append(this.id).append(": (");
        for (int i = 0; i < this.minMax.length; i += 2) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(this.minMax[i]).append('/').append(this.minMax[i + 1]);
        }
        sb.append(")");
        return sb;
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_GEOMETRY;
    }
    
    @Override
    public int getValueType() {
        return 37;
    }
    
    @Override
    public String getString() {
        return this.getTraceSQL();
    }
}
