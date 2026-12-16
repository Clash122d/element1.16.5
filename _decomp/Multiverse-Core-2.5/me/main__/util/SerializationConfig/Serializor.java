// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

public interface Serializor<T, U>
{
    U serialize(final T p0);
    
    T deserialize(final U p0, final Class<T> p1) throws IllegalPropertyValueException;
}
