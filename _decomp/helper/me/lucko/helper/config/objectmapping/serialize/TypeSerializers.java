// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.ConfigurationNode;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.net.URL;
import java.net.URI;
import com.google.common.reflect.TypeToken;

public class TypeSerializers
{
    static final TypeSerializerCollection DEFAULT_SERIALIZERS;
    
    @Deprecated
    public static TypeSerializerCollection getDefaultSerializers() {
        return TypeSerializerCollection.defaults();
    }
    
    @Deprecated
    public static TypeSerializerCollection newCollection() {
        return TypeSerializerCollection.create();
    }
    
    static {
        (DEFAULT_SERIALIZERS = new TypeSerializerCollection(null)).register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)URI.class), (TypeSerializer<? super Object>)new URISerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)URL.class), (TypeSerializer<? super Object>)new URLSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)UUID.class), (TypeSerializer<? super Object>)new UUIDSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register(input -> input.getRawType().isAnnotationPresent(ConfigSerializable.class), new AnnotatedObjectSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register(NumberSerializer.getPredicate(), new NumberSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)Character.class), (TypeSerializer<? super Object>)new CharSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)String.class), (TypeSerializer<? super Object>)new StringSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)Boolean.class), (TypeSerializer<? super Object>)new BooleanSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)new TypeToken<Map<?, ?>>() {}, (TypeSerializer<? super Object>)new MapSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)new TypeToken<List<?>>() {}, (TypeSerializer<? super Object>)new ListSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)new TypeToken<Enum<?>>() {}, (TypeSerializer<? super Object>)new EnumValueSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)Pattern.class), (TypeSerializer<? super Object>)new PatternSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register(ArraySerializer.Objects.predicate(), new ArraySerializer.Objects());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)boolean[].class), (TypeSerializer<? super Object>)new ArraySerializer.Booleans());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)byte[].class), (TypeSerializer<? super Object>)new ArraySerializer.Bytes());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)char[].class), (TypeSerializer<? super Object>)new ArraySerializer.Chars());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)short[].class), (TypeSerializer<? super Object>)new ArraySerializer.Shorts());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)int[].class), (TypeSerializer<? super Object>)new ArraySerializer.Ints());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)long[].class), (TypeSerializer<? super Object>)new ArraySerializer.Longs());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)float[].class), (TypeSerializer<? super Object>)new ArraySerializer.Floats());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)TypeToken.of((Class)double[].class), (TypeSerializer<? super Object>)new ArraySerializer.Doubles());
        TypeSerializers.DEFAULT_SERIALIZERS.register((com.google.common.reflect.TypeToken<Object>)new TypeToken<Set<?>>() {}, (TypeSerializer<? super Object>)new SetSerializer());
        TypeSerializers.DEFAULT_SERIALIZERS.register(ConfigurationNodeSerializer.TYPE, new ConfigurationNodeSerializer());
    }
}
