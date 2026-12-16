// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public interface HNSWVectorOptionalArgs extends FieldIndex
{
    HNSWVectorOptionalArgs initialCapacity(final int p0);
    
    HNSWVectorOptionalArgs m(final int p0);
    
    HNSWVectorOptionalArgs efConstruction(final int p0);
    
    HNSWVectorOptionalArgs efRuntime(final int p0);
    
    HNSWVectorOptionalArgs epsilon(final double p0);
}
