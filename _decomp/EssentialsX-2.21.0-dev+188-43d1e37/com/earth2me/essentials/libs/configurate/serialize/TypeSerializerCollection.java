// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.serialize;

import java.lang.annotation.Annotation;
import com.earth2me.essentials.libs.configurate.objectmapping.ConfigSerializable;
import java.util.Collection;
import java.lang.reflect.WildcardType;
import java.util.function.Predicate;
import java.util.ArrayList;
import java.util.OptionalDouble;
import java.util.OptionalLong;
import java.util.OptionalInt;
import java.util.Optional;
import java.io.File;
import java.nio.file.Path;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import com.earth2me.essentials.libs.configurate.objectmapping.ObjectMapper;
import java.util.Iterator;
import com.earth2me.essentials.libs.geantyref.GenericTypeReflector;
import com.earth2me.essentials.libs.configurate.util.Types;
import java.util.Objects;
import com.earth2me.essentials.libs.geantyref.TypeToken;
import com.earth2me.essentials.libs.configurate.util.UnmodifiableCollections;
import java.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.List;

public final class TypeSerializerCollection
{
    private static final TypeSerializerCollection DEFAULTS;
    private final TypeSerializerCollection parent;
    final List<RegisteredSerializer> serializers;
    private final Map<Type, TypeSerializer<?>> typeMatches;
    private final Map<AnnotatedType, TypeSerializer<?>> annotatedTypeMatches;
    
    private TypeSerializerCollection(final TypeSerializerCollection parent, final List<RegisteredSerializer> serializers) {
        this.typeMatches = new ConcurrentHashMap<Type, TypeSerializer<?>>();
        this.annotatedTypeMatches = new ConcurrentHashMap<AnnotatedType, TypeSerializer<?>>();
        this.parent = parent;
        this.serializers = UnmodifiableCollections.copyOf(serializers);
    }
    
    public <T> TypeSerializer<T> get(final TypeToken<T> token) {
        Objects.requireNonNull(token, "type");
        return (TypeSerializer<T>)this.get0(token.getAnnotatedType());
    }
    
    public <T> TypeSerializer<T> get(final Class<T> token) {
        Objects.requireNonNull(token, "type");
        Types.requireCompleteParameters(token);
        return (TypeSerializer<T>)this.get((Type)token);
    }
    
    public TypeSerializer<?> get(final Type type) {
        return this.get0(GenericTypeReflector.box(type));
    }
    
    public TypeSerializer<?> get(final AnnotatedType type) {
        return this.get0(GenericTypeReflector.toCanonicalBoxed(type));
    }
    
