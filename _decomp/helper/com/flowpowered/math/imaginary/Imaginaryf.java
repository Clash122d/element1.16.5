// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.imaginary;

public interface Imaginaryf
{
    Imaginaryf mul(final float p0);
    
    Imaginaryf div(final float p0);
    
    Imaginaryf conjugate();
    
    Imaginaryf invert();
    
    float length();
    
    float lengthSquared();
    
    Imaginaryf normalize();
    
    Imaginaryf toFloat();
    
    Imaginaryd toDouble();
}
