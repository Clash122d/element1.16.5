// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

public interface Vectorf
{
    Vectorf mul(final float p0);
    
    Vectorf div(final float p0);
    
    Vectorf pow(final float p0);
    
    Vectorf ceil();
    
    Vectorf floor();
    
    Vectorf round();
    
    Vectorf abs();
    
    Vectorf negate();
    
    float length();
    
    float lengthSquared();
    
    Vectorf normalize();
    
    int getMinAxis();
    
    int getMaxAxis();
    
    float[] toArray();
    
    Vectori toInt();
    
    Vectorl toLong();
    
    Vectorf toFloat();
    
    Vectord toDouble();
}
