// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import com.google.common.reflect.TypeToken;
import java.util.Map;

public class TypeSerializerCollection
{
    private final TypeSerializerCollection parent;
    private final SerializerList serializers;
    private final Map<TypeToken<?>, TypeSerializer<?>> typeMatches;
    
    TypeSerializerCollection(final TypeSerializerCollection parent) {
        this.serializers = new SerializerList();
        this.typeMatches = new ConcurrentHashMap<TypeToken<?>, TypeSerializer<?>>();
        this.parent = parent;
    }
    
    public static TypeSerializerCollection defaults() {
        return TypeSerializers.DEFAULT_SERIALIZERS;
    }
    
    public static TypeSerializerCollection create() {
        return defaults().newChild();
    }
    
    public <T> TypeSerializer<T> get(TypeToken<T> type) {
        type = (TypeToken<T>)Objects.requireNonNull(type).wrap();
        TypeSerializer<?> serial = this.typeMatches.computeIfAbsent(type, this.serializers);
        if (serial == null && this.parent != null) {
            serial = this.parent.get((com.google.common.reflect.TypeToken<?>)type);
        }
        return (TypeSerializer<T>)serial;
    }
    
    @Deprecated
    public <T> TypeSerializerCollection registerType(final TypeToken<T> type, final TypeSerializer<? super T> serializer) {
        return this.register((com.google.common.reflect.TypeToken<Object>)type, (TypeSerializer<? super Object>)serializer);
    }
    
    public <T> TypeSerializerCollection register(final TypeToken<T> type, final TypeSerializer<? super T> serializer) {
        this.serializers.add(new RegisteredSerializer(Objects.requireNonNull(type, "type"), Objects.requireNonNull(serializer)));
        this.typeMatches.clear();
        return this;
    }
    
    @Deprecated
    public <T> TypeSerializerCollection registerPredicate(final Predicate<TypeToken<T>> test, final TypeSerializer<? super T> serializer) {
        return this.register((Predicate<com.google.common.reflect.TypeToken<Object>>)test, (TypeSerializer<? super Object>)serializer);
    }
    
    public <T> TypeSerializerCollection register(final Predicate<TypeToken<T>> test, final TypeSerializer<? super T> serializer) {
        this.serializers.add(new RegisteredSerializer((Predicate<TypeToken<?>>)Objects.requireNonNull(test, "test"), Objects.requireNonNull(serializer, "serializer")));
        this.typeMatches.clear();
        return this;
    }
    
    public <T> TypeSerializerCollection register(final ScalarSerializer<T> serializer) {
        return this.register(serializer.type(), serializer);
    }
    
    public TypeSerializerCollection newChild() {
        return new TypeSerializerCollection(this);
    }
    
    private static final class SerializerList extends CopyOnWriteArrayList<RegisteredSerializer> implements Function<TypeToken<?>, TypeSerializer<?>>
    {
        @Override
        public TypeSerializer<?> apply(final TypeToken<?> type) {
            for (final RegisteredSerializer ent : this) {
                if (ent.predicate.test(type)) {
                    return ent.serializer;
                }
            }
            return null;
        }
    }
}
