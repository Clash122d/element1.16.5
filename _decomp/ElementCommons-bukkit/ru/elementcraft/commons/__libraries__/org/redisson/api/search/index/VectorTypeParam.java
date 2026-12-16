// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public interface VectorTypeParam<T>
{
    VectorDimParam<T> type(final Type p0);
    
    public enum Type
    {
        FLOAT32, 
        FLOAT64;
    }
}
