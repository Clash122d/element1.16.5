// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.cfg;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.util.Converter;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.PropertyNamingStrategy;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.ObjectIdResolver;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.ObjectIdGenerator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.ValueInstantiator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializationConfig;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.KeyDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.introspect.Annotated;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationConfig;

public abstract class HandlerInstantiator
{
    public abstract JsonDeserializer<?> deserializerInstance(final DeserializationConfig p0, final Annotated p1, final Class<?> p2);
    
    public abstract KeyDeserializer keyDeserializerInstance(final DeserializationConfig p0, final Annotated p1, final Class<?> p2);
    
    public abstract JsonSerializer<?> serializerInstance(final SerializationConfig p0, final Annotated p1, final Class<?> p2);
    
    public abstract TypeResolverBuilder<?> typeResolverBuilderInstance(final MapperConfig<?> p0, final Annotated p1, final Class<?> p2);
    
    public abstract TypeIdResolver typeIdResolverInstance(final MapperConfig<?> p0, final Annotated p1, final Class<?> p2);
    
    public ValueInstantiator valueInstantiatorInstance(final MapperConfig<?> config, final Annotated annotated, final Class<?> resolverClass) {
        return null;
    }
    
    public ObjectIdGenerator<?> objectIdGeneratorInstance(final MapperConfig<?> config, final Annotated annotated, final Class<?> implClass) {
        return null;
    }
    
    public ObjectIdResolver resolverIdGeneratorInstance(final MapperConfig<?> config, final Annotated annotated, final Class<?> implClass) {
        return null;
    }
    
    public PropertyNamingStrategy namingStrategyInstance(final MapperConfig<?> config, final Annotated annotated, final Class<?> implClass) {
        return null;
    }
    
    public Converter<?, ?> converterInstance(final MapperConfig<?> config, final Annotated annotated, final Class<?> implClass) {
        return null;
    }
    
    public VirtualBeanPropertyWriter virtualPropertyWriterInstance(final MapperConfig<?> config, final Class<?> implClass) {
        return null;
    }
    
    public Object includeFilterInstance(final SerializationConfig config, final BeanPropertyDefinition forProperty, final Class<?> filterClass) {
        return null;
    }
}
