// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.wrapper;

import java.util.HashMap;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.NBTHandler;
import java.util.Map;

public interface NBTProxy
{
    public static final Map<Class<?>, NBTHandler<Object>> handlers = new HashMap<Class<?>, NBTHandler<Object>>();
    
    default void init() {
    }
    
    default Casing getCasing() {
        return Casing.PascalCase;
    }
    
    default <T> NBTHandler<T> getHandler(final Class<T> clazz) {
        return (NBTHandler)NBTProxy.handlers.get(clazz);
    }
    
    default Collection<NBTHandler<Object>> getHandlers() {
        return NBTProxy.handlers.values();
    }
    
    default <T> void registerHandler(final Class<T> clazz, final NBTHandler<T> handler) {
        NBTProxy.handlers.put(clazz, (NBTHandler<Object>)handler);
    }
}
