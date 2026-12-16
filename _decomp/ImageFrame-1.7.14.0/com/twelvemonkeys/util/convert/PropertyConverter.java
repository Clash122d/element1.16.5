// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

public interface PropertyConverter
{
    Object toObject(final String p0, final Class p1, final String p2) throws ConversionException;
    
    String toString(final Object p0, final String p1) throws ConversionException;
}
