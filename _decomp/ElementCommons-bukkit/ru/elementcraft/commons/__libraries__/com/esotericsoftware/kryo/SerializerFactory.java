// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.VersionFieldSerializer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.TaggedFieldSerializer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers.FieldSerializer;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;

public interface SerializerFactory<T extends Serializer>
{
    T newSerializer(final Kryo p0, final Class p1);
    
    boolean isSupported(final Class p0);
    
    public abstract static class BaseSerializerFactory<T extends Serializer> implements SerializerFactory<T>
    {
        @Override
        public boolean isSupported(final Class type) {
            return true;
        }
    }
    
    public static class ReflectionSerializerFactory<T extends Serializer> extends BaseSerializerFactory<T>
    {
        private final Class<T> serializerClass;
        
        public ReflectionSerializerFactory(final Class<T> serializerClass) {
            this.serializerClass = serializerClass;
        }
        
        @Override
        public T newSerializer(final Kryo kryo, final Class type) {
            return newSerializer(kryo, this.serializerClass, type);
        }
        
        public static <T extends Serializer> T newSerializer(final Kryo kryo, final Class<T> serializerClass, final Class type) {
            try {
                try {
                    return serializerClass.getConstructor(Kryo.class, Class.class).newInstance(kryo, type);
                }
                catch (final NoSuchMethodException ex1) {
                    try {
                        return serializerClass.getConstructor(Kryo.class).newInstance(kryo);
                    }
                    catch (final NoSuchMethodException ex2) {
                        try {
                            return serializerClass.getConstructor(Class.class).newInstance(type);
                        }
                        catch (final NoSuchMethodException ex3) {
                            return serializerClass.newInstance();
                        }
                    }
                }
            }
            catch (final Exception ex4) {
                throw new IllegalArgumentException("Unable to create serializer \"" + serializerClass.getName() + "\" for class: " + Util.className(type), ex4);
            }
        }
    }
    
    public static class SingletonSerializerFactory<T extends Serializer> extends BaseSerializerFactory<T>
    {
        private final T serializer;
        
        public SingletonSerializerFactory(final T serializer) {
            this.serializer = serializer;
        }
        
        @Override
        public T newSerializer(final Kryo kryo, final Class type) {
            return this.serializer;
        }
    }
    
    public static class FieldSerializerFactory extends BaseSerializerFactory<FieldSerializer>
    {
        private final FieldSerializer.FieldSerializerConfig config;
        
        public FieldSerializerFactory() {
            this.config = new FieldSerializer.FieldSerializerConfig();
        }
        
        public FieldSerializerFactory(final FieldSerializer.FieldSerializerConfig config) {
            this.config = config;
        }
        
        public FieldSerializer.FieldSerializerConfig getConfig() {
            return this.config;
        }
        
        @Override
        public FieldSerializer newSerializer(final Kryo kryo, final Class type) {
            return new FieldSerializer(kryo, type, this.config.clone());
        }
    }
    
    public static class TaggedFieldSerializerFactory extends BaseSerializerFactory<TaggedFieldSerializer>
    {
        private final TaggedFieldSerializer.TaggedFieldSerializerConfig config;
        
        public TaggedFieldSerializerFactory() {
            this.config = new TaggedFieldSerializer.TaggedFieldSerializerConfig();
        }
        
        public TaggedFieldSerializerFactory(final TaggedFieldSerializer.TaggedFieldSerializerConfig config) {
            this.config = config;
        }
        
        public TaggedFieldSerializer.TaggedFieldSerializerConfig getConfig() {
            return this.config;
        }
        
        @Override
        public TaggedFieldSerializer newSerializer(final Kryo kryo, final Class type) {
            return new TaggedFieldSerializer(kryo, type, this.config.clone());
        }
    }
    
    public static class VersionFieldSerializerFactory extends BaseSerializerFactory<VersionFieldSerializer>
    {
        private final VersionFieldSerializer.VersionFieldSerializerConfig config;
        
        public VersionFieldSerializerFactory() {
            this.config = new VersionFieldSerializer.VersionFieldSerializerConfig();
        }
        
        public VersionFieldSerializerFactory(final VersionFieldSerializer.VersionFieldSerializerConfig config) {
            this.config = config;
        }
        
        public VersionFieldSerializer.VersionFieldSerializerConfig getConfig() {
            return this.config;
        }
        
        @Override
        public VersionFieldSerializer newSerializer(final Kryo kryo, final Class type) {
            return new VersionFieldSerializer(kryo, type, this.config.clone());
        }
    }
    
    public static class CompatibleFieldSerializerFactory extends BaseSerializerFactory<CompatibleFieldSerializer>
    {
        private final CompatibleFieldSerializer.CompatibleFieldSerializerConfig config;
        
        public CompatibleFieldSerializerFactory() {
            this.config = new CompatibleFieldSerializer.CompatibleFieldSerializerConfig();
        }
        
        public CompatibleFieldSerializerFactory(final CompatibleFieldSerializer.CompatibleFieldSerializerConfig config) {
            this.config = config;
        }
        
        public CompatibleFieldSerializer.CompatibleFieldSerializerConfig getConfig() {
            return this.config;
        }
        
        @Override
        public CompatibleFieldSerializer newSerializer(final Kryo kryo, final Class type) {
            return new CompatibleFieldSerializer(kryo, type, this.config.clone());
        }
    }
}
