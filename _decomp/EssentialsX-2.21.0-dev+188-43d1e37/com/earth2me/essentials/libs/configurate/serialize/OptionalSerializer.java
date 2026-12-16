// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.serialize;

import java.util.OptionalDouble;
import java.util.OptionalLong;
import java.lang.reflect.Type;
import java.util.OptionalInt;
import com.earth2me.essentials.libs.configurate.ConfigurationOptions;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.lang.reflect.AnnotatedParameterizedType;
import java.lang.reflect.AnnotatedType;
import com.earth2me.essentials.libs.geantyref.TypeToken;
import java.util.Optional;

final class OptionalSerializer implements TypeSerializer.Annotated<Optional<?>>
{
    static final TypeToken<Optional<?>> TYPE;
    static final TypeSerializer<Optional<?>> INSTANCE;
    
    private OptionalSerializer() {
    }
    
    private static AnnotatedType extractParameter(final AnnotatedType optional) throws SerializationException {
        if (!(optional instanceof AnnotatedParameterizedType)) {
            throw new SerializationException(optional, "Required type parameters on annotated type");
        }
        return ((AnnotatedParameterizedType)optional).getAnnotatedActualTypeArguments()[0];
    }
    
    @Override
    public Optional<?> deserialize(final AnnotatedType type, final ConfigurationNode node) throws SerializationException {
        if (node.empty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(node.get(extractParameter(type)));
    }
    
    @Override
    public void serialize(final AnnotatedType type, final Optional<?> obj, final ConfigurationNode node) throws SerializationException {
        if (obj == null || !obj.isPresent()) {
            node.set(null);
            return;
        }
        node.set(extractParameter(type), obj.get());
    }
    
    @Override
    public Optional<?> emptyValue(final AnnotatedType specificType, final ConfigurationOptions options) {
        return Optional.empty();
    }
    
    static {
        TYPE = new TypeToken<Optional<?>>() {};
        INSTANCE = new OptionalSerializer();
    }
    
    static final class OfInt implements TypeSerializer<OptionalInt>
    {
        static final Class<OptionalInt> TYPE;
        static final TypeSerializer<OptionalInt> INSTANCE;
        
        private OfInt() {
        }
        
        @Override
        public OptionalInt deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
            if (node.empty()) {
                return OptionalInt.empty();
            }
            return OptionalInt.of(node.require(Integer.TYPE));
        }
        
        @Override
        public void serialize(final Type type, final OptionalInt obj, final ConfigurationNode node) throws SerializationException {
            if (obj == null || !obj.isPresent()) {
                node.set(null);
                return;
            }
            node.set(Integer.TYPE, obj.getAsInt());
        }
        
        @Override
        public OptionalInt emptyValue(final AnnotatedType specificType, final ConfigurationOptions options) {
            return OptionalInt.empty();
        }
        
        static {
            TYPE = OptionalInt.class;
            INSTANCE = new OfInt();
        }
    }
    
    static final class OfLong implements TypeSerializer<OptionalLong>
    {
        static final Class<OptionalLong> TYPE;
        static final TypeSerializer<OptionalLong> INSTANCE;
        
        private OfLong() {
        }
        
        @Override
        public OptionalLong deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
            if (node.empty()) {
                return OptionalLong.empty();
            }
            return OptionalLong.of(node.require(Long.TYPE));
        }
        
        @Override
        public void serialize(final Type type, final OptionalLong obj, final ConfigurationNode node) throws SerializationException {
            if (obj == null || !obj.isPresent()) {
                node.set(null);
                return;
            }
            node.set(Long.TYPE, obj.getAsLong());
        }
        
        @Override
        public OptionalLong emptyValue(final AnnotatedType specificType, final ConfigurationOptions options) {
            return OptionalLong.empty();
        }
        
        static {
            TYPE = OptionalLong.class;
            INSTANCE = new OfLong();
        }
    }
    
    static final class OfDouble implements TypeSerializer<OptionalDouble>
    {
        static final Class<OptionalDouble> TYPE;
        static final TypeSerializer<OptionalDouble> INSTANCE;
        
        private OfDouble() {
        }
        
        @Override
        public OptionalDouble deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
            if (node.empty()) {
                return OptionalDouble.empty();
            }
            return OptionalDouble.of(node.require(Double.TYPE));
        }
        
        @Override
        public void serialize(final Type type, final OptionalDouble obj, final ConfigurationNode node) throws SerializationException {
            if (obj == null || !obj.isPresent()) {
                node.set(null);
                return;
            }
            node.set(Double.TYPE, obj.getAsDouble());
        }
        
        @Override
        public OptionalDouble emptyValue(final AnnotatedType specificType, final ConfigurationOptions options) {
            return OptionalDouble.empty();
        }
        
        static {
            TYPE = OptionalDouble.class;
            INSTANCE = new OfDouble();
        }
    }
}
