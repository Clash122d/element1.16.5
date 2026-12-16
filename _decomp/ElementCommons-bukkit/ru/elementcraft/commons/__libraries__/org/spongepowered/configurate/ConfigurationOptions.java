// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.MapFactories;
import java.util.Iterator;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.Types;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.UnmodifiableCollections;
import java.util.Set;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.TypeSerializerCollection;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.MapFactory;
import com.google.auto.value.AutoValue;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CheckReturnValue;

@CheckReturnValue
@AutoValue
public abstract class ConfigurationOptions
{
    ConfigurationOptions() {
    }
    
    public static ConfigurationOptions defaults() {
        return Lazy.DEFAULTS;
    }
    
    public abstract MapFactory mapFactory();
    
    public ConfigurationOptions mapFactory(final MapFactory mapFactory) {
        Objects.requireNonNull(mapFactory, "mapFactory");
        if (this.mapFactory() == mapFactory) {
            return this;
        }
        return new AutoValue_ConfigurationOptions(mapFactory, this.header(), this.serializers(), this.nativeTypes(), this.shouldCopyDefaults(), this.implicitInitialization());
    }
    
    public abstract String header();
    
    public ConfigurationOptions header(final String header) {
        if (Objects.equals(this.header(), header)) {
            return this;
        }
        return new AutoValue_ConfigurationOptions(this.mapFactory(), header, this.serializers(), this.nativeTypes(), this.shouldCopyDefaults(), this.implicitInitialization());
    }
    
    public abstract TypeSerializerCollection serializers();
    
    public ConfigurationOptions serializers(final TypeSerializerCollection serializers) {
        Objects.requireNonNull(serializers, "serializers");
        if (this.serializers().equals(serializers)) {
            return this;
        }
        return new AutoValue_ConfigurationOptions(this.mapFactory(), this.header(), serializers, this.nativeTypes(), this.shouldCopyDefaults(), this.implicitInitialization());
    }
    
    public final ConfigurationOptions serializers(final Consumer<TypeSerializerCollection.Builder> serializerBuilder) {
        Objects.requireNonNull(serializerBuilder, "serializerBuilder");
        final TypeSerializerCollection.Builder builder = this.serializers().childBuilder();
        serializerBuilder.accept(builder);
        return this.serializers(builder.build());
    }
    
    abstract Set<Class<?>> nativeTypes();
    
    public ConfigurationOptions nativeTypes(final Set<Class<?>> nativeTypes) {
        if (Objects.equals(this.nativeTypes(), nativeTypes)) {
            return this;
        }
        return new AutoValue_ConfigurationOptions(this.mapFactory(), this.header(), this.serializers(), (nativeTypes == null) ? null : UnmodifiableCollections.copyOf(nativeTypes), this.shouldCopyDefaults(), this.implicitInitialization());
    }
    
    public final boolean acceptsType(final Class<?> type) {
        Objects.requireNonNull(type, "type");
        final Set<Class<?>> nativeTypes = this.nativeTypes();
        if (nativeTypes == null) {
            return true;
        }
        if (nativeTypes.contains(type)) {
            return true;
        }
        if (type.isPrimitive() && nativeTypes.contains(Types.box(type))) {
            return true;
        }
        final Type unboxed = Types.unbox(type);
        if (unboxed != type && nativeTypes.contains(unboxed)) {
            return true;
        }
        for (final Class<?> clazz : nativeTypes) {
            if (clazz.isAssignableFrom(type)) {
                return true;
            }
        }
        return false;
    }
    
    public abstract boolean shouldCopyDefaults();
    
    public ConfigurationOptions shouldCopyDefaults(final boolean shouldCopyDefaults) {
        if (this.shouldCopyDefaults() == shouldCopyDefaults) {
            return this;
        }
        return new AutoValue_ConfigurationOptions(this.mapFactory(), this.header(), this.serializers(), this.nativeTypes(), shouldCopyDefaults, this.implicitInitialization());
    }
    
    public abstract boolean implicitInitialization();
    
    public ConfigurationOptions implicitInitialization(final boolean implicitInitialization) {
        if (this.implicitInitialization() == implicitInitialization) {
            return this;
        }
        return new AutoValue_ConfigurationOptions(this.mapFactory(), this.header(), this.serializers(), this.nativeTypes(), this.shouldCopyDefaults(), implicitInitialization);
    }
    
    static class Lazy
    {
        static final ConfigurationOptions DEFAULTS;
        
        static {
            DEFAULTS = new AutoValue_ConfigurationOptions(MapFactories.insertionOrdered(), null, TypeSerializerCollection.defaults(), null, true, true);
        }
    }
}
