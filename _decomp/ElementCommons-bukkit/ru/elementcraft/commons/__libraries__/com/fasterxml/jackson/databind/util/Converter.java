// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.TypeFactory;

public interface Converter<IN, OUT>
{
    OUT convert(final IN p0);
    
    JavaType getInputType(final TypeFactory p0);
    
    JavaType getOutputType(final TypeFactory p0);
    
    public abstract static class None implements Converter<Object, Object>
    {
    }
}
