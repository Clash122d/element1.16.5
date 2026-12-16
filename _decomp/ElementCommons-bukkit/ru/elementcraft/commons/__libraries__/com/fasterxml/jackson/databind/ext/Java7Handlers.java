// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ext;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;

public abstract class Java7Handlers
{
    private static final Java7Handlers IMPL;
    
    public static Java7Handlers instance() {
        return Java7Handlers.IMPL;
    }
    
    public abstract Class<?> getClassJavaNioFilePath();
    
    public abstract JsonDeserializer<?> getDeserializerForJavaNioFilePath(final Class<?> p0);
    
    public abstract JsonSerializer<?> getSerializerForJavaNioFilePath(final Class<?> p0);
    
    static {
        IMPL = new Java7HandlersImpl();
    }
}
