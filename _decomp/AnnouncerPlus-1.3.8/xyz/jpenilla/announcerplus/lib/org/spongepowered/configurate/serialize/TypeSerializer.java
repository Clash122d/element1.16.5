// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationOptions;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.util.CheckedFunction;
import java.util.function.Predicate;
import java.util.function.BiFunction;
import java.lang.reflect.Type;

public interface TypeSerializer<T>
{
    default <T> ScalarSerializer<T> of(final Type type, final BiFunction<T, Predicate<Class<?>>, Object> serializer, final CheckedFunction<Object, T, SerializationException> deserializer) {
        return new FunctionScalarSerializer<T>(type, deserializer, serializer);
    }
    
    default <T> ScalarSerializer<T> of(final Class<T> type, final BiFunction<T, Predicate<Class<?>>, Object> serializer, final CheckedFunction<Object, T, SerializationException> deserializer) {
        if (type.getTypeParameters().length > 0) {
            throw new IllegalArgumentException("Parameterized types must be specified using TypeTokens, not raw classes");
        }
        return new FunctionScalarSerializer<T>(type, deserializer, serializer);
    }
    
    T deserialize(final Type type, final ConfigurationNode node) throws SerializationException;
    
    void serialize(final Type type, final T obj, final ConfigurationNode node) throws SerializationException;
    
    default T emptyValue(final Type specificType, final ConfigurationOptions options) {
        return null;
    }
}
