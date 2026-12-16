// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

public interface Vectorl
{
    Vectorl mul(final long p0);
    
    Vectorl div(final long p0);
    
    Vectorl pow(final long p0);
    
    Vectorl abs();
    
    Vectorl negate();
    
    double length();
    
    long lengthSquared();
    
    int getMinAxis();
    
    int getMaxAxis();
    
    long[] toArray();
    
    Vectori toInt();
    
    Vectorl toLong();
    
    Vectorf toFloat();
    
    Vectord toDouble();
}
