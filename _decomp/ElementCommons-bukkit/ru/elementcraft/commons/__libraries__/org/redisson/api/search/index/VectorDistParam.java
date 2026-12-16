// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public interface VectorDistParam<T>
{
    T distance(final DistanceMetric p0);
    
    public enum DistanceMetric
    {
        L2, 
        IP, 
        COSINE;
    }
}
