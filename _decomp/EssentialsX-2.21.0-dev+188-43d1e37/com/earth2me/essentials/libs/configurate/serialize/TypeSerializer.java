// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.serialize;

import com.earth2me.essentials.libs.geantyref.GenericTypeReflector;
import com.earth2me.essentials.libs.configurate.ConfigurationOptions;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.lang.reflect.AnnotatedType;
import com.earth2me.essentials.libs.configurate.util.CheckedFunction;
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
    
    default T deserialize(final AnnotatedType type, final ConfigurationNode node) throws SerializationException {
        return this.deserialize(type.getType(), node);
    }
    
    T deserialize(final Type type, final ConfigurationNode node) throws SerializationException;
    
    default void serialize(final AnnotatedType type, final T obj, final ConfigurationNode node) throws SerializationException {
        this.serialize(type.getType(), obj, node);
    }
    
    void serialize(final Type type, final T obj, final ConfigurationNode node) throws SerializationException;
    
    default T emptyValue(final Type specificType, final ConfigurationOptions options) {
        return null;
    }
    
    default T emptyValue(final AnnotatedType specificType, final ConfigurationOptions options) {
        return this.emptyValue(specificType.getType(), options);
    }
    
    public interface Annotated<V> extends TypeSerializer<V>
    {
        V deserialize(final AnnotatedType type, final ConfigurationNode node) throws SerializationException;
        
        default V deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
            return this.deserialize(GenericTypeReflector.annotate(type), node);
        }
        
        void serialize(final AnnotatedType type, final V obj, final ConfigurationNode node) throws SerializationException;
        
        default void serialize(final Type type, final V obj, final ConfigurationNode node) throws SerializationException {
            this.serialize(GenericTypeReflector.annotate(type), obj, node);
        }
        
        default V emptyValue(final AnnotatedType specificType, final ConfigurationOptions options) {
            return null;
        }
        
        default V emptyValue(final Type specificType, final ConfigurationOptions options) {
            return this.emptyValue(GenericTypeReflector.annotate(specificType), options);
        }
    }
}
