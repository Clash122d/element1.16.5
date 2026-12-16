// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config;

import me.lucko.helper.config.objectmapping.DefaultObjectMapperFactory;
import me.lucko.helper.config.util.MapFactories;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Primitives;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Collection;
import java.util.Set;
import me.lucko.helper.config.objectmapping.ObjectMapperFactory;
import com.google.common.collect.ImmutableSet;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializerCollection;
import me.lucko.helper.config.util.MapFactory;

public class ConfigurationOptions
{
    private static final ConfigurationOptions DEFAULTS;
    private final MapFactory mapFactory;
    private final String header;
    private final TypeSerializerCollection serializers;
    private final ImmutableSet<Class<?>> acceptedTypes;
    private final ObjectMapperFactory objectMapperFactory;
    private final boolean shouldCopyDefaults;
    
    private ConfigurationOptions(final MapFactory mapFactory, final String header, final TypeSerializerCollection serializers, final Set<Class<?>> acceptedTypes, final ObjectMapperFactory objectMapperFactory, final boolean shouldCopyDefaults) {
        this.mapFactory = mapFactory;
        this.header = header;
        this.serializers = serializers;
        this.acceptedTypes = (ImmutableSet<Class<?>>)((acceptedTypes == null) ? null : ImmutableSet.copyOf((Collection)acceptedTypes));
        this.objectMapperFactory = objectMapperFactory;
        this.shouldCopyDefaults = shouldCopyDefaults;
    }
    
    public static ConfigurationOptions defaults() {
        return ConfigurationOptions.DEFAULTS;
    }
    
    public MapFactory getMapFactory() {
        return this.mapFactory;
    }
    
    @Deprecated
    public ConfigurationOptions setMapFactory(final MapFactory mapFactory) {
        return this.withMapFactory(mapFactory);
    }
    
    public ConfigurationOptions withMapFactory(final MapFactory mapFactory) {
        Objects.requireNonNull(mapFactory, "mapFactory");
        if (this.mapFactory == mapFactory) {
            return this;
        }
        return new ConfigurationOptions(mapFactory, this.header, this.serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
    }
    
    public String getHeader() {
        return this.header;
    }
    
    public ConfigurationOptions setHeader(final String header) {
        return this.withHeader(header);
    }
    
    public ConfigurationOptions withHeader(final String header) {
        if (Objects.equals(this.header, header)) {
            return this;
        }
        return new ConfigurationOptions(this.mapFactory, header, this.serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
    }
    
    public TypeSerializerCollection getSerializers() {
        return this.serializers;
    }
    
    @Deprecated
    public ConfigurationOptions setSerializers(final TypeSerializerCollection serializers) {
        return this.withSerializers(serializers);
    }
    
    public ConfigurationOptions withSerializers(final TypeSerializerCollection serializers) {
        Objects.requireNonNull(serializers, "serializers");
        if (this.serializers == serializers) {
            return this;
        }
        return new ConfigurationOptions(this.mapFactory, this.header, serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
    }
    
    public ConfigurationOptions withSerializers(final Consumer<TypeSerializerCollection> serializerBuilder) {
        Objects.requireNonNull(serializerBuilder, "serializerBuilder");
        final TypeSerializerCollection builder = this.serializers.newChild();
        serializerBuilder.accept(builder);
        return new ConfigurationOptions(this.mapFactory, this.header, builder, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
    }
    
    public ObjectMapperFactory getObjectMapperFactory() {
        return this.objectMapperFactory;
    }
    
    @Deprecated
    public ConfigurationOptions setObjectMapperFactory(final ObjectMapperFactory objectMapperFactory) {
        return this.withObjectMapperFactory(objectMapperFactory);
    }
    
    public ConfigurationOptions withObjectMapperFactory(final ObjectMapperFactory objectMapperFactory) {
        Objects.requireNonNull(objectMapperFactory, "factory");
        if (this.objectMapperFactory == objectMapperFactory) {
            return this;
        }
        return new ConfigurationOptions(this.mapFactory, this.header, this.serializers, (Set<Class<?>>)this.acceptedTypes, objectMapperFactory, this.shouldCopyDefaults);
    }
    
    public boolean acceptsType(final Class<?> type) {
        Objects.requireNonNull(type, "type");
        if (this.acceptedTypes == null) {
            return true;
        }
        if (this.acceptedTypes.contains((Object)type)) {
            return true;
        }
        if (type.isPrimitive() && this.acceptedTypes.contains((Object)Primitives.wrap((Class)type))) {
            return true;
        }
        if (Primitives.isWrapperType((Class)type) && this.acceptedTypes.contains((Object)Primitives.unwrap((Class)type))) {
            return true;
        }
        for (final Class<?> clazz : this.acceptedTypes) {
            if (clazz.isAssignableFrom(type)) {
                return true;
            }
        }
        return false;
    }
    
    @Deprecated
    public ConfigurationOptions setAcceptedTypes(final Set<Class<?>> acceptedTypes) {
        return this.withNativeTypes(acceptedTypes);
    }
    
    public ConfigurationOptions withNativeTypes(final Set<Class<?>> acceptedTypes) {
        if (Objects.equals(this.acceptedTypes, acceptedTypes)) {
            return this;
        }
        return new ConfigurationOptions(this.mapFactory, this.header, this.serializers, acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
    }
    
    public boolean shouldCopyDefaults() {
        return this.shouldCopyDefaults;
    }
    
    @Deprecated
    public ConfigurationOptions setShouldCopyDefaults(final boolean shouldCopyDefaults) {
        return this.withShouldCopyDefaults(shouldCopyDefaults);
    }
    
    public ConfigurationOptions withShouldCopyDefaults(final boolean shouldCopyDefaults) {
        if (this.shouldCopyDefaults == shouldCopyDefaults) {
            return this;
        }
        return new ConfigurationOptions(this.mapFactory, this.header, this.serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, shouldCopyDefaults);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConfigurationOptions)) {
            return false;
        }
        final ConfigurationOptions that = (ConfigurationOptions)o;
        return Objects.equals(this.shouldCopyDefaults, that.shouldCopyDefaults) && Objects.equals(this.mapFactory, that.mapFactory) && Objects.equals(this.header, that.header) && Objects.equals(this.serializers, that.serializers) && Objects.equals(this.acceptedTypes, that.acceptedTypes) && Objects.equals(this.objectMapperFactory, that.objectMapperFactory);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.mapFactory, this.header, this.serializers, this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
    }
    
    @Override
    public String toString() {
        return "ConfigurationOptions{mapFactory=" + this.mapFactory + ", header='" + this.header + '\'' + ", serializers=" + this.serializers + ", acceptedTypes=" + this.acceptedTypes + ", objectMapperFactory=" + this.objectMapperFactory + ", shouldCopyDefaults=" + this.shouldCopyDefaults + '}';
    }
    
    static {
        DEFAULTS = new ConfigurationOptions(MapFactories.insertionOrdered(), null, TypeSerializerCollection.defaults(), null, DefaultObjectMapperFactory.getInstance(), false);
    }
}
