// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

public interface Vectori
{
    Vectori mul(final int p0);
    
    Vectori div(final int p0);
    
    Vectori pow(final int p0);
    
    Vectori abs();
    
    Vectori negate();
    
    float length();
    
    int lengthSquared();
    
    int getMinAxis();
    
    int getMaxAxis();
    
    int[] toArray();
    
    Vectori toInt();
    
    Vectorl toLong();
    
    Vectorf toFloat();
    
    Vectord toDouble();
}
