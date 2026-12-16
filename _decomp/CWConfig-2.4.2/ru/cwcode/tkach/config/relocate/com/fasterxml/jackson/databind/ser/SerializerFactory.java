// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.ser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializationConfig;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonSerializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;

public abstract class SerializerFactory
{
    public abstract SerializerFactory withAdditionalSerializers(final Serializers p0);
    
    public abstract SerializerFactory withAdditionalKeySerializers(final Serializers p0);
    
    public abstract SerializerFactory withSerializerModifier(final BeanSerializerModifier p0);
    
    public abstract JsonSerializer<Object> createSerializer(final SerializerProvider p0, final JavaType p1) throws JsonMappingException;
    
    public abstract TypeSerializer createTypeSerializer(final SerializationConfig p0, final JavaType p1) throws JsonMappingException;
    
    public JsonSerializer<Object> createKeySerializer(final SerializerProvider prov, final JavaType type, final JsonSerializer<Object> defaultImpl) throws JsonMappingException {
        return this.createKeySerializer(prov.getConfig(), type, defaultImpl);
    }
    
    @Deprecated
    public abstract JsonSerializer<Object> createKeySerializer(final SerializationConfig p0, final JavaType p1, final JsonSerializer<Object> p2) throws JsonMappingException;
}
