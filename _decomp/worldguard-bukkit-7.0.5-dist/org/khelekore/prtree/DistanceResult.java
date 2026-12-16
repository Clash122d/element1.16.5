// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

public class DistanceResult<T>
{
    private final T t;
    private final double dist;
    
    public DistanceResult(final T t, final double dist) {
        this.t = t;
        this.dist = dist;
    }
    
    public T get() {
        return this.t;
    }
    
    public double getDistance() {
        return this.dist;
    }
}
