// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

import java.util.Collections;
import java.lang.reflect.Method;
import org.bukkit.configuration.serialization.ConfigurationSerialization;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import java.util.HashMap;
import java.util.Map;

final class DefaultSerializor<T> implements Serializor<T, Object>
{
    private static final Map<Class<?>, Class<?>> primitiveToWrapperMap;
    
    static {
        (primitiveToWrapperMap = new HashMap<Class<?>, Class<?>>()).put(Integer.TYPE, Integer.class);
        DefaultSerializor.primitiveToWrapperMap.put(Boolean.TYPE, Boolean.class);
        DefaultSerializor.primitiveToWrapperMap.put(Long.TYPE, Long.class);
        DefaultSerializor.primitiveToWrapperMap.put(Double.TYPE, Double.class);
        DefaultSerializor.primitiveToWrapperMap.put(Float.TYPE, Float.class);
        DefaultSerializor.primitiveToWrapperMap.put(Byte.TYPE, Byte.class);
        DefaultSerializor.primitiveToWrapperMap.put(Short.TYPE, Short.class);
    }
    
    @Override
    public Object serialize(final Object object) {
        if (object instanceof ConfigurationSerializable || object instanceof Iterable) {
            return object;
        }
        return String.valueOf(object);
    }
    
    @Override
    public T deserialize(final Object serialized, final Class<T> anothertype) throws IllegalPropertyValueException {
        try {
            if (String.class.isAssignableFrom(anothertype)) {
                return (T)serialized;
            }
            if (ConfigurationSerializable.class.isAssignableFrom(anothertype)) {
                if (serialized instanceof ConfigurationSerializable) {
                    return (T)serialized;
                }
                return (T)ConfigurationSerialization.deserializeObject((Map)serialized);
            }
            else {
                if (Iterable.class.isAssignableFrom(anothertype) && serialized instanceof Iterable) {
                    return (T)serialized;
                }
                Class<?> type;
                if (DefaultSerializor.primitiveToWrapperMap.containsKey(anothertype)) {
                    type = DefaultSerializor.primitiveToWrapperMap.get(anothertype);
                }
                else {
                    type = anothertype;
                }
                final Method valueOf = type.getMethod("valueOf", String.class);
                return (T)valueOf.invoke(null, serialized);
            }
        }
        catch (final Exception e) {
            throw new IllegalPropertyValueException(e);
        }
    }
    
    public static final Map<Class<?>, Class<?>> getPrimitiveToWrapperMap() {
        return Collections.unmodifiableMap((Map<? extends Class<?>, ? extends Class<?>>)DefaultSerializor.primitiveToWrapperMap);
    }
}