    private TypeSerializer<?> get0(final AnnotatedType canonical) {
        TypeSerializer<?> serial = this.annotatedTypeMatches.computeIfAbsent(canonical, param -> {
            this.serializers.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final RegisteredSerializer ent = iterator.next();
                if (ent.matches(param)) {
                    return (TypeSerializer<?>)ent.serializer();
                }
            }
            return (TypeSerializer<?>)NoOp.INSTANCE;
        });
        if (serial == NoOp.INSTANCE) {
            serial = null;
        }
        if (serial == null && this.parent != null) {
            serial = this.parent.get0(canonical);
        }
        return serial;
    }
    
    private TypeSerializer<?> get0(final Type canonical) {
        TypeSerializer<?> serial = this.typeMatches.computeIfAbsent(canonical, param -> {
            this.serializers.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final RegisteredSerializer ent = iterator.next();
                if (ent.matches(param)) {
                    return (TypeSerializer<?>)ent.serializer();
                }
            }
            return (TypeSerializer<?>)NoOp.INSTANCE;
        });
        if (serial == NoOp.INSTANCE) {
            serial = null;
        }
        if (serial == null && this.parent != null) {
            serial = this.parent.get0(canonical);
        }
        return serial;
    }
    
    public Builder childBuilder() {
        return new Builder(this);
    }
    
    @Override
    public String toString() {
        return "TypeSerializerCollection{parent=" + this.parent + ", serializers=" + this.serializers + '}';
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeSerializerCollection)) {
            return false;
        }
        final TypeSerializerCollection that = (TypeSerializerCollection)other;
        return Objects.equals(this.parent, that.parent) && this.serializers.equals(that.serializers);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.parent, this.serializers);
    }
    
    public static Builder builder() {
        return new Builder(null);
    }
    
    public static TypeSerializerCollection defaults() {
        return TypeSerializerCollection.DEFAULTS;
    }
    
    static {
        DEFAULTS = builder().registerExact(Scalars.STRING).registerExact(Scalars.BOOLEAN).register(MapSerializer.TYPE, new MapSerializer()).register(ListSerializer.TYPE, new ListSerializer()).registerExact(Scalars.BYTE).registerExact(Scalars.SHORT).registerExact(Scalars.INTEGER).registerExact(Scalars.LONG).registerExact(Scalars.FLOAT).registerExact(Scalars.DOUBLE).registerAnnotatedObjects(ObjectMapper.factory()).register(Scalars.ENUM).registerExact(Scalars.CHAR).registerExact(Scalars.URI).registerExact(Scalars.URL).registerExact(Scalars.UUID).registerExact(Scalars.PATTERN).register(ArraySerializer.Objects::accepts, (TypeSerializer<? super Object>)new ArraySerializer.Objects()).registerExact(ArraySerializer.Booleans.TYPE, new ArraySerializer.Booleans()).registerExact(ArraySerializer.Bytes.TYPE, new ArraySerializer.Bytes()).registerExact(ArraySerializer.Chars.TYPE, new ArraySerializer.Chars()).registerExact(ArraySerializer.Shorts.TYPE, new ArraySerializer.Shorts()).registerExact(ArraySerializer.Ints.TYPE, new ArraySerializer.Ints()).registerExact(ArraySerializer.Longs.TYPE, new ArraySerializer.Longs()).registerExact(ArraySerializer.Floats.TYPE, new ArraySerializer.Floats()).registerExact(ArraySerializer.Doubles.TYPE, new ArraySerializer.Doubles()).register(SetSerializer::accepts, (TypeSerializer<? super Object>)new SetSerializer()).register(ConfigurationNodeSerializer.TYPE, new ConfigurationNodeSerializer()).register(PathSerializer.TYPE, PathSerializer.INSTANCE).registerExact(FileSerializer.TYPE, FileSerializer.INSTANCE).register(OptionalSerializer.TYPE, OptionalSerializer.INSTANCE).registerExact(OptionalSerializer.OfInt.TYPE, OptionalSerializer.OfInt.INSTANCE).registerExact(OptionalSerializer.OfLong.TYPE, OptionalSerializer.OfLong.INSTANCE).registerExact(OptionalSerializer.OfDouble.TYPE, OptionalSerializer.OfDouble.INSTANCE).build();
    }
    
    public static class Builder
    {
        private final TypeSerializerCollection parent;
        private final List<RegisteredSerializer> serializers;
        
        Builder(final TypeSerializerCollection parent) {
            this.serializers = new ArrayList<RegisteredSerializer>();
            this.parent = parent;
        }
        
        public <T> Builder register(final TypeToken<T> type, final TypeSerializer<? super T> serializer) {
            return this.register0(type.getType(), serializer);
        }
        
        public <T> Builder register(final Class<T> type, final TypeSerializer<? super T> serializer) {
            return this.register0(type, serializer);
        }
        
        public <T> Builder register(final Predicate<Type> test, final TypeSerializer<? super T> serializer) {
            Objects.requireNonNull(test, "test");
            Objects.requireNonNull(serializer, "serializer");
            this.serializers.add(new TypeRegistration(test, serializer));
            return this;
        }
        
        public <T> Builder register(final ScalarSerializer<T> serializer) {
            Objects.requireNonNull(serializer, "serializer");
            return this.register(serializer.type(), serializer);
        }
        
        public <T> Builder registerAnnotated(final Predicate<AnnotatedType> test, final TypeSerializer<? super T> serializer) {
            Objects.requireNonNull(test, "test");
            Objects.requireNonNull(serializer, "serializer");
            this.serializers.add(new AnnotatedTypeRegistration(test, serializer));
            return this;
        }
        
        private Builder register0(final Type type, final TypeSerializer<?> serializer) {
            Objects.requireNonNull(type, "type");
            Objects.requireNonNull(serializer, "serializer");
            this.serializers.add(new TypeRegistration(test -> {
                if (GenericTypeReflector.isSuperType(type, test)) {
                    return true;
                }
                else {
                    if (test instanceof WildcardType) {
                        final Type[] upperBounds = ((WildcardType)test).getUpperBounds();
                        if (upperBounds.length == 1) {
                            return GenericTypeReflector.isSuperType(type, upperBounds[0]);
                        }
                    }
                    return false;
                }
            }, serializer));
            return this;
        }
        
        public <T> Builder registerExact(final TypeToken<T> type, final TypeSerializer<? super T> serializer) {
            return this.registerExact0(type.getType(), serializer);
        }
        
        public <T> Builder registerExact(final Class<T> type, final TypeSerializer<? super T> serializer) {
            return this.registerExact0(type, serializer);
        }
        
        public <T> Builder registerExact(final ScalarSerializer<T> serializer) {
            Objects.requireNonNull(serializer, "serializer");
            return this.registerExact(serializer.type(), serializer);
        }
        
        private Builder registerExact0(final Type type, final TypeSerializer<?> serializer) {
            Objects.requireNonNull(type, "type");
            Objects.requireNonNull(serializer, "serializer");
            this.serializers.add(new TypeRegistration(test -> test.equals(type), serializer));
            return this;
        }
        
        public Builder registerAll(final TypeSerializerCollection other) {
            this.serializers.addAll(Objects.requireNonNull(other, "other").serializers);
            return this;
        }
        
        public Builder registerAnnotatedObjects(final ObjectMapper.Factory factory) {
            return this.register(Builder::isAnnotatedTarget, factory.asTypeSerializer());
        }
        
        static boolean isAnnotatedTarget(final Type type) {
            return GenericTypeReflector.annotate(type).isAnnotationPresent(ConfigSerializable.class);
        }
        
        public TypeSerializerCollection build() {
            return new TypeSerializerCollection(this.parent, this.serializers, null);
        }
    }
    
    static final class TypeRegistration implements RegisteredSerializer
    {
        private final Predicate<Type> predicate;
        private final TypeSerializer<?> serializer;
        
        TypeRegistration(final Predicate<Type> predicate, final TypeSerializer<?> serializer) {
            this.predicate = predicate;
            this.serializer = serializer;
        }
        
        @Override
        public boolean matches(final Type test) {
            return this.predicate.test(test);
        }
        
        @Override
        public boolean matches(final AnnotatedType annotated) {
            return this.predicate.test(annotated.getType());
        }
        
        @Override
        public TypeSerializer<?> serializer() {
            return this.serializer;
        }
    }
    
    static final class AnnotatedTypeRegistration implements RegisteredSerializer
    {
        private final Predicate<AnnotatedType> predicate;
        private final TypeSerializer<?> serializer;
        
        AnnotatedTypeRegistration(final Predicate<AnnotatedType> predicate, final TypeSerializer<?> serializer) {
            this.predicate = predicate;
            this.serializer = serializer;
        }
        
        @Override
        public boolean matches(final Type test) {
            return this.predicate.test(GenericTypeReflector.annotate(test));
        }
        
        @Override
        public boolean matches(final AnnotatedType annotated) {
            return this.predicate.test(annotated);
        }
        
        @Override
        public TypeSerializer<?> serializer() {
            return this.serializer;
        }
    }
    
    static final class NoOp implements TypeSerializer<Void>
    {
        static final NoOp INSTANCE;
        
        private NoOp() {
        }
        
        @Override
        public Void deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
            throw new UnsupportedOperationException("this is a placeholder for null, should not be called directly");
        }
        
        @Override
        public void serialize(final Type type, final Void obj, final ConfigurationNode node) throws SerializationException {
            throw new UnsupportedOperationException("this is a placeholder for null, should not be called directly");
        }
        
        static {
            INSTANCE = new NoOp();
        }
    }
    
    interface RegisteredSerializer
    {
        boolean matches(final Type test);
        
        boolean matches(final AnnotatedType annotated);
        
        TypeSerializer<?> serializer();
    }
}
