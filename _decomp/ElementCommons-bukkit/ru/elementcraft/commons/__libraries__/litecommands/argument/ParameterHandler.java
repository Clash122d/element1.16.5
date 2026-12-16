// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument;

import java.lang.reflect.Parameter;

public interface ParameterHandler
{
    default boolean canHandle(final Class<?> type, final Parameter parameter) {
        return parameter.getType().equals(type);
    }
    
    default boolean canHandleAssignableFrom(final Class<?> type, final Parameter parameter) {
        return parameter.getType().isAssignableFrom(type);
    }
}
