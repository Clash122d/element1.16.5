// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.partitioning;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Point;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.Space;

public class BoundaryProjection<S extends Space>
{
    private final Point<S> original;
    private final Point<S> projected;
    private final double offset;
    
    public BoundaryProjection(final Point<S> original, final Point<S> projected, final double offset) {
        this.original = original;
        this.projected = projected;
        this.offset = offset;
    }
    
    public Point<S> getOriginal() {
        return this.original;
    }
    
    public Point<S> getProjected() {
        return this.projected;
    }
    
    public double getOffset() {
        return this.offset;
    }
}
